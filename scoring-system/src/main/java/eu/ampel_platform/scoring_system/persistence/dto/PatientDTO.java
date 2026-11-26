package eu.ampel_platform.scoring_system.persistence.dto;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;
import org.jetbrains.annotations.NotNull;

import java.time.LocalDate;

import static java.util.Objects.requireNonNull;

/**
 * Describes a patient's metainformation on persistence level.
 *
 * @since 1.0.0
 */
@Entity
@Table(name = "patients")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public final class PatientDTO {

    @Id
    @Column(name = "patient_id")
    String patientId;

    @Column(name = "medical_case_id")
    String medicalCaseId;

    @Column(name = "date_of_birth")
    LocalDate dateOfBirth;

    @Column(name = "deceased")
    boolean deceased;

    public static PatientDTOBuilder builder(@NotNull String patientId) {
        requireNonNull(patientId, "patient ID must not be null");
        if (patientId.isBlank()) {
            throw new IllegalArgumentException("patient ID must not be blank");
        }

        return new PatientDTOBuilder()
                .patientId(patientId);
    }
}
