package eu.ampel_platform.scoring_system.processing.aki.steps;

import eu.ampel_platform.scoring_system.processing.ScoreCalculationExecutionTask;
import eu.ampel_platform.scoring_system.processing.aki.model.CreatinineMeasurement;
import org.jetbrains.annotations.NotNull;

import java.time.temporal.ChronoUnit;
import java.util.Comparator;
import java.util.List;

public final class PreviousCreatinineValueExists7d
        implements ScoreCalculationExecutionTask<PreviousCreatinineValueExists7d.Input, Boolean> {

    @Override
    public Boolean execute(@NotNull PreviousCreatinineValueExists7d.Input input) {
        var previousCreatinineValuesLast7Days = input.creatinineMeasurements().stream().filter(
                        cm -> !cm.equals(input.referenceMeasurement()))
                .filter(cm -> cm.measuringTime().isAfter(
                        input.referenceMeasurement().measuringTime().minus(168, ChronoUnit.HOURS))
                        && cm.measuringTime().isBefore(input.referenceMeasurement().measuringTime()))
                .sorted(Comparator.comparing(CreatinineMeasurement::measuringTime))
                .toList();

        return !previousCreatinineValuesLast7Days.isEmpty();
    }

    public record Input(
            @NotNull CreatinineMeasurement referenceMeasurement,
            @NotNull List<CreatinineMeasurement> creatinineMeasurements
    ) {
    }
}
