package eu.ampel_platform.db;

import eu.ampel_platform.db.types.Procedure;

import java.util.List;

public interface ProcedureReader {
    List<Procedure> findAllProceduresInMedicalCase(String medicalCaseId);
}
