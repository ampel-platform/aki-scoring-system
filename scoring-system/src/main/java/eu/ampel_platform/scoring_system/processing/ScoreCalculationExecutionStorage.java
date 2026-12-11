package eu.ampel_platform.scoring_system.processing;

import org.jetbrains.annotations.NotNull;

public interface ScoreCalculationExecutionStorage<T extends Enum<?>> {
    void write(@NotNull final T key, @NotNull Object value);

    // TODO: maybe think about an optional here? Otherwise, throw an exception (runtime) indicating that a storage
    //       entry is missing!
    <O> O read(@NotNull final T key, @NotNull Class<O> typeHint);
}
