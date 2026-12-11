package eu.ampel_platform.scoring_system.scoring_lib;

import lombok.Getter;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

import static java.util.Objects.requireNonNull;

public final class CalculatedScore {
    @Getter
    private final Score score;
    private final String severity;
    private final String severityComment;

    private CalculatedScore(@NotNull Score score,
                            String severity,
                            String severityComment) {
        this.score = score;
        this.severity = severity;
        this.severityComment = severityComment;
    }

    public static CalculatedScore withoutSeverity(
            @NotNull Score score) {
        requireNonNull(score, "score must not be null");
        return new CalculatedScore(score, null, null);
    }

    public static CalculatedScore withSeverity(
            @NotNull Score score,
            @NotNull String severity,
            String severityComment) {
        requireNonNull(score, "score must not be null");
        requireNonNull(severity, "severity must not be null");
        if (severity.isBlank()) {
            throw new IllegalArgumentException("severity must not be blank");
        }
        return new CalculatedScore(score, severity, severityComment);
    }

    public Optional<String> getSeverity() {
        return Optional.ofNullable(severity);
    }

    public Optional<String> getSeverityComment() {
        return Optional.ofNullable(severityComment);
    }
}
