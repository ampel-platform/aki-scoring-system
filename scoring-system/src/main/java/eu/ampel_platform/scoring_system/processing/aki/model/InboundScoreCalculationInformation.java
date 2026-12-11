package eu.ampel_platform.scoring_system.processing.aki.model;

import lombok.Builder;
import lombok.Getter;
import lombok.NonNull;

import java.util.List;

@Getter
@Builder
public final class InboundScoreCalculationInformation {

    @NonNull
    private final String medicalCaseId;
    @NonNull
    private final PatientInformation patientInformation;
    @NonNull
    private final CreatinineMeasurement scoreCalculationTrigger;
    @NonNull
    private final List<CreatinineMeasurement> creatinineMeasurements;
    @NonNull
    private final List<VancomycinMeasurement> vancomycinMeasurements;
    @NonNull
    private final List<DialysisProcedure> dialysisProcedures;
}
