package eu.ampel_platform.scoring_system_validation.validation;

import eu.ampel_platform.messaging_sdk.generated.AmpelMessage;

import java.util.List;

public record ValidationData(
        List<AmpelMessage> influxEvents
) {
}
