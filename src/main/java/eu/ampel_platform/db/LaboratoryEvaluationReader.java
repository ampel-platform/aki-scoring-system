package eu.ampel_platform.db;

import eu.ampel_platform.db.types.LaboratoryEvaluation;

import java.util.List;

public interface LaboratoryEvaluationReader {

    List<LaboratoryEvaluation> findAllLaboratoryEntriesInMedicalCase(String medicalCaseId);

}
