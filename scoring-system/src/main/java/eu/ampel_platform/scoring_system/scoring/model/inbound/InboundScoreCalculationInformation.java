package eu.ampel_platform.scoring_system.scoring.model.inbound;

import lombok.Builder;
import lombok.Getter;
import lombok.NonNull;

import java.util.List;

@Getter
@Builder
public final class InboundScoreCalculationInformation {

    // TODO: add the checks back in (just removed for testing quickly)
//    @NonNull
    private final String medicalCaseId;
    @NonNull
    private final PatientInformation patientInformation;
    @NonNull
    private final CreatinineMeasurement scoreCalculationTrigger;
//    @NonNull
    private final List<CreatinineMeasurement> creatinineMeasurements;
//    @NonNull
    private final List<VancomycinMeasurement> vancomycinMeasurements;
//    @NonNull
    private final List<DialysisProcedure> dialysisProcedures;

    public List<CreatinineMeasurement> getCreatinineMeasurementsWithoutTriggerMeasurement() {
        return creatinineMeasurements.stream()
                .filter(cm -> !cm.equals(scoreCalculationTrigger))
                .toList();
    }
}
