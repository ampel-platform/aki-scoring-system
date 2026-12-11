package eu.ampel_platform.scoring_system.processing.aki.steps;

import eu.ampel_platform.scoring_system.processing.ScoreCalculationExecutionTask;
import eu.ampel_platform.scoring_system.processing.aki.model.CreatinineMeasurement;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

public final class MinimumCreatinineValueExists2d
        implements ScoreCalculationExecutionTask<MinimumCreatinineValueExists2d.Input, Boolean> {

    @Override
    public Boolean execute(@NotNull MinimumCreatinineValueExists2d.Input input) {
        return Optional.ofNullable(input.minimumCreatinineMeasurementLast2Days()).isPresent();
    }

    public record Input(
            CreatinineMeasurement minimumCreatinineMeasurementLast2Days
    ) {
    }
}
