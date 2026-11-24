package eu.ampel_platform.scoring_system.processing;


import de.uni_leipzig.ampel.sdk.io.message.Message;

public interface MessageHandler<T> {
    void handleMessage(Message<String, T> message);
}
