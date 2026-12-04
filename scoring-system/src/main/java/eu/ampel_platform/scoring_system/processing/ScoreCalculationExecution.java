package eu.ampel_platform.scoring_system.processing;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static java.util.Objects.requireNonNull;

@Slf4j
public final class ScoreCalculationExecution {
    private final ScoreCalculationStep initialStep;
    private final Map<ScoreCalculationStep, List<ScoreCalculationStepTransition>> stepTransitions;

    private ScoreCalculationExecution(
            ScoreCalculationExecutionBuilder builder) {

        // Overall checks
        if (builder.getInitialStep() == null) {
            throw new IllegalArgumentException("an initial step is required");
        }
        if (builder.getTransitions() == null) {
            throw new IllegalArgumentException("transitions must not be null. If you don't need transitions then use an empty list");
        }

        // Logical checks
        if (!builder.getTransitions().isEmpty() && builder.getTransitions().stream()
                .noneMatch(t -> t.getFrom().equals(builder.getInitialStep()))) {
            throw new IllegalArgumentException(
                    "no transition exists to transition from the initial score calculation step to another");
        }

        // Build
        this.initialStep = builder().getInitialStep();
        this.stepTransitions = builder.getTransitions().stream()
                .collect(Collectors.toMap(
                        ScoreCalculationStepTransition::getFrom,
                        List::of,
                        (a, b) -> Stream.concat(a.stream(), b.stream()).toList(),
                        HashMap::new));
    }
    
    public CalculatedScore execute(
            @NotNull ScoreCalculationExecutionContext ctx,
            @NotNull ScoreCalculationExecutionStorage executionStorage) throws ScoreCalculationExecutionException {
        requireNonNull(ctx, "execution context must not be null");
        requireNonNull(executionStorage, "execution storage must not be null");

        log.info("running score calculation execution '{}'", ctx.getScoreCalculationExecutionIdentifier());
        var currentScoreCalculationStep = initialStep;

        try {
            while (currentScoreCalculationStep != null) {
                log.debug("running step '{}' in score calculation execution '{}'",
                        currentScoreCalculationStep.getStepName(),
                        ctx.getScoreCalculationExecutionIdentifier());
                var potentialScore = currentScoreCalculationStep.provideExecutionFn().get().apply(executionStorage);
                if (potentialScore.isPresent()) {
                    // we stop right here since a score got calculated
                    return potentialScore.get();
                }

                var transitions = stepTransitions.get(currentScoreCalculationStep);
                if (transitions == null) {
                    currentScoreCalculationStep = null;
                    continue;
                }

                currentScoreCalculationStep = null;
                for (final ScoreCalculationStepTransition transition : transitions) {
                    if (transition.isConditionSatisfied(executionStorage)) {
                        currentScoreCalculationStep = transition.getTo();
                        break;
                    }
                }
            }

            return CalculatedScore.withoutSeverity(Score.GREEN);
        } catch (Exception e) {
            throw new ScoreCalculationExecutionException(e);
        }
    }

    public static ScoreCalculationExecutionBuilder builder() {
        return new ScoreCalculationExecutionBuilder();
    }

    @Getter(AccessLevel.PRIVATE)
    public static class ScoreCalculationExecutionBuilder {
        private ScoreCalculationStep initialStep;
        private List<ScoreCalculationStepTransition> transitions;

        public ScoreCalculationExecutionBuilder withInitialStep(
                @NotNull ScoreCalculationStep initialStep) {
            this.initialStep = initialStep;
            return this;
        }

        public ScoreCalculationExecutionBuilder withScoreCalculationStepTransitions(
                @NotNull List<ScoreCalculationStepTransition> transitions) {
            this.transitions = transitions;
            return this;
        }

        public ScoreCalculationExecution build() {
            return new ScoreCalculationExecution(this);
        }
    }
}
