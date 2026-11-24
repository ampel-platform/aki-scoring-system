package eu.ampel_platform.scoring_system.processing.context;

import java.time.Instant;
import java.time.LocalDate;

public record WorkflowPatient(
        String id,
        LocalDate dateOfBirth,
        boolean deceased,
        Instant dischargeTime
) {
}
