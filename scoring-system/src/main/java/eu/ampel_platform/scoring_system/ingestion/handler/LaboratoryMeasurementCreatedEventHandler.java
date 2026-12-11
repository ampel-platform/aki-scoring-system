package eu.ampel_platform.scoring_system.ingestion.handler;

import eu.ampel_platform.messaging_sdk.AmpelEventHandler;
import eu.ampel_platform.messaging_sdk.generated.events.influx.AmpelLabMeasurementCreatedEvent;
import eu.ampel_platform.scoring_system.persistence.LaboratoryMeasurementPersistenceMapper;
import eu.ampel_platform.scoring_system.persistence.repository.LaboratoryMeasurementRepository;
import eu.ampel_platform.scoring_system.processing.ScoreCalculationExecutionTrigger;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Component;

import static java.util.Objects.requireNonNull;

@Slf4j
@Component
public final class LaboratoryMeasurementCreatedEventHandler implements AmpelEventHandler<AmpelLabMeasurementCreatedEvent> {

    private final LaboratoryMeasurementRepository laboratoryMeasurementRepository;
    private final LaboratoryMeasurementEventFilter laboratoryMeasurementEventFilter;
    private final ScoreCalculationExecutionTrigger scoreCalculationExecutionTrigger;

    public LaboratoryMeasurementCreatedEventHandler(
            @NotNull LaboratoryMeasurementRepository laboratoryMeasurementRepository,
            @NotNull LaboratoryMeasurementEventFilter laboratoryMeasurementEventFilter,
            @NotNull ScoreCalculationExecutionTrigger scoreCalculationExecutionTrigger) {
        this.laboratoryMeasurementRepository = requireNonNull(laboratoryMeasurementRepository,
                "laboratory measurement repository must not be null");
        this.laboratoryMeasurementEventFilter = requireNonNull(laboratoryMeasurementEventFilter,
                "laboratory measurement event filter must not be null");
        this.scoreCalculationExecutionTrigger = requireNonNull(scoreCalculationExecutionTrigger,
                "score calculation execution trigger must not be null");
    }

    @Override
    public Class<AmpelLabMeasurementCreatedEvent> getHandledEventType() {
        return AmpelLabMeasurementCreatedEvent.class;
    }

    @Override
    public void handleEvent(AmpelLabMeasurementCreatedEvent event) {
        log.debug("handling creation event for laboratory measurement with ID '{}'",
                event.getLabMeasurementId());

        if (!laboratoryMeasurementEventFilter.isUsableLaboratoryMeasurement(event)) {
            log.info("dropping unusable creation event for laboratory measurement with ID '{}'",
                    event.getLabMeasurementId());
            return;
        }

        var laboratoryMeasurementDto = LaboratoryMeasurementPersistenceMapper.toLaboratoryMeasurementDto(event);
        laboratoryMeasurementRepository.save(laboratoryMeasurementDto);

        if (laboratoryMeasurementEventFilter.containsWorkflowTriggeringLabCode(event)) {
            log.info("triggering score calculation due to receiving laboratory measurement with ID '{}'",
                    event.getLabMeasurementId());

//            scoreCalculationExecutionTrigger.triggerScoreCalculationExecution();
        }
    }
}
