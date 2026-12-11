package eu.ampel_platform.scoring_system.scoring.workflow_nodes;

import eu.ampel_platform.scoring_system.scoring.AkiScoreCalculationWorkflowContext;
import eu.ampel_platform.scoring_system.scoring_lib.CalculatedScore;
import eu.ampel_platform.scoring_system.scoring_lib.Score;
import eu.ampel_platform.scoring_system.scoring_lib.ScoreCalculationWorkflowException;
import eu.ampel_platform.scoring_system.scoring_lib.ScoreCalculationWorkflowNode;
import org.jetbrains.annotations.NotNull;

public final class EmitYellowScoreAkin1Node
        extends ScoreCalculationWorkflowNode<AkiScoreCalculationWorkflowContext> {
    public EmitYellowScoreAkin1Node() {
        super("emit-yellow-score-akin-1");
    }

    @Override
    public @NotNull AkiScoreCalculationWorkflowContext execute(
            @NotNull AkiScoreCalculationWorkflowContext context) throws ScoreCalculationWorkflowException {

        return context.registerCalculatedScore(
                CalculatedScore.withSeverity(
                        Score.YELLOW,
                        "AKIN1",
                        "Der Kreatininanstieg weist auf eine akute " +
                                "Nierenschädigung hin (AKIN-Stadium 1 nach KDIGO-Kriterien). " +
                                "Weiterführende Diagnostik- und Therapiemaßnahmen (KDIGO-Bundle) " +
                                "empfohlen."));
    }
}
