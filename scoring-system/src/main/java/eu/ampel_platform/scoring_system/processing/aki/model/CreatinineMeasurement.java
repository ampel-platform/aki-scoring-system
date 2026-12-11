package eu.ampel_platform.scoring_system.processing.aki.model;

import org.jetbrains.annotations.NotNull;

import java.time.Instant;

public record CreatinineMeasurement(
        double value,
        @NotNull String unit,
        @NotNull Instant measuringTime
) {
    public CreatinineMeasurement {
        if (Double.isNaN(value)) {
            throw new IllegalArgumentException("creatinine measurement value needs to be a valid number");
        }
    }
}
