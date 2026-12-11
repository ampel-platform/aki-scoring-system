package eu.ampel_platform.scoring_system.processing.aki.steps;

import eu.ampel_platform.scoring_system.processing.ScoreCalculationExecutionTask;
import org.jetbrains.annotations.NotNull;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.time.temporal.ChronoUnit;

public final class PatientIsOfFullAge implements ScoreCalculationExecutionTask<PatientIsOfFullAge.Input, Boolean> {

    private static final int FULL_AGE_THRESHOLD_YEARS = 18;

    @Override
    public Boolean execute(@NotNull PatientIsOfFullAge.Input input) {
        return ChronoUnit.YEARS.between(
                input.referenceTime,
                input.dateOfBirth.atStartOfDay().atOffset(ZoneOffset.UTC))
                >= FULL_AGE_THRESHOLD_YEARS;
    }

    public record Input(
            @NotNull Instant referenceTime,
            @NotNull LocalDate dateOfBirth
    ) {
    }
}
