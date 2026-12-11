package eu.ampel_platform.scoring_system.scoring_lib;

import static java.util.Objects.requireNonNull;

public record ScoreCalculationWorkflowNodeId(String value) {
    public ScoreCalculationWorkflowNodeId(String value) {
        requireNonNull(value, "value must not be null");
        if (value.isBlank()) {
            throw new IllegalArgumentException("value must not be blank");
        }
        this.value = value;
    }
}
