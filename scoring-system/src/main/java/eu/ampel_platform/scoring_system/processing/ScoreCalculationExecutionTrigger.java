package eu.ampel_platform.scoring_system.processing;

import eu.ampel_platform.scoring_system.persistence.dto.LaboratoryMeasurementDTO;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

import static java.util.Objects.requireNonNull;

public final class ScoreCalculationExecutionTrigger {
//    private final ScoreCalculationExecution execution;
    private final ScoreCalculationExecutionScheduler executionScheduler;
    private final ScoreCalculationExecutionStorageFactory executionStorageFactory;

    public ScoreCalculationExecutionTrigger(
//            @NotNull ScoreCalculationExecution execution,
            @NotNull ScoreCalculationExecutionScheduler executionScheduler,
            @NotNull ScoreCalculationExecutionStorageFactory executionStorageFactory) {
//        this.execution = requireNonNull(execution,
//                "score calculation execution must not be null");
        this.executionScheduler = requireNonNull(executionScheduler,
                "score calculation execution scheduler must not be null");
        this.executionStorageFactory = requireNonNull(executionStorageFactory,
                "score calculation execution factory must not be null");
    }

    public Optional<CalculatedScore> triggerScoreCalculationExecution(
            @NotNull LaboratoryMeasurementDTO laboratoryMeasurementDTO) {
        // TODO: hier muss noch ein Check rein - enthält der Storage-Kram alle benötigten Informationen?
        //       Erst dann kann tatsächlich getriggert werden.

//        executionScheduler.scheduleExecution(
//                execution,
//                executionStorageFactory.createStorage(),
//                laboratoryMeasurementDTO.getMedicalCaseId());

        return Optional.empty();
    }


}
