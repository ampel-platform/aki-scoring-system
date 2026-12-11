package eu.ampel_platform.scoring_system.processing;

import org.jetbrains.annotations.NotNull;

@FunctionalInterface
public interface ScoreCalculationExecutionTask<I, O> {
    O execute(@NotNull final I input) throws ScoreCalculationExecutionException;
}
