package eu.ampel_platform.scoring_system.persistence.dto;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

import java.time.Instant;

/**
 * Describes a procedure on a persistence level.
 *
 * @since 1.0.0
 */
@Entity
@Table(name = "procedures")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public final class ProcedureDTO {

    @Id
    @NonNull
    @Column(name = "procedure_id")
    String procedureId;

    @NonNull
    @Column(name = "medical_case_id")
    String medicalCaseId;

    @NonNull
    @Column(name = "procedure_code")
    String procedureCode;

    @NonNull
    @Column(name = "conduction_time")
    Instant conductionTime;
}
