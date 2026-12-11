package eu.ampel_platform.scoring_system.processing.aki.router;

import eu.ampel_platform.scoring_system.processing.ScoreCalculationExecutionBranchRouter;
import eu.ampel_platform.scoring_system.processing.ScoreCalculationExecutionTask;
import eu.ampel_platform.scoring_system.processing.aki.model.InboundScoreCalculationInformation;
import org.jetbrains.annotations.NotNull;

public final class ProcessCalculateMinimumCreatinineValues
        extends ScoreCalculationExecutionBranchRouter<InboundScoreCalculationInformation> {

//    private final ScoreCalculationExecutionTask<>

    public ProcessCalculateMinimumCreatinineValues() {
        super(RouterIdentifier.PROCESS__CALCULATE_MINIMUM_CREATININE_VALUES.getValue());
    }

    @Override
    public String determineNextExecutionNode(@NotNull InboundScoreCalculationInformation data) {


        return "";
    }
}
