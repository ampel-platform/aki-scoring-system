package eu.ampel_platform.scoring_system.scoring;

import eu.ampel_platform.scoring_system.scoring.model.inbound.CreatinineMeasurement;
import eu.ampel_platform.scoring_system.scoring.model.inbound.InboundScoreCalculationInformation;
import eu.ampel_platform.scoring_system.scoring_lib.CalculatedScore;
import eu.ampel_platform.scoring_system.scoring_lib.ScoreCalculationWorkflowContext;
import lombok.Builder;
import lombok.Getter;
import lombok.NonNull;
import org.jetbrains.annotations.NotNull;

@Getter
@Builder
public final class AkiScoreCalculationWorkflowContext implements ScoreCalculationWorkflowContext {
    @NonNull
    private final InboundScoreCalculationInformation workflowInboundData; // TODO: this needs to be immutable
    private final CreatinineMeasurement minimumCreatinineMeasuredInLast2Days;
    private final CreatinineMeasurement minimumCreatinineMeasuredInLast7Days;
    private final CalculatedScore calculatedScore;


    public AkiScoreCalculationWorkflowContext registerMinimumCreatinineInLast2Days(
            @NotNull CreatinineMeasurement measurement) {
        // TODO: implement validation here!
        return AkiScoreCalculationWorkflowContext.builder()
                .workflowInboundData(workflowInboundData)
                .minimumCreatinineMeasuredInLast2Days(measurement)
                .minimumCreatinineMeasuredInLast7Days(getMinimumCreatinineMeasuredInLast7Days())
                .calculatedScore(getCalculatedScore())
                .build();
    }

    public AkiScoreCalculationWorkflowContext registerMinimumCreatinineInLast7Days(
            @NotNull CreatinineMeasurement measurement) {
        // TODO: implement validation here!
        return AkiScoreCalculationWorkflowContext.builder()
                .workflowInboundData(workflowInboundData)
                .minimumCreatinineMeasuredInLast2Days(getMinimumCreatinineMeasuredInLast2Days())
                .minimumCreatinineMeasuredInLast7Days(measurement)
                .calculatedScore(getCalculatedScore())
                .build();
    }

    public @NotNull AkiScoreCalculationWorkflowContext registerCalculatedScore(
            @NotNull CalculatedScore score) {
        return AkiScoreCalculationWorkflowContext.builder()
                .workflowInboundData(workflowInboundData)
                .minimumCreatinineMeasuredInLast2Days(getMinimumCreatinineMeasuredInLast2Days())
                .minimumCreatinineMeasuredInLast7Days(getMinimumCreatinineMeasuredInLast7Days())
                .calculatedScore(score)
                .build();
    }
}
