package eu.ampel_platform.db;

import eu.ampel_platform.db.types.MedicalCase;

import java.util.Optional;

public interface MedicalCaseReader {
    Optional<MedicalCase> findLatestMedicalCaseById(String medicalCaseId);
}
