package eu.ampel_platform.scoring_system.processing.aki.steps;

import eu.ampel_platform.scoring_system.processing.ScoreCalculationExecutionException;
import eu.ampel_platform.scoring_system.processing.ScoreCalculationExecutionTask;
import eu.ampel_platform.scoring_system.processing.aki.model.CreatinineMeasurement;
import org.jetbrains.annotations.NotNull;

public final class CreatinineIncreasedTwofold
        implements ScoreCalculationExecutionTask<CreatinineIncreasedTwofold.Input, Boolean> {

    private static final double THRESHOLD_TWOFOLD_INCREASE_TO_MINIMUM_LAST_7_DAYS = 2;

    @Override
    public Boolean execute(@NotNull CreatinineIncreasedTwofold.Input input) throws ScoreCalculationExecutionException {
        return (input.executionTriggeredCreatinineMeasurement().value()
                / input.minCreatinineMeasurementLast7Days().value())
                >= THRESHOLD_TWOFOLD_INCREASE_TO_MINIMUM_LAST_7_DAYS;
    }

    public record Input(
            @NotNull CreatinineMeasurement executionTriggeredCreatinineMeasurement,
            @NotNull CreatinineMeasurement minCreatinineMeasurementLast7Days
    ) {
    }
}
