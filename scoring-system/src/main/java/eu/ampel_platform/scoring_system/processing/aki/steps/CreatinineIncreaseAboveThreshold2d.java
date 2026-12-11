package eu.ampel_platform.scoring_system.processing.aki.steps;

import eu.ampel_platform.scoring_system.processing.ScoreCalculationExecutionTask;
import eu.ampel_platform.scoring_system.processing.aki.model.CreatinineMeasurement;
import org.jetbrains.annotations.NotNull;

public final class CreatinineIncreaseAboveThreshold2d
        implements ScoreCalculationExecutionTask<CreatinineIncreaseAboveThreshold2d.Input, Boolean> {

    private static final double INCREASE_THRESHOLD = 26.5;

    @Override
    public Boolean execute(@NotNull CreatinineIncreaseAboveThreshold2d.Input input) {
        // TODO: unit needs to be taken into account
        return (input.referenceMeasurement().value() - input.minimumCreatinineMeasurementLast2Days().value())
                >= INCREASE_THRESHOLD;
    }

    public record Input(
            @NotNull CreatinineMeasurement referenceMeasurement,
            @NotNull CreatinineMeasurement minimumCreatinineMeasurementLast2Days
    ) {
    }
}
