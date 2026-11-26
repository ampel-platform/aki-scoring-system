package eu.ampel_platform.scoring_system.persistence;

import eu.ampel_platform.messaging_sdk.generated.events.influx.AmpelLabMeasurementCreatedEvent;
import eu.ampel_platform.scoring_system.persistence.dto.LaboratoryMeasurementDTO;

public final class LaboratoryMeasurementPersistenceMapper {

    private LaboratoryMeasurementPersistenceMapper() {
    }

    public static LaboratoryMeasurementDTO toLaboratoryMeasurementDto(AmpelLabMeasurementCreatedEvent event) {
        return LaboratoryMeasurementDTO.builder()
                .measurementId(event.getLabMeasurementId())
                .medicalCaseId(event.getMedicalCaseId())
                .orderId(event.getLabMeasurementOrderId())
                .analyte(event.getLabMeasuringCode())
                .analyteValue(event.getLabMeasuringValue())
                .analyteUnit(event.getLabMeasuringUnit())
                .originatingSystem(event.getLabMeasuringSystem())
                .measuringTime(MapperUtil.toInstant(event.getMeasuredAt()))
                .build();
    }
}
