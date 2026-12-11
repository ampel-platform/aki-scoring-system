package eu.ampel_platform.scoring_system.processing.aki.steps;

import eu.ampel_platform.scoring_system.processing.ScoreCalculationExecutionTask;
import eu.ampel_platform.scoring_system.processing.aki.model.CreatinineMeasurement;
import org.jetbrains.annotations.NotNull;

import java.time.temporal.ChronoUnit;
import java.util.Comparator;
import java.util.List;

public final class CalculateMinimumCreatinineValues
        implements ScoreCalculationExecutionTask<CalculateMinimumCreatinineValues.Input,
                CalculateMinimumCreatinineValues.Output> {


    @Override
    public Output execute(@NotNull CalculateMinimumCreatinineValues.Input input) {
        var considerableCreatinineMeasurements = input.creatinineMeasurements().stream()
                .filter(cm -> !cm.equals(input.referenceMeasurement()))
                .toList();

        var minCreatinineMeasurementLast2Days = considerableCreatinineMeasurements.stream()
                .filter(cm -> cm.measuringTime()
                        .isAfter(input.referenceMeasurement().measuringTime()
                                .minus(48, ChronoUnit.HOURS))
                        && cm.measuringTime().isBefore(input.referenceMeasurement().measuringTime()))
                .min(Comparator.comparing(CreatinineMeasurement::value))
                .orElse(null);

        var minCreatinineMeasurementLast7Days = considerableCreatinineMeasurements.stream()
                .filter(cm -> cm.measuringTime()
                        .isAfter(input.referenceMeasurement().measuringTime()
                                .minus(168, ChronoUnit.HOURS))
                        && cm.measuringTime().isBefore(input.referenceMeasurement().measuringTime()))
                .min(Comparator.comparing(CreatinineMeasurement::value))
                .orElse(null);

        return new Output(minCreatinineMeasurementLast2Days, minCreatinineMeasurementLast7Days);
    }

    public record Input(
            @NotNull CreatinineMeasurement referenceMeasurement,
            @NotNull List<CreatinineMeasurement> creatinineMeasurements
    ) {
    }

    public record Output(
            CreatinineMeasurement minCreatinineMeasurementLast2Days,
            CreatinineMeasurement minCreatinineMeasurementLast7Days
    ) {
    }
}
