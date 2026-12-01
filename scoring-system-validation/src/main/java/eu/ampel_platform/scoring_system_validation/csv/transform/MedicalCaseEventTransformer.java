package eu.ampel_platform.scoring_system_validation.csv.transform;

import eu.ampel_platform.messaging_sdk.AmpelMessageSerde;
import eu.ampel_platform.messaging_sdk.generated.AmpelMessage;
import eu.ampel_platform.messaging_sdk.generated.events.influx.AmpelPatientAssignedMedicalCase;
import eu.ampel_platform.scoring_system_validation.csv.model.medcase.MedicalCaseData;
import org.jetbrains.annotations.NotNull;

import java.time.ZoneOffset;
import java.util.function.Supplier;

public final class MedicalCaseEventTransformer extends BaseTransformer<MedicalCaseData> {

    public MedicalCaseEventTransformer(
            @NotNull CsvToBeanFactory csvToBeanFactory,
            @NotNull AmpelMessageSerde ampelSerde) {
        super(csvToBeanFactory, ampelSerde);
    }

    @Override
    Supplier<Class<MedicalCaseData>> getRawValidationDataTypeSupplier() {
        return () -> MedicalCaseData.class;
    }

    @Override
    @NotNull AmpelMessage transformRawValidationData(@NotNull MedicalCaseData data) {
        var message = AmpelPatientAssignedMedicalCase.newBuilder()
                .setMedicalCaseId(data.getId())
                .setPatientId(data.getPatientId())
                .build();

        return ampelSerde.wrapEvent(data.getId(),
                message,
                data.getCreationDate().atStartOfDay().toInstant(ZoneOffset.UTC));
    }
}
