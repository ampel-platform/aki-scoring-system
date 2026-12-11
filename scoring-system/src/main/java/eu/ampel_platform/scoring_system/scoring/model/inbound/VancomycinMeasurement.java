package eu.ampel_platform.scoring_system.scoring.model.inbound;

import org.jetbrains.annotations.NotNull;

import java.time.Instant;

public record VancomycinMeasurement(
        @NotNull Instant measuredOn
) {
}
