package eu.ampel_platform.scoring_system_validation;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NonNull;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.InputStreamReader;
import java.util.Optional;
import java.util.function.Supplier;

import static java.lang.System.getenv;

@Slf4j
@Builder(access = AccessLevel.PRIVATE)
public final class Config {

    private static final String KAFKA_BOOTSTRAP_SERVERS_ENV_VAR = "KAFKA_BOOTSTRAP_SERVERS";
    private static final String PATIENT_VALIDATION_DATA_ENV_VAR = "PATIENT_DATA_SOURCE";
    private static final String PROCEDURE_VALIDATION_DATA_ENV_VAR = "PROCEDURE_DATA_SOURCE";
    private static final String MEDICAL_CASE_VALIDATION_DATA_ENV_VAR = "MED_CASE_DATA_SOURCE";
    private static final String LABORATORY_MEASUREMENT_VALIDATION_DATA_ENV_VAR = "LABORATORY_DATA_SOURCE";

    private static final String FALLBACK_PATIENT_VALIDATION_DATA_PATH = "testdata/patients.csv";
    private static final String FALLBACK_PROCEDURE_VALIDATION_DATA_PATH = "testdata/procedures.csv";
    private static final String FALLBACK_MEDICAL_CASE_VALIDATION_DATA_PATH = "testdata/medical-cases.csv";
    private static final String FALLBACK_LABORATORY_MEASUREMENT_VALIDATION_DATA_PATH = "testdata/laboratory-evaluations.csv";

    @Getter
    @NonNull
    private final String kafkaBootstrapServers;

    @Getter(AccessLevel.PRIVATE)
    @NonNull
    private final String patientValidationDataPath;

    @Getter(AccessLevel.PRIVATE)
    @NonNull
    private final String procedureValidationDataPath;

    @Getter(AccessLevel.PRIVATE)
    @NonNull
    private final String medicalCaseValidationDataPath;

    @Getter(AccessLevel.PRIVATE)
    @NonNull
    private final String laboratoryMeasurementValidationDataPath;

    public static Config fromEnv() throws ConfigurationException {
        return Config.builder()
                .kafkaBootstrapServers(
                        mustGetRequiredEnvVarValue(KAFKA_BOOTSTRAP_SERVERS_ENV_VAR,
                                () -> new ConfigurationException("kafka bootstrap servers have to be configured")))
                .patientValidationDataPath(
                        getRequiredEnvVarValue(PATIENT_VALIDATION_DATA_ENV_VAR, FALLBACK_PATIENT_VALIDATION_DATA_PATH))
                .procedureValidationDataPath(
                        getRequiredEnvVarValue(PROCEDURE_VALIDATION_DATA_ENV_VAR, FALLBACK_PROCEDURE_VALIDATION_DATA_PATH))
                .medicalCaseValidationDataPath(
                        getRequiredEnvVarValue(MEDICAL_CASE_VALIDATION_DATA_ENV_VAR, FALLBACK_MEDICAL_CASE_VALIDATION_DATA_PATH))
                .laboratoryMeasurementValidationDataPath(
                        getRequiredEnvVarValue(LABORATORY_MEASUREMENT_VALIDATION_DATA_ENV_VAR, FALLBACK_LABORATORY_MEASUREMENT_VALIDATION_DATA_PATH))
                .build();
    }

    private static String mustGetRequiredEnvVarValue(
            @NotNull String envVarName,
            @NotNull Supplier<ConfigurationException> throwable) throws ConfigurationException {
        return Optional.ofNullable(
                        getenv(envVarName))
                .orElseThrow(throwable);
    }

    private static String getRequiredEnvVarValue(@NotNull String envVarName, @NotNull String fallback) {
        return Optional.ofNullable(
                        getenv(envVarName))
                .orElseGet(() -> Config.class.getClassLoader().getResource(fallback).getPath());
    }

    public @NotNull InputStreamReader getPatientValidationDataStreamReader() throws FileNotFoundException {
        return new FileReader(getPatientValidationDataPath());
    }

    public @NotNull InputStreamReader getProcedureValidationDataStreamReader() throws FileNotFoundException {
        return new FileReader(getProcedureValidationDataPath());
    }

    public @NotNull InputStreamReader getMedicalCaseValidationDataStreamReader() throws FileNotFoundException {
        return new FileReader(getMedicalCaseValidationDataPath());
    }

    public @NotNull InputStreamReader getLaboratoryMeasurementValidationDataStreamReader() throws FileNotFoundException {
        return new FileReader(getLaboratoryMeasurementValidationDataPath());
    }

    public void logConfig() {
        log.info("kafka bootstrap servers are set to '{}'",
                getKafkaBootstrapServers());
        log.info("patient validation data path set to '{}'",
                getPatientValidationDataPath());
        log.info("procedure validation data path set to '{}'",
                getProcedureValidationDataPath());
        log.info("medical case validation data path set to '{}'",
                getMedicalCaseValidationDataPath());
        log.info("laboratory measurement validation data path set to '{}'",
                getLaboratoryMeasurementValidationDataPath());
    }
}
