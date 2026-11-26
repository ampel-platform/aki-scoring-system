package eu.ampel_platform.scoring_system.persistence;

import com.google.protobuf.Timestamp;
import org.jetbrains.annotations.NotNull;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;

// TODO: docs
public final class MapperUtil {

    private MapperUtil() {
    }

    public static Instant toInstant(@NotNull Timestamp eventTimestamp) {
        return Instant.ofEpochSecond(eventTimestamp.getSeconds(), eventTimestamp.getNanos());
    }

    public static LocalDate toLocalDate(@NotNull Instant timestamp) {
        return LocalDate.ofInstant(timestamp, ZoneOffset.UTC);
    }
}
