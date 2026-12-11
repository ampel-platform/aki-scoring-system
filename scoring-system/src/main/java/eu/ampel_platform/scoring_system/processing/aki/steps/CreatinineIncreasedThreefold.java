package eu.ampel_platform.scoring_system.processing.aki.steps;

import eu.ampel_platform.scoring_system.processing.ScoreCalculationExecutionTask;
import eu.ampel_platform.scoring_system.processing.aki.model.CreatinineMeasurement;
import org.jetbrains.annotations.NotNull;

public final class CreatinineIncreasedThreefold
        implements ScoreCalculationExecutionTask<CreatinineIncreasedThreefold.Input, Boolean> {

    private static final double THRESHOLD_THREEFOLD_INCREASE_TO_MINIMUM_LAST_7_DAYS = 3;
    private static final double THRESHOLD_OVERALL_VALUE = 353.6;

    @Override
    public Boolean execute(@NotNull CreatinineIncreasedThreefold.Input input) {
        return ((input.executionTriggeredCreatinineMeasurement().value()
                / input.minCreatinineMeasurementLast7Days().value())
                >= THRESHOLD_THREEFOLD_INCREASE_TO_MINIMUM_LAST_7_DAYS)
                || input.executionTriggeredCreatinineMeasurement().value() >= THRESHOLD_OVERALL_VALUE;
    }

    public record Input(
            @NotNull CreatinineMeasurement executionTriggeredCreatinineMeasurement,
            @NotNull CreatinineMeasurement minCreatinineMeasurementLast7Days
    ) {
    }
}
