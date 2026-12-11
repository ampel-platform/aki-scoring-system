package eu.ampel_platform.scoring_system.processing.aki.model;

import org.jetbrains.annotations.NotNull;

import java.time.LocalDate;

public record PatientInformation(
        @NotNull String patientId,
        @NotNull LocalDate dateOfBirth
) {
}
