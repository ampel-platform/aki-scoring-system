package eu.ampel_platform.scoring_system.ingestion.handler;

import eu.ampel_platform.messaging_sdk.generated.events.influx.AmpelProcedureCreatedEvent;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public final class ProcedureEventFilter {

    /**
     * Codes that denote a dialysis procedure.
     */
    private static final List<String> PROCEDURE_CODES_DIALYSIS = List.of("8-853", "8-854", "8-855", "8-857", "8-85A");

    public boolean isUsableProcedure(AmpelProcedureCreatedEvent event) {
        for (String usableProcedureCode : PROCEDURE_CODES_DIALYSIS) {
            if (event.getProcedureCode().toUpperCase().startsWith(usableProcedureCode)) {
                return true;
            }
        }
        return false;
    }
}
