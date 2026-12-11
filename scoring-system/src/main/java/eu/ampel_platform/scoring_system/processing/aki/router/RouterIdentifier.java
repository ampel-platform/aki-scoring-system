package eu.ampel_platform.scoring_system.processing.aki.router;

import lombok.Getter;

public enum RouterIdentifier {
    DECISION__PATIENT_IS_OF_FULL_AGE("decision--patient-is-of-full-age"),
    DECISION__PREVIOUS_CREATININE_VALUE_EXISTS_IN_LAST_7_DAYS("decision--previous-creatinine-value-exists-in-last-7-days"),
    PROCESS__CALCULATE_MINIMUM_CREATININE_VALUES("process--calculate-minimum-creatinine-values");

    @Getter
    private final String value;

    RouterIdentifier(String value) {
        this.value = value;
    }
}
