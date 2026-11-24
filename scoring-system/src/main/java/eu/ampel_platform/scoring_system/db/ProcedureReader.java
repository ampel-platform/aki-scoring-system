package eu.ampel_platform.scoring_system.db;

import eu.ampel_platform.scoring_system.db.types.Procedure;

import java.util.List;

public interface ProcedureReader {
    List<Procedure> findAllProceduresInMedicalCase(String medicalCaseId);
}
