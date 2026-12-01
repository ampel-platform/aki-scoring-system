package eu.ampel_platform.scoring_system_validation.csv.transform;

import eu.ampel_platform.messaging_sdk.AmpelMessageSerde;
import eu.ampel_platform.messaging_sdk.generated.AmpelMessage;
import eu.ampel_platform.messaging_sdk.generated.events.influx.AmpelLabMeasurementCreatedEvent;
import eu.ampel_platform.scoring_system_validation.csv.model.lab.LaboratoryMeasurementData;
import org.jetbrains.annotations.NotNull;

import java.time.ZoneOffset;
import java.util.UUID;
import java.util.function.Supplier;

public final class LaboratoryMeasurementEventTransformer extends BaseTransformer<LaboratoryMeasurementData> {

    public LaboratoryMeasurementEventTransformer(
            @NotNull CsvToBeanFactory csvToBeanFactory,
            @NotNull AmpelMessageSerde ampelSerde) {
        super(csvToBeanFactory, ampelSerde);
    }

    @Override
    Supplier<Class<LaboratoryMeasurementData>> getRawValidationDataTypeSupplier() {
        return () -> LaboratoryMeasurementData.class;
    }

    @Override
    @NotNull AmpelMessage transformRawValidationData(@NotNull LaboratoryMeasurementData data) {
        var message = AmpelLabMeasurementCreatedEvent.newBuilder()
                .setLabMeasurementId(UUID.randomUUID().toString())
                .setMedicalCaseId(data.getMedicalCaseId())
                .setLabMeasurementOrderId(data.getOrderId())
                .setLabMeasuringCode(data.getAnalyte())
                .setLabMeasuringValue(data.getAnalyteValue())
                .setLabMeasuringUnit(data.getAnalyteUnit())
                .setMeasuredAt(TransformerUtil.toProtobufTimestamp(data.getMeasuredAt().toInstant(ZoneOffset.UTC)))
                .setLabMeasuringSystem(data.getOriginatingSystem())
                .build();

        return ampelSerde.wrapEvent(data.getMedicalCaseId(),
                message,
                data.getCreatedAt().toInstant(ZoneOffset.UTC));
    }
}
