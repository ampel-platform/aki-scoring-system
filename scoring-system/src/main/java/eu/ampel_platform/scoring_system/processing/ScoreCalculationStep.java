package eu.ampel_platform.scoring_system.processing;

import org.jetbrains.annotations.NotNull;

import java.util.Optional;
import java.util.function.Function;
import java.util.function.Supplier;

public interface ScoreCalculationStep {
    @NotNull Supplier<Function<ScoreCalculationExecutionStorage, Optional<CalculatedScore>>> provideExecutionFn();

    @NotNull String getStepName();
}
