package eu.ampel_platform.scoring_system.db;

import com.mongodb.client.model.bulk.ClientNamespacedInsertOneModel;
import eu.ampel_platform.scoring_system.db.types.MedicalCase;

public interface MedicalCaseWriter {

    ClientNamespacedInsertOneModel createInsertCommand(MedicalCase medicalCase);

}
