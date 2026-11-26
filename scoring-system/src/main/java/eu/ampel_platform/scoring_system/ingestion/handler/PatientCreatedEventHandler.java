package eu.ampel_platform.scoring_system.ingestion.handler;

import eu.ampel_platform.messaging_sdk.AmpelEventHandler;
import eu.ampel_platform.messaging_sdk.generated.events.influx.AmpelPatientCreatedEvent;
import eu.ampel_platform.scoring_system.persistence.PatientPersistenceMapper;
import eu.ampel_platform.scoring_system.persistence.repository.PatientRepository;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Component;

import static java.util.Objects.requireNonNull;

@Slf4j
@Component
public final class PatientCreatedEventHandler implements AmpelEventHandler<AmpelPatientCreatedEvent> {

    private final PatientRepository patientRepository;

    public PatientCreatedEventHandler(@NotNull PatientRepository patientRepository) {
        this.patientRepository = requireNonNull(patientRepository, "patient repository must not be null");
    }

    @Override
    public Class<AmpelPatientCreatedEvent> getHandledEventType() {
        return AmpelPatientCreatedEvent.class;
    }

    @Override
    public void handleEvent(AmpelPatientCreatedEvent event) {
        log.debug("handling creation event for patient with ID '{}'",
                event.getPatientId());

        var patientDto = PatientPersistenceMapper.toPatientDto(event);
        patientRepository.save(patientDto);
    }
}
