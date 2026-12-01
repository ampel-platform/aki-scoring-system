package eu.ampel_platform.scoring_system_validation.csv.transform;

import eu.ampel_platform.messaging_sdk.AmpelMessageSerde;
import eu.ampel_platform.messaging_sdk.generated.AmpelMessage;
import eu.ampel_platform.messaging_sdk.generated.events.influx.AmpelProcedureCreatedEvent;
import eu.ampel_platform.scoring_system_validation.csv.model.procedure.ProcedureData;
import org.jetbrains.annotations.NotNull;

import java.time.ZoneOffset;
import java.util.function.Supplier;

public final class ProcedureEventTransformer extends BaseTransformer<ProcedureData> {

    public ProcedureEventTransformer(
            @NotNull CsvToBeanFactory csvToBeanFactory,
            @NotNull AmpelMessageSerde ampelSerde) {
        super(csvToBeanFactory, ampelSerde);
    }

    @Override
    Supplier<Class<ProcedureData>> getRawValidationDataTypeSupplier() {
        return () -> ProcedureData.class;
    }

    @Override
    @NotNull AmpelMessage transformRawValidationData(@NotNull ProcedureData data) {
        var message = AmpelProcedureCreatedEvent.newBuilder()
                .setProcedureId(data.getId())
                .setMedicalCaseId(data.getMedicalCaseId())
                .setProcedureCode(data.getCode())
                .setConductedAt(TransformerUtil.toProtobufTimestamp(data.getPerformedOn().toInstant(ZoneOffset.UTC)))
                .build();

        return ampelSerde.wrapEvent(data.getMedicalCaseId(),
                message,
                data.getPerformedOn().toInstant(ZoneOffset.UTC));
    }
}
