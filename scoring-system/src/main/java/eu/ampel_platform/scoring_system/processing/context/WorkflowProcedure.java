package eu.ampel_platform.scoring_system.processing.context;

import java.time.Instant;

public record WorkflowProcedure(
        String procedureId,
        String procedureCode,
        Instant conductTime,
        Instant cancellationTime
) {
}
