package eu.ampel_platform.scoring_system_validation.util;

import eu.ampel_platform.scoring_system_validation.csv.model.lab.LaboratoryMeasurementData;
import eu.ampel_platform.scoring_system_validation.csv.model.output.OutputData;

import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public final class PreProcessingUtil {

    private PreProcessingUtil() {
    }

    public static List<LaboratoryMeasurementData> getLabEntriesWithNaNValues(List<LaboratoryMeasurementData> labData) {
        return labData.stream()
                .filter(ld -> ld.getAnalyteValue().isNaN())
                .toList();
    }

    public static List<OutputData> filterResultsForOrdersOfExistingLabEntries(List<OutputData> results,
                                                                              List<LaboratoryMeasurementData> labData) {
        var orderIdsOfExistingLabEntries = labData.stream()
                .map(LaboratoryMeasurementData::getOrderId)
                .toList();

        var orderIdResultMapping = results.stream()
                .collect(
                        Collectors.toMap(OutputData::getOrderId,
                                r -> r,
                                (prev, next) -> next,
                                HashMap::new));

        return orderIdsOfExistingLabEntries
                .stream()
                .map(orderIdResultMapping::get)
                .filter(Objects::nonNull)
                .toList();
    }
}
