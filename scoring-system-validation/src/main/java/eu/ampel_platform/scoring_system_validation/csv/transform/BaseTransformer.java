package eu.ampel_platform.scoring_system_validation.csv.transform;

import eu.ampel_platform.messaging_sdk.AmpelMessageSerde;
import eu.ampel_platform.messaging_sdk.generated.AmpelMessage;
import eu.ampel_platform.scoring_system_validation.csv.model.ValidationInputData;
import org.jetbrains.annotations.NotNull;

import java.io.InputStreamReader;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;

import static java.util.Objects.requireNonNull;

public abstract class BaseTransformer<T extends ValidationInputData> implements Function<InputStreamReader, List<AmpelMessage>> {

    private final CsvToBeanFactory csvToBeanFactory;
    protected final AmpelMessageSerde ampelSerde;

    public BaseTransformer(@NotNull CsvToBeanFactory csvToBeanFactory,
                           @NotNull AmpelMessageSerde ampelSerde) {
        this.csvToBeanFactory = requireNonNull(csvToBeanFactory, "csv bean factory must not be null");
        this.ampelSerde = requireNonNull(ampelSerde, "ampel message serde must not be null");
    }

    public List<AmpelMessage> apply(InputStreamReader dataReader) {
        var rawValidationData = readRawValidationData(dataReader);
        return rawValidationData.stream()
                .map(this::transformRawValidationData)
                .toList();
    }

    private List<T> readRawValidationData(@NotNull InputStreamReader reader) {
        return csvToBeanFactory.getCsvToBeanTransformer(reader, getRawValidationDataTypeSupplier().get())
                .parse();
    }

    abstract Supplier<Class<T>> getRawValidationDataTypeSupplier();

    abstract @NotNull AmpelMessage transformRawValidationData(@NotNull T data);
}
