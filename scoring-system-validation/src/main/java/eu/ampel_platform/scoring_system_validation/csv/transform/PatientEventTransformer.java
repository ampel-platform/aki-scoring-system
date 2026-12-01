package eu.ampel_platform.scoring_system_validation.csv.transform;

import eu.ampel_platform.messaging_sdk.AmpelMessageSerde;
import eu.ampel_platform.messaging_sdk.generated.AmpelMessage;
import eu.ampel_platform.messaging_sdk.generated.events.influx.AmpelPatientCreatedEvent;
import eu.ampel_platform.scoring_system_validation.csv.model.patient.PatientData;
import org.jetbrains.annotations.NotNull;

import java.time.ZoneOffset;
import java.util.function.Supplier;

public final class PatientEventTransformer extends BaseTransformer<PatientData> {

    public PatientEventTransformer(
            @NotNull CsvToBeanFactory csvToBeanFactory,
            @NotNull AmpelMessageSerde ampelSerde) {
        super(csvToBeanFactory, ampelSerde);
    }

    @Override
    Supplier<Class<PatientData>> getRawValidationDataTypeSupplier() {
        return () -> PatientData.class;
    }

    @Override
    @NotNull AmpelMessage transformRawValidationData(@NotNull PatientData data) {
        var message = AmpelPatientCreatedEvent.newBuilder()
                .setPatientId(data.getId())
                .setDateOfBirth(TransformerUtil.toProtobufTimestamp(
                        data.getDateOfBirth().atStartOfDay(ZoneOffset.UTC).toInstant()))
                .build();

        return ampelSerde.wrapEvent(data.getId(),
                message,
                data.getCreationDate().atStartOfDay(ZoneOffset.UTC).toInstant());
    }
}
