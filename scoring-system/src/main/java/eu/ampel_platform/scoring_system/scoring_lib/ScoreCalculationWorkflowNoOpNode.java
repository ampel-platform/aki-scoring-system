package eu.ampel_platform.scoring_system.scoring_lib;

import org.jetbrains.annotations.NotNull;

public final class ScoreCalculationWorkflowNoOpNode<C> extends ScoreCalculationWorkflowNode<C> {
    public ScoreCalculationWorkflowNoOpNode(@NotNull String nodeId) {
        super(nodeId);
    }

    @Override
    public @NotNull C execute(@NotNull C context) throws ScoreCalculationWorkflowException {
        return context;
    }
}
