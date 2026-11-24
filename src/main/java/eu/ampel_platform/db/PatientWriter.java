package eu.ampel_platform.db;

import com.mongodb.client.model.bulk.ClientNamespacedInsertOneModel;
import eu.ampel_platform.db.types.Patient;

public interface PatientWriter {

    ClientNamespacedInsertOneModel createInsertCommand(Patient patient);

}
