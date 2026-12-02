package eu.ampel_platform.scoring_system.ingestion.handler;

import eu.ampel_platform.messaging_sdk.AmpelEventHandler;
import eu.ampel_platform.messaging_sdk.generated.events.influx.AmpelPatientAssignedMedicalCase;
import eu.ampel_platform.scoring_system.persistence.PatientPersistenceMapper;
import eu.ampel_platform.scoring_system.persistence.repository.PatientRepository;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Component;

import static java.util.Objects.requireNonNull;

@Slf4j
@Component
public final class MedicalCaseAssignedEventHandler implements AmpelEventHandler<AmpelPatientAssignedMedicalCase> {

    private final PatientRepository patientRepository;

    public MedicalCaseAssignedEventHandler(@NotNull PatientRepository patientRepository) {
        this.patientRepository = requireNonNull(patientRepository, "patient repository must not be null");
    }

    @Override
    public Class<AmpelPatientAssignedMedicalCase> getHandledEventType() {
        return AmpelPatientAssignedMedicalCase.class;
    }

    @Override
    public void handleEvent(AmpelPatientAssignedMedicalCase event) {
        log.debug("handling medical case assignment event for patient with ID '{}'",
                event.getPatientId());

        var patient = patientRepository.findById(event.getPatientId());
        if (patient.isEmpty()) {
            log.warn("dropping medical case assignment event for medical case with ID '{}' because patient with ID '{}' could not be found",
                    event.getMedicalCaseId(), event.getPatientId());
            return;
        }

        var patientDto = PatientPersistenceMapper.toPatientDto(patient.get(), event);
        patientRepository.save(patientDto);
    }
}
