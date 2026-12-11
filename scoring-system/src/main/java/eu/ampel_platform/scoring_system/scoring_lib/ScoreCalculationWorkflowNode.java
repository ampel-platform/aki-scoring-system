package eu.ampel_platform.scoring_system.scoring_lib;

import lombok.AccessLevel;
import lombok.Getter;
import org.jetbrains.annotations.NotNull;

import static java.util.Objects.requireNonNull;

public abstract class ScoreCalculationWorkflowNode<C> {
    @Getter(AccessLevel.PROTECTED)
    private final ScoreCalculationWorkflowNodeId nodeId;

    protected ScoreCalculationWorkflowNode(@NotNull String nodeId) {
        requireNonNull(nodeId, "node ID must not be null");
        this.nodeId = new ScoreCalculationWorkflowNodeId(nodeId);
    }

    // COMMENT: weil das hier abstract ist und wir sowieso eine Implementierung benötigen, brauchen wir auch keine
    //          Tasks mehr!
    // TODO: der EventBus muss allerdings
    public abstract @NotNull C execute(@NotNull C context)
            throws ScoreCalculationWorkflowException;
}
