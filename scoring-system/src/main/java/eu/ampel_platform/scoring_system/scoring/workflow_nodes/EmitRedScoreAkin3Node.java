package eu.ampel_platform.scoring_system.scoring.workflow_nodes;

import eu.ampel_platform.scoring_system.scoring.AkiScoreCalculationWorkflowContext;
import eu.ampel_platform.scoring_system.scoring_lib.CalculatedScore;
import eu.ampel_platform.scoring_system.scoring_lib.Score;
import eu.ampel_platform.scoring_system.scoring_lib.ScoreCalculationWorkflowException;
import eu.ampel_platform.scoring_system.scoring_lib.ScoreCalculationWorkflowNode;
import org.jetbrains.annotations.NotNull;

public final class EmitRedScoreAkin3Node
        extends ScoreCalculationWorkflowNode<AkiScoreCalculationWorkflowContext> {
    public EmitRedScoreAkin3Node() {
        super("emit-yellow-score-akin-3");
    }

    @Override
    public @NotNull AkiScoreCalculationWorkflowContext execute(
            @NotNull AkiScoreCalculationWorkflowContext context) throws ScoreCalculationWorkflowException {

        return context.registerCalculatedScore(
                CalculatedScore.withSeverity(
                        Score.RED,
                        "AKIN3 VANC",
                        "Der Kreatininanstieg weist auf eine akute " +
                                "Nierenschädigung im Zusammenhang mit einer Vancomycintherapie " +
                                "hin (AKIN-Stadium 3 nach KDIGO-Kriterien). Weiterführende " +
                                "Diagnostik- und Therapiemaßnahmen (KDIGO-Bundle) und " +
                                "nephrologisches Konsil empfohlen."));
    }
}
