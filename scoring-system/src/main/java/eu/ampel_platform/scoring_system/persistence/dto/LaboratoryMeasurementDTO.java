package eu.ampel_platform.scoring_system.persistence.dto;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

import java.time.Instant;

/**
 * Describes a measured laboratory value on persistence level.
 *
 * @since 1.0.0
 */
@Entity
@Table(name = "laboratory_measurements")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public final class LaboratoryMeasurementDTO {

    @Id
    @Column(name = "measurement_id")
    String measurementId;

    @Column(name = "medical_case_id")
    String medicalCaseId;

    @Column(name = "order_id")
    String orderId;

    @Column(name = "analyte")
    String analyte;

    @Column(name = "analyte_value")
    double analyteValue;

    @Column(name = "analyte_unit")
    String analyteUnit;

    @Column(name = "originating_system")
    String originatingSystem;

    @Column(name = "measuring_time")
    Instant measuringTime;
}
