package eu.ampel_platform.scoring_system.processing;

import lombok.Getter;
import org.jetbrains.annotations.NotNull;

import java.util.function.Predicate;

import static java.util.Objects.requireNonNull;

// TODO: this can actually be a record!
public final class ScoreCalculationStepTransition {
    @Getter
    private final ScoreCalculationStep from;
    @Getter
    private final ScoreCalculationStep to;
    private final Predicate<ScoreCalculationExecutionStorage> condition;

    private ScoreCalculationStepTransition(
            @NotNull ScoreCalculationStep from,
            @NotNull ScoreCalculationStep to,
            Predicate<ScoreCalculationExecutionStorage> condition) {
        this.from = from;
        this.to = to;
        this.condition = condition;
    }

    public static ScoreCalculationStepTransition conditionally(
            @NotNull ScoreCalculationStep from,
            @NotNull ScoreCalculationStep to,
            @NotNull Predicate<ScoreCalculationExecutionStorage> condition) {
        requireNonNull(from, "originating score calculation step must not be null");
        requireNonNull(to, "targeted score calculation step must not be null");
        requireNonNull(condition, "condition must not be null for a conditional transition");
        return new ScoreCalculationStepTransition(from, to, condition);
    }

    public static ScoreCalculationStepTransition unconditionally(
            @NotNull ScoreCalculationStep from,
            @NotNull ScoreCalculationStep to) {
        requireNonNull(from, "originating score calculation step must not be null");
        requireNonNull(to, "targeted score calculation step must not be null");
        return new ScoreCalculationStepTransition(from, to, null);
    }

    public boolean isConditionSatisfied(@NotNull ScoreCalculationExecutionStorage storage) {
        if (condition == null) {
            // this is a shortcut, so that the callee must not know about this being a conditional or
            // unconditional transition
            return true;
        }
        return condition.test(storage);
    }
}
