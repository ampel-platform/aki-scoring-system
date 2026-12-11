package eu.ampel_platform.scoring_system.scoring_lib;

import org.jetbrains.annotations.NotNull;

import java.util.Optional;

public interface ScoreCalculationWorkflowContext {
    @NotNull ScoreCalculationWorkflowContext registerCalculatedScore(@NotNull CalculatedScore score);

    Optional<CalculatedScore> getCalculatedScore();
}
