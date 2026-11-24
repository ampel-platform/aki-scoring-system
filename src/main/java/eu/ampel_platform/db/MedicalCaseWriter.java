package eu.ampel_platform.db;

import com.mongodb.client.model.bulk.ClientNamespacedInsertOneModel;
import eu.ampel_platform.db.types.MedicalCase;

public interface MedicalCaseWriter {

    ClientNamespacedInsertOneModel createInsertCommand(MedicalCase medicalCase);

}
