package eu.ampel_platform.scoring_system.scoring.workflow_nodes;

import eu.ampel_platform.scoring_system.scoring.AkiScoreCalculationWorkflowContext;
import eu.ampel_platform.scoring_system.scoring_lib.CalculatedScore;
import eu.ampel_platform.scoring_system.scoring_lib.Score;
import eu.ampel_platform.scoring_system.scoring_lib.ScoreCalculationWorkflowException;
import eu.ampel_platform.scoring_system.scoring_lib.ScoreCalculationWorkflowNode;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;

public final class EmitGreenScoreNode extends ScoreCalculationWorkflowNode<AkiScoreCalculationWorkflowContext> {

    public EmitGreenScoreNode() {
        super("emit-green-score");
    }

    @Override
    public @NotNull AkiScoreCalculationWorkflowContext execute(
            @NonNull AkiScoreCalculationWorkflowContext context) throws ScoreCalculationWorkflowException {
        return context.registerCalculatedScore(
                CalculatedScore.withoutSeverity(Score.GREEN));
    }
}
