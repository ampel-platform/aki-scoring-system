package eu.ampel_platform.scoring_system.ingestion.handler;

import com.google.protobuf.Message;
import lombok.extern.slf4j.Slf4j;

import java.util.function.Consumer;

/**
 * A {@link Consumer} that is used whenever an event couldn't get handled due to a missing handler.
 *
 * @since 1.0.0
 */
@Slf4j
public final class FallbackEventHandler implements Consumer<Message> {

    @Override
    public void accept(Message message) {
        // TODO: this needs to send the event to a DLQ
        log.warn("couldn't find a handler for message of type {}", message.getClass().getName());
    }
}
