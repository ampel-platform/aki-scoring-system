package eu.ampel_platform.scoring_system.processing;

import lombok.AccessLevel;
import lombok.Getter;
import org.jetbrains.annotations.NotNull;

import static java.util.Objects.requireNonNull;

public abstract class ScoreCalculationExecutionBranchRouter<I> {
    @Getter(AccessLevel.PACKAGE)
    private final String identifier;

    public ScoreCalculationExecutionBranchRouter(@NotNull String identifier) {
        requireNonNull(identifier, "identifier must not be null");
        if (identifier.isBlank()) {
            throw new IllegalArgumentException("identifier must not be blank");
        }

        this.identifier = identifier;
    }

    public abstract String determineNextExecutionNode(@NotNull final I data) throws ScoreCalculationExecutionException;
}
