package eu.ampel_platform.scoring_system.processing;

import lombok.Getter;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

import static java.util.Objects.requireNonNull;

public final class ScoreCalculationExecutionContext {

    @Getter
    private final UUID scoreCalculationExecutionIdentifier;

    public ScoreCalculationExecutionContext(@NotNull UUID scoreCalculationExecutionIdentifier) {
        this.scoreCalculationExecutionIdentifier = requireNonNull(scoreCalculationExecutionIdentifier,
                "identifier must not be null");
    }
}
