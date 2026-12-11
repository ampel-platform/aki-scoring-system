package eu.ampel_platform.scoring_system.processing.aki.steps;

import eu.ampel_platform.scoring_system.processing.ScoreCalculationExecutionTask;
import eu.ampel_platform.scoring_system.processing.aki.model.VancomycinMeasurement;
import org.jetbrains.annotations.NotNull;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;

public final class VancomycinMeasurementExists7d
        implements ScoreCalculationExecutionTask<VancomycinMeasurementExists7d.Input, Boolean> {

    public Boolean execute(@NotNull final VancomycinMeasurementExists7d.Input input) {
        return input.vancomycinMeasurements().stream().
                anyMatch(vm -> vm.measuredOn()
                        .isAfter(input.referenceTime().minus(168, ChronoUnit.HOURS))
                        && vm.measuredOn().isBefore(input.referenceTime()));
    }

    public record Input(
            @NotNull Instant referenceTime,
            @NotNull List<VancomycinMeasurement> vancomycinMeasurements
    ) {
    }
}
