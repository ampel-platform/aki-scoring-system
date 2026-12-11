package eu.ampel_platform.scoring_system.scoring_lib;

import lombok.Getter;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;
import java.util.function.Predicate;
import java.util.function.Supplier;

import static java.util.Objects.requireNonNull;

public final class ScoreCalculationWorkflowNodeTransition<C> {
    @Getter
    private final ScoreCalculationWorkflowNodeId sourceNodeId;
    @Getter
    private final ScoreCalculationWorkflowNodeId targetNodeId;
    private final Supplier<Predicate<C>> conditionSupplier;

    private ScoreCalculationWorkflowNodeTransition(
            @NotNull ScoreCalculationWorkflowNodeId currentNodeId,
            @NotNull ScoreCalculationWorkflowNodeId targetNodeId,
            Supplier<Predicate<C>> conditionSupplier) {
        this.sourceNodeId = requireNonNull(currentNodeId, "source node ID must not be null");
        this.targetNodeId = requireNonNull(targetNodeId, "targeted node ID must not be null");
        this.conditionSupplier = conditionSupplier;
    }

    public static <C> ScoreCalculationWorkflowNodeTransition<C> conditionally(
            @NotNull ScoreCalculationWorkflowNode<C> sourceNode,
            @NotNull ScoreCalculationWorkflowNode<C> targetNode,
            @NotNull Supplier<Predicate<C>> conditionSupplier) {
        requireNonNull(conditionSupplier, "condition supplier must not be null");
        return new ScoreCalculationWorkflowNodeTransition<>(sourceNode.getNodeId(), targetNode.getNodeId(),
                conditionSupplier);
    }

    public static <C> ScoreCalculationWorkflowNodeTransition<C> unconditionally(
            @NotNull ScoreCalculationWorkflowNode<C> sourceNode,
            @NotNull ScoreCalculationWorkflowNode<C> targetNode) {
        return new ScoreCalculationWorkflowNodeTransition<>(sourceNode.getNodeId(), targetNode.getNodeId(), null);
    }

    public boolean shouldExecute(@NotNull C context) {
        return Optional.ofNullable(conditionSupplier)
                .map(Supplier::get)
                .map(c -> c.test(context))
                .orElse(true);
    }
}
