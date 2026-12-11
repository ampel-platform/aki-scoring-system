package eu.ampel_platform.scoring_system.processing.aki.steps;

import eu.ampel_platform.scoring_system.processing.ScoreCalculationExecutionTask;
import eu.ampel_platform.scoring_system.processing.aki.model.DialysisProcedure;
import org.jetbrains.annotations.NotNull;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;

public final class DialysisConductedInLast7d
        implements ScoreCalculationExecutionTask<DialysisConductedInLast7d.Input, Boolean> {

    @Override
    public Boolean execute(@NotNull DialysisConductedInLast7d.Input input) {
        return input.dialysisProcedures().stream()
                .anyMatch(dp -> dp.conductedOn()
                        .isAfter(input.referenceTime().minus(168, ChronoUnit.HOURS))
                        && dp.conductedOn().isBefore(input.referenceTime()));
    }

    public record Input(
            @NotNull Instant referenceTime,
            @NotNull List<DialysisProcedure> dialysisProcedures
    ) {
    }
}
