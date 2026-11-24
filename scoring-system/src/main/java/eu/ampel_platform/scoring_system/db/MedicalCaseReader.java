package eu.ampel_platform.scoring_system.db;

import eu.ampel_platform.scoring_system.db.types.MedicalCase;

import java.util.Optional;

public interface MedicalCaseReader {
    Optional<MedicalCase> findLatestMedicalCaseById(String medicalCaseId);
}
