package eu.ampel_platform.scoring_system_validation.csv.transform;

import com.google.protobuf.Timestamp;
import org.jetbrains.annotations.NotNull;

import java.time.Instant;

public final class TransformerUtil {

    private TransformerUtil() {
    }

    public static Timestamp toProtobufTimestamp(@NotNull Instant instant) {
        return Timestamp.newBuilder()
                .setSeconds(instant.getEpochSecond())
                .setNanos(instant.getNano())
                .build();
    }
}
