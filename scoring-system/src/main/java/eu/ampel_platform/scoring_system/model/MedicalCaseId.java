package eu.ampel_platform.scoring_system.model;

import org.jetbrains.annotations.NotNull;

import static java.util.Objects.requireNonNull;

/**
 * Describes the identifier of a medical case.
 *
 * @param id value of the identifier
 * @since 1.0.0
 */
public record MedicalCaseId(@NotNull String id) {
    public MedicalCaseId {
        requireNonNull(id, "identifier must not be null");
        if (id.isBlank()) {
            throw new IllegalArgumentException("identifier must not be blank");
        }
    }
}
