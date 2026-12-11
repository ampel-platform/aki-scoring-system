package eu.ampel_platform.scoring_system.scoring.model.inbound;

import org.jetbrains.annotations.NotNull;

import java.time.LocalDate;

public record PatientInformation(
        @NotNull String patientId,
        @NotNull LocalDate dateOfBirth
) {
}
