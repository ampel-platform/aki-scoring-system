package eu.ampel_platform.scoring_system.scoring.workflow_nodes;

import eu.ampel_platform.scoring_system.scoring.AkiScoreCalculationWorkflowContext;
import eu.ampel_platform.scoring_system.scoring_lib.CalculatedScore;
import eu.ampel_platform.scoring_system.scoring_lib.Score;
import eu.ampel_platform.scoring_system.scoring_lib.ScoreCalculationWorkflowException;
import eu.ampel_platform.scoring_system.scoring_lib.ScoreCalculationWorkflowNode;
import org.jetbrains.annotations.NotNull;

public final class EmitGreenScoreAkinDialyNode
        extends ScoreCalculationWorkflowNode<AkiScoreCalculationWorkflowContext> {
    public EmitGreenScoreAkinDialyNode() {
        super("emit-green-score-akin-dialy");
    }

    @Override
    public @NotNull AkiScoreCalculationWorkflowContext execute(
            @NotNull AkiScoreCalculationWorkflowContext context) throws ScoreCalculationWorkflowException {
        return context.registerCalculatedScore(
                CalculatedScore.withSeverity(
                        Score.GREEN,
                        "AKIN Dialy",
                        "Nach KDIGO-Kriterien liegt eine akute " +
                                "Nierenschädigung vor. Auf Grund einer dokumentierten Dialyse " +
                                "innerhalb der letzten 7 Tage wurde der AKI-Alarm deaktiviert."));
    }
}
