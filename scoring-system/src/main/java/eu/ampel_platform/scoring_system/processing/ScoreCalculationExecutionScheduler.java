package eu.ampel_platform.scoring_system.processing;

import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;

import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.ReentrantLock;

import static java.util.Objects.requireNonNull;

@Slf4j
public final class ScoreCalculationExecutionScheduler {
    // TODO: implement next (keep an eye on serial execution when it comes to multiple executions within the scope of a single medical case!)

    private final Map<String, Queue<CountDownLatch>> partitionedScoreCalculationExecutionFences = new HashMap<>();
    private final ReentrantLock executionFencesLock = new ReentrantLock();
    private final ExecutorService executor;

    private ScoreCalculationExecutionScheduler(
            @NotNull ExecutorService executor) {
        this.executor = executor;
    }

    public static ScoreCalculationExecutionScheduler createPlannerBackedByVirtualThreads() {
        var threadFactory = Thread.ofVirtual().name("score-calculation-execution-", 0).factory();
        var virtualThreadExecutor = Executors.newThreadPerTaskExecutor(threadFactory);
        return new ScoreCalculationExecutionScheduler(virtualThreadExecutor);
    }

    public CompletableFuture<CalculatedScore> scheduleExecution(
            @NotNull ScoreCalculationExecution execution,
            @NotNull ScoreCalculationExecutionStorage storage,
            @NotNull String partitionIdentifier) {
        requireNonNull(execution, "score calculation execution must not be null");
        requireNonNull(storage, "score calculation storage must not be null");
        requireNonNull(partitionIdentifier, "partition identifier must not be null. If you do not need partitioning then pass an empty string");


        /*
         * The caller will always receive an already started {@link ScoreCalculationExecution} instance. However, it is
         * forced to be in a waiting state using this countdown latch. It serves as a fence that only gets removed once
         * the previous run within the same partition has completed. If there is no previous instance currently running
         * then this instance will be moved into a running state.
         *
         * The purpose of this is to allow the planner to be able to invoke executions in a way so that:
         *      - multiple executions for a single partition run sequentially
         *      - multiple executions for different partitions run simultaneously
         *
         * The fence is managed by the planner itself.
         */
        var executionFence = new CountDownLatch(1);
        signalNewExecutionInPartition(partitionIdentifier, executionFence);

        var ctx = new ScoreCalculationExecutionContext(UUID.randomUUID());
        return CompletableFuture.runAsync(
                        () -> {
                            try {
                                executionFence.await();
                                log.trace("execution fence for score calculation execution '{}' reached",
                                        ctx.getScoreCalculationExecutionIdentifier());
                            } catch (InterruptedException e) {
                                // TODO: handle this
                            }
                        }, executor)
                .thenApply((_) -> {
                    try {
                        return execution.execute(ctx, storage);
                    } catch (ScoreCalculationExecutionException e) {
                        // TODO: add retry logic here somewhere - we can't re-schedule this from outside since it would
                        //       be scheduled at the end of the queue...
                        throw new RuntimeException("score calculation execution '%s' failed"
                                .formatted(ctx.getScoreCalculationExecutionIdentifier()), e);
                    }
                });
    }

    private void signalNewExecutionInPartition(
            @NotNull String partitionIdentifier,
            @NotNull CountDownLatch fence) {
        executionFencesLock.lock();

        try {
            var executionFences = partitionedScoreCalculationExecutionFences.get(partitionIdentifier);
            if (executionFences == null) {
                partitionedScoreCalculationExecutionFences.put(partitionIdentifier,
                        new LinkedList<>(List.of(fence)));
                // countDown resembles a signal to the waiting execution
                fence.countDown();
                return;
            }

            executionFences.add(fence);
        } finally {
            executionFencesLock.unlock();
        }
    }

    private void signalCompletedExecutionInPartition(
            @NotNull String partitionIdentifier) {
        executionFencesLock.lock();

        try {
            var executionFences = partitionedScoreCalculationExecutionFences.get(partitionIdentifier);
            if (executionFences == null) {
                return;
            }

            if (executionFences.poll() == null) {
                // this was the last one in the partition queue (removing the whole queue)
                partitionedScoreCalculationExecutionFences.remove(partitionIdentifier);
            } else {
                if (executionFences.isEmpty()) {
                    partitionedScoreCalculationExecutionFences.remove(partitionIdentifier);
                    return;
                }
                // countDown resembles a signal to the fence, putting the next execution within the same partition
                // into a running state.
                executionFences.peek().countDown();
            }
        } finally {
            executionFencesLock.unlock();
        }
    }
}
