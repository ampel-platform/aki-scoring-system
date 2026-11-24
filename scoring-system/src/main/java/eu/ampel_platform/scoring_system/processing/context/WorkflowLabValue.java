package eu.ampel_platform.scoring_system.processing.context;

import java.time.Instant;

public record WorkflowLabValue(
        String orderId,
        String analyte,
        double analyteValue,
        String analyteUnit,
        String originatingSystem,
        Instant measuringTime
) {
}
