package eu.ampel_platform.scoring_system.db;

import eu.ampel_platform.scoring_system.db.types.LaboratoryEvaluation;

import java.util.List;

public interface LaboratoryEvaluationReader {

    List<LaboratoryEvaluation> findAllLaboratoryEntriesInMedicalCase(String medicalCaseId);

}
