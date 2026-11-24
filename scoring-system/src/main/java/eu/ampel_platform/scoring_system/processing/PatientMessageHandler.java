package eu.ampel_platform.scoring_system.processing;

import de.uni_leipzig.ampel.sdk.io.message.Message;
import de.uni_leipzig.ampel.sdk.io.message.patient.PatientMessage;
import eu.ampel_platform.scoring_system.db.MessagePersistenceHandler;
import eu.ampel_platform.scoring_system.db.types.Patient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static java.util.Objects.requireNonNull;

// TODO: docs
public final class PatientMessageHandler implements MessageHandler<PatientMessage> {

    private static final Logger LOGGER = LoggerFactory.getLogger(PatientMessageHandler.class);

    private final MessagePersistenceHandler messagePersistenceHandler;

    public PatientMessageHandler(MessagePersistenceHandler messagePersistenceHandler) {
        this.messagePersistenceHandler = requireNonNull(messagePersistenceHandler, "message persistence handler must not be null");
    }

    @Override
    public void handleMessage(Message<String, PatientMessage> message) {
        LOGGER.debug("received patient message");
        var patientMessagePayload = message.body();

        LOGGER.debug("inserting patient with id `{}`", patientMessagePayload.patientId());
        messagePersistenceHandler.writePatient(
                new Patient(
                        patientMessagePayload.patientId(),
                        patientMessagePayload.firstname(),
                        patientMessagePayload.lastname(),
                        patientMessagePayload.dateOfBirth(),
                        patientMessagePayload.deceased(),
                        patientMessagePayload.dischargeTimestamp()));
    }
}
