package eu.ampel_platform.scoring_system.persistence;

import eu.ampel_platform.messaging_sdk.generated.events.influx.AmpelPatientAssignedMedicalCase;
import eu.ampel_platform.messaging_sdk.generated.events.influx.AmpelPatientCreatedEvent;
import eu.ampel_platform.messaging_sdk.generated.events.influx.AmpelPatientDiedEvent;
import eu.ampel_platform.messaging_sdk.generated.events.influx.AmpelPatientUpdatedEvent;
import eu.ampel_platform.scoring_system.persistence.dto.PatientDTO;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

public final class PatientPersistenceMapper {

    private PatientPersistenceMapper() {
    }

    public static PatientDTO toPatientDto(AmpelPatientCreatedEvent event) {
        return PatientDTO.builder(event.getPatientId())
                .dateOfBirth(Optional.ofNullable(event.getDateOfBirth())
                        .map(MapperUtil::toInstant)
                        .map(MapperUtil::toLocalDate)
                        .orElse(null))
                .medicalCaseId(null)
                .deceased(false)
                .build();
    }

    public static PatientDTO toPatientDto(PatientDTO currentDto, AmpelPatientUpdatedEvent event) {
        return newBuilderInstanceByCopy(currentDto)
                .dateOfBirth(Optional.ofNullable(event.getDateOfBirth())
                        .map(MapperUtil::toInstant)
                        .map(MapperUtil::toLocalDate)
                        .orElse(null))
                .build();
    }

    public static PatientDTO toPatientDto(PatientDTO currentDto, AmpelPatientDiedEvent event) {
        return newBuilderInstanceByCopy(currentDto)
                .deceased(true)
                .build();
    }

    public static PatientDTO toPatientDto(PatientDTO currentDto, AmpelPatientAssignedMedicalCase event) {
        return newBuilderInstanceByCopy(currentDto)
                .medicalCaseId(event.getMedicalCaseId())
                .build();
    }

    private static PatientDTO.PatientDTOBuilder newBuilderInstanceByCopy(@NotNull PatientDTO currentDto) {
        return PatientDTO.builder(currentDto.getPatientId())
                .medicalCaseId(currentDto.getMedicalCaseId())
                .dateOfBirth(currentDto.getDateOfBirth())
                .deceased(currentDto.isDeceased());
    }
}
