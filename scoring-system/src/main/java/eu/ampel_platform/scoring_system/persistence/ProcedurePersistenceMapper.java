package eu.ampel_platform.scoring_system.persistence;

import eu.ampel_platform.messaging_sdk.generated.events.influx.AmpelProcedureCreatedEvent;
import eu.ampel_platform.scoring_system.persistence.dto.ProcedureDTO;

public final class ProcedurePersistenceMapper {

    private ProcedurePersistenceMapper() {
    }

    public static ProcedureDTO toProcedureDto(AmpelProcedureCreatedEvent event) {
        return ProcedureDTO.builder()
                .procedureId(event.getProcedureId())
                .procedureCode(event.getProcedureCode())
                .medicalCaseId(event.getMedicalCaseId())
                .conductionTime(MapperUtil.toInstant(event.getConductedAt()))
                .build();
    }
}
