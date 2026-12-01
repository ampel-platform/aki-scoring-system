package eu.ampel_platform.scoring_system_validation.validation;

import com.google.protobuf.Timestamp;
import eu.ampel_platform.messaging_sdk.AmpelMessageSerde;
import eu.ampel_platform.messaging_sdk.generated.AmpelMessage;
import eu.ampel_platform.scoring_system_validation.Config;
import eu.ampel_platform.scoring_system_validation.csv.transform.*;
import org.jetbrains.annotations.NotNull;

import java.io.FileNotFoundException;
import java.io.InputStreamReader;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;

import static java.util.Objects.requireNonNull;

public final class ValidationDataFactory {

    private final CsvToBeanFactory csvToBeanFactory;
    private final AmpelMessageSerde ampelMessageSerde;

    public ValidationDataFactory(@NotNull CsvToBeanFactory csvToBeanFactory,
                                 @NotNull AmpelMessageSerde ampelMessageSerde) {
        this.csvToBeanFactory = requireNonNull(csvToBeanFactory, "CSV bean factory must not be null");
        this.ampelMessageSerde = requireNonNull(ampelMessageSerde, "AMPEL message serde must not be null");
    }

    public @NotNull ValidationData newValidationDataFrom(@NotNull Config config) throws ValidationDataException {
        try {
            var patientValidationInfluxEvents =
                    createValidationDataEventTransformer(TransformerType.PATIENT)
                            .apply(config.getPatientValidationDataStreamReader());
            var procedureValidationInfluxEvents =
                    createValidationDataEventTransformer(TransformerType.PROCEDURE)
                            .apply(config.getProcedureValidationDataStreamReader());
            var medicalCaseValidationInfluxEvents =
                    createValidationDataEventTransformer(TransformerType.MEDICAL_CASE)
                            .apply(config.getMedicalCaseValidationDataStreamReader());
            var laboratoryMeasurementValidationInfluxEvents =
                    createValidationDataEventTransformer(TransformerType.LABORATORY_MEASUREMENT)
                            .apply(config.getLaboratoryMeasurementValidationDataStreamReader());


            var influxEvents = new ArrayList<AmpelMessage>(
                    patientValidationInfluxEvents.size()
                            + procedureValidationInfluxEvents.size()
                            + medicalCaseValidationInfluxEvents.size()
                            + laboratoryMeasurementValidationInfluxEvents.size());

            influxEvents.addAll(patientValidationInfluxEvents);
            influxEvents.addAll(procedureValidationInfluxEvents);
            influxEvents.addAll(medicalCaseValidationInfluxEvents);
            influxEvents.addAll(laboratoryMeasurementValidationInfluxEvents);

            return new ValidationData(
                    sortInfluxEventsByTime(influxEvents));
        } catch (FileNotFoundException e) {
            throw new ValidationDataException("could not read validation data", e);
        }
    }

    private @NotNull List<AmpelMessage> sortInfluxEventsByTime(List<AmpelMessage> unsorted) {
        Function<Timestamp, Instant> toInstant = (Timestamp time) -> Instant.ofEpochSecond(
                time.getSeconds(),
                time.getNanos());

        var workingSet = new ArrayList<>(unsorted);
        workingSet.sort(Comparator.comparing(msg -> toInstant.apply(msg.getTimestamp())));

        return workingSet;
    }

    private enum TransformerType {
        PATIENT,
        PROCEDURE,
        MEDICAL_CASE,
        LABORATORY_MEASUREMENT
    }

    private @NotNull Function<InputStreamReader, List<AmpelMessage>> createValidationDataEventTransformer(
            @NotNull TransformerType type) {
        return switch (type) {
            case PATIENT -> new PatientEventTransformer(csvToBeanFactory, ampelMessageSerde);
            case PROCEDURE -> new ProcedureEventTransformer(csvToBeanFactory, ampelMessageSerde);
            case MEDICAL_CASE -> new MedicalCaseEventTransformer(csvToBeanFactory, ampelMessageSerde);
            case LABORATORY_MEASUREMENT ->
                    new LaboratoryMeasurementEventTransformer(csvToBeanFactory, ampelMessageSerde);
        };
    }
}
