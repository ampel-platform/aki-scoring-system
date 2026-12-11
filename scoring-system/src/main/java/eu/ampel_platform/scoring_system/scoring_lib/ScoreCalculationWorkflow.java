package eu.ampel_platform.scoring_system.scoring_lib;

import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static java.util.Objects.requireNonNull;

// TODO: make this abstract - we simply implement this for AKI here now
@Slf4j
public final class ScoreCalculationWorkflow<C extends ScoreCalculationWorkflowContext> {

    private final UUID workflowRunId;
    private final Map<ScoreCalculationWorkflowNodeId, ScoreCalculationWorkflowNode<C>> nodesById;
    private final Map<ScoreCalculationWorkflowNodeId, List<ScoreCalculationWorkflowNodeTransition<C>>> transitionsByNodeId;
    private final ScoreCalculationWorkflowNodeId initialNodeId;

    public ScoreCalculationWorkflow(@NotNull Set<ScoreCalculationWorkflowNode<C>> nodes,
                                    @NotNull List<ScoreCalculationWorkflowNodeTransition<C>> transitions,
                                    @NotNull ScoreCalculationWorkflowNode<C> initialNode) {
        requireNonNull(nodes, "nodes must not be null");
        this.nodesById = nodes.stream()
                .collect(Collectors.toMap(
                        ScoreCalculationWorkflowNode::getNodeId,
                        Function.identity(),
                        (_, next) -> next,
                        HashMap::new));

        requireNonNull(transitions, "transitions must not be null");
        this.transitionsByNodeId = transitions.stream()
                .collect(Collectors.toMap(
                        ScoreCalculationWorkflowNodeTransition::getSourceNodeId,
                        List::of,
                        (prev, next) -> Stream.concat(
                                        prev.stream(),
                                        next.stream())
                                .toList(),
                        HashMap::new));

        requireNonNull(initialNode, "initial node ID must not be null");
        this.initialNodeId = initialNode.getNodeId();
        this.workflowRunId = UUID.randomUUID();
        // TODO: add validation (do transitions make use of non existing nodes etc.)
    }

    public CalculatedScore run(@NotNull C context) throws ScoreCalculationWorkflowException {
        var workflowRunContext = requireNonNull(context, "workflow context must not be null");

        log.info("score calculation workflow '{}' running", workflowRunId);
        var currentWorkflowNodeId = initialNodeId;

        while (currentWorkflowNodeId != null) {
            var node = nodesById.get(currentWorkflowNodeId);
            // TODO: change this to debug level!
            log.info("score calculation workflow '{}' running node '{}'",
                    workflowRunId,
                    node.getNodeId().value());

            // TODO: watch out this mutates a parameter - make a copy in the beginning!
            workflowRunContext = node.execute(workflowRunContext);

            var nextWorkflowNodeId = determineNextWorkflowNode(currentWorkflowNodeId, workflowRunContext);
            if (nextWorkflowNodeId.isEmpty()) {
                // TODO: change this to debug level!
                log.info("score calculation workflow '{}' reached terminal node '{}'",
                        workflowRunId,
                        node.getNodeId());
                break;
            }

            currentWorkflowNodeId = nextWorkflowNodeId.get();
        }


        if (context.getCalculatedScore().isEmpty()) {
            throw new ScoreCalculationWorkflowException("workflow '%s' finished without calculated score"
                            .formatted(workflowRunId));
        }

        log.info("score calculation workflow '{}' finished with score '{}({})'",
                workflowRunId,
                workflowRunContext.getCalculatedScore().get().getScore(),
                workflowRunContext.getCalculatedScore().get().getSeverity());

        return context.getCalculatedScore()
                .orElseThrow(() -> new ScoreCalculationWorkflowException(
                        "workflow '%s' finished without calculated score"
                                .formatted(workflowRunId)));
    }

    private Optional<ScoreCalculationWorkflowNodeId> determineNextWorkflowNode(
            final ScoreCalculationWorkflowNodeId currentWorkflowNodeId,
            final C workflowRunContext) {
        var possibleTransitions = transitionsByNodeId.get(currentWorkflowNodeId);
        if (possibleTransitions == null || possibleTransitions.isEmpty()) {
            return Optional.empty();
        }

        // normal loop here to not calculate every transition (if not necessary)
        for (ScoreCalculationWorkflowNodeTransition<C> transition : possibleTransitions) {
            if (transition.shouldExecute(workflowRunContext)) {
                return Optional.of(transition.getTargetNodeId());
            }
        }

        return Optional.empty();
    }
}
