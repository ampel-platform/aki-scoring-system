package eu.ampel_platform.scoring_system.db;

import eu.ampel_platform.scoring_system.db.types.Patient;

import java.util.Optional;

public interface PatientReader {

    Optional<Patient> findLatestPatientById(String patientId);

}
