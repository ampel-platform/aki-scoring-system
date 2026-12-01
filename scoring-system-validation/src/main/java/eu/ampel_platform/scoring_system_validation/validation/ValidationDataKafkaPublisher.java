package eu.ampel_platform.scoring_system_validation.validation;

import eu.ampel_platform.messaging_sdk.generated.AmpelMessage;
import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.common.serialization.ByteArraySerializer;
import org.apache.kafka.common.serialization.StringSerializer;
import org.jetbrains.annotations.NotNull;

import java.util.Properties;

import static java.util.Objects.requireNonNull;
import static org.apache.kafka.clients.CommonClientConfigs.BOOTSTRAP_SERVERS_CONFIG;
import static org.apache.kafka.clients.producer.ProducerConfig.*;

public final class ValidationDataKafkaPublisher {

    private final KafkaProducer<String, byte[]> producer;
    private final String topic;

    private ValidationDataKafkaPublisher(@NotNull KafkaProducer<String, byte[]> producer,
                                         @NotNull String topic) {
        this.producer = requireNonNull(producer, "kafka producer must not be null");
        requireNonNull(topic, "topic must not be null");
        if (topic.isBlank()) {
            throw new IllegalArgumentException("topic must not be blank");
        }
        this.topic = topic;
    }

    public static ValidationDataKafkaPublisher newInstance(
            @NotNull String bootstrapServers,
            @NotNull String topic) {
        var kafkaProducerProps = new Properties();
        kafkaProducerProps.put(BOOTSTRAP_SERVERS_CONFIG, bootstrapServers);
        kafkaProducerProps.put(KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class.getCanonicalName());
        kafkaProducerProps.put(VALUE_SERIALIZER_CLASS_CONFIG, ByteArraySerializer.class.getCanonicalName());
        kafkaProducerProps.put(ACKS_CONFIG, "all");

        var kafkaProducer = new KafkaProducer<String, byte[]>(kafkaProducerProps);
        return new ValidationDataKafkaPublisher(kafkaProducer, topic);
    }

    public void publishValidationData(@NotNull ValidationData data) {
        for (AmpelMessage influxEvent : data.influxEvents()) {
            producer.send(
                    new ProducerRecord<>(
                            topic,
                            influxEvent.getPartitioningKey(),
                            influxEvent.toByteArray()));
        }
        producer.flush();
    }
}
