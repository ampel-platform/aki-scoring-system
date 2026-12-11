package eu.ampel_platform.scoring_system.processing.aki.steps;

import eu.ampel_platform.scoring_system.processing.ScoreCalculationExecutionException;
import eu.ampel_platform.scoring_system.processing.ScoreCalculationExecutionTask;
import eu.ampel_platform.scoring_system.processing.aki.model.CreatinineMeasurement;
import org.jetbrains.annotations.NotNull;

public final class CreatinineIncreaseAboveThreshold7d
        implements ScoreCalculationExecutionTask<CreatinineIncreaseAboveThreshold7d.Input, Boolean> {

    private static final double INCREASE_THRESHOLD = 1.5;

    @Override
    public Boolean execute(@NotNull CreatinineIncreaseAboveThreshold7d.Input input) throws ScoreCalculationExecutionException {
        return input.referenceMeasurement().value() / input.minimumCreatinineMeasurementLast7Days().value()
                >= INCREASE_THRESHOLD;
    }

    public record Input(
            @NotNull CreatinineMeasurement referenceMeasurement,
            @NotNull CreatinineMeasurement minimumCreatinineMeasurementLast7Days
    ) {
    }
}
