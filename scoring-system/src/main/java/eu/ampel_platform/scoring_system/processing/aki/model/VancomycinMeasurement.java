package eu.ampel_platform.scoring_system.processing.aki.model;

import org.jetbrains.annotations.NotNull;

import java.time.Instant;

public record VancomycinMeasurement(
        @NotNull Instant measuredOn
) {
}
