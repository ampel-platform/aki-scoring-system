package eu.ampel_platform.scoring_system.ingestion.handler;

import eu.ampel_platform.messaging_sdk.generated.events.influx.AmpelLabMeasurementCreatedEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;

@Slf4j
@Component
public final class LaboratoryMeasurementEventFilter {

    /**
     * Codes that denote a creatinine value.
     */
    static final List<String> LAB_CODES_CREATININE = List.of("LCRE_S");

    /**
     * Codes that denote a vancomycin value.
     */
    static final List<String> LAB_CODES_VANCOMYCIN = List.of("VANC-K_S", "VANC-S_S", "VANC-T_S", "VANC-U_S");

    public boolean isUsableLaboratoryMeasurement(AmpelLabMeasurementCreatedEvent event) {
        return LAB_CODES_CREATININE.contains(event.getLabMeasuringCode())
                || LAB_CODES_VANCOMYCIN.contains(event.getLabMeasuringCode());
    }

    public boolean containsWorkflowTriggeringLabCode(AmpelLabMeasurementCreatedEvent event) {
        return LAB_CODES_CREATININE.contains(event.getLabMeasuringCode());
    }
}
