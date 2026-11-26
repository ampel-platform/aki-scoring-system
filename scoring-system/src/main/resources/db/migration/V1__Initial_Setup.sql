------------------------------------------------------------------------------------------------------------------------
-- INBOX                                                                                                              --
------------------------------------------------------------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS inbox_records
(
    id               VARCHAR(255) NOT NULL,
    partition_key    VARCHAR(255) NOT NULL,
    payload          BYTEA        NOT NULL,
    payload_type     VARCHAR(255) NOT NULL,
    lifecycle_status VARCHAR(17)  NOT NULL,
    created_at       TIMESTAMP    NOT NULL,
    processed_at     TIMESTAMP,
    failure_count    INT          NOT NULL DEFAULT 0,
    next_retry_at    TIMESTAMP,
    updated_at       TIMESTAMP,
    PRIMARY KEY (id)
);

CREATE INDEX IF NOT EXISTS idx_inbox_records_lifecycle_status
    ON inbox_records (lifecycle_status);

CREATE INDEX IF NOT EXISTS idx_inbox_records_partition_key
    ON inbox_records (partition_key);

------------------------------------------------------------------------------------------------------------------------
-- APPLICATION TABLES                                                                                                 --
------------------------------------------------------------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS patients
(
    patient_id      VARCHAR NOT NULL PRIMARY KEY,
    medical_case_id VARCHAR,
    date_of_birth   DATE,
    deceased        BOOLEAN NOT NULL DEFAULT FALSE
);

CREATE INDEX IF NOT EXISTS idx_patients_medical_case
    ON patients (medical_case_id);

CREATE TABLE IF NOT EXISTS procedures
(
    procedure_id    VARCHAR   NOT NULL PRIMARY KEY,
    medical_case_id VARCHAR   NOT NULL,
    procedure_code  VARCHAR   NOT NULL,
    conduction_time TIMESTAMP NOT NULL
);

CREATE INDEX IF NOT EXISTS idx_procedures_medical_case
    ON procedures (medical_case_id);

CREATE TABLE IF NOT EXISTS laboratory_measurements
(
    measurement_id     VARCHAR   NOT NULL PRIMARY KEY,
    medical_case_id    VARCHAR   NOT NULL,
    order_id           VARCHAR   NOT NULL,
    analyte            VARCHAR   NOT NULL,
    analyte_value      REAL      NOT NULL,
    analyte_unit       VARCHAR   NOT NULL,
    originating_system VARCHAR   NOT NULL,
    measuring_time     TIMESTAMP NOT NULL
);

CREATE INDEX IF NOT EXISTS idx_laboratory_measurements_medical_case
    ON laboratory_measurements (medical_case_id);
