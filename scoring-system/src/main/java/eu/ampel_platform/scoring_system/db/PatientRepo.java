package eu.ampel_platform.scoring_system.db;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Sorts;
import com.mongodb.client.model.bulk.ClientNamespacedInsertOneModel;
import com.mongodb.client.model.bulk.ClientNamespacedWriteModel;
import eu.ampel_platform.scoring_system.db.types.Patient;

import java.util.Optional;

import static eu.ampel_platform.scoring_system.util.PreconditionChecks.neitherNullNorBlank;
import static java.util.Objects.requireNonNull;

public final class PatientRepo implements PatientReader, PatientWriter {

    private final MongoCollection<Patient> patientCollection;

    public PatientRepo(MongoCollection<Patient> patientCollection) {
        this.patientCollection = requireNonNull(patientCollection, "patient collection must not be null");
    }

    @Override
    public Optional<Patient> findLatestPatientById(String patientId) {
        neitherNullNorBlank(patientId, "patient ID must neither be null nor blank");

        return Optional.ofNullable(
                patientCollection.find(Filters.eq("patientId", patientId))
                        .sort(Sorts.descending("_ingestionTime"))
                        .first());
    }

    @Override
    public ClientNamespacedInsertOneModel createInsertCommand(Patient patient) {
        requireNonNull(patient, "patient must not be null");

        return ClientNamespacedWriteModel.insertOne(
                patientCollection.getNamespace(),
                patient
        );
    }
}
