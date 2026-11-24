package eu.ampel_platform.db;

import eu.ampel_platform.db.types.Patient;

import java.util.Optional;

public interface PatientReader {

    Optional<Patient> findLatestPatientById(String patientId);

}
