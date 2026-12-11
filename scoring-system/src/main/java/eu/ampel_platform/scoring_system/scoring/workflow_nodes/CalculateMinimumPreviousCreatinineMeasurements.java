package eu.ampel_platform.scoring_system.scoring.workflow_nodes;

import eu.ampel_platform.scoring_system.scoring.AkiScoreCalculationWorkflowContext;
import eu.ampel_platform.scoring_system.scoring.model.inbound.CreatinineMeasurement;
import eu.ampel_platform.scoring_system.scoring_lib.ScoreCalculationWorkflowException;
import eu.ampel_platform.scoring_system.scoring_lib.ScoreCalculationWorkflowNode;
import org.jetbrains.annotations.NotNull;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public final class CalculateMinimumPreviousCreatinineMeasurements
        extends ScoreCalculationWorkflowNode<AkiScoreCalculationWorkflowContext> {
    public CalculateMinimumPreviousCreatinineMeasurements() {
        super("calculate-minimum-creatinine-measurements-last-2-and-7-days");
    }

    @Override
    public @NotNull AkiScoreCalculationWorkflowContext execute(
            @NotNull AkiScoreCalculationWorkflowContext context) throws ScoreCalculationWorkflowException {

        var previousCreatinineMeasurements = context.getWorkflowInboundData()
                .getCreatinineMeasurementsWithoutTriggerMeasurement();

        var referenceTime = context.getWorkflowInboundData().getScoreCalculationTrigger().measuringTime();

        var workingContext = context;
        var minCreatinineMeasurementLast2Days = calculateMinimumCreatinineMeasurementInLastHours(
                previousCreatinineMeasurements, referenceTime, 48);
        if (minCreatinineMeasurementLast2Days.isPresent()) {
            workingContext = workingContext.registerMinimumCreatinineInLast2Days(
                    minCreatinineMeasurementLast2Days.get());
        }

        var minCreatinineMeasurementLast7Days = calculateMinimumCreatinineMeasurementInLastHours(
                previousCreatinineMeasurements, referenceTime, 168);
        if (minCreatinineMeasurementLast7Days.isPresent()) {
            workingContext = workingContext.registerMinimumCreatinineInLast7Days(
                    minCreatinineMeasurementLast7Days.get());
        }

        return workingContext;
    }

    private Optional<CreatinineMeasurement> calculateMinimumCreatinineMeasurementInLastHours(
            List<CreatinineMeasurement> creatinineMeasurements,
            Instant referenceTime,
            int hours) {
        return creatinineMeasurements.stream()
                .filter(cm -> cm.measuringTime()
                        .isAfter(referenceTime.minus(hours, ChronoUnit.HOURS))
                        && cm.measuringTime().isBefore(referenceTime))
                .min(Comparator.comparing(CreatinineMeasurement::value));
    }
}
