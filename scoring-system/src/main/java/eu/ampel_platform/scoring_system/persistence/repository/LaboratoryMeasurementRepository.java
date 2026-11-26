package eu.ampel_platform.scoring_system.persistence.repository;

import eu.ampel_platform.scoring_system.persistence.dto.LaboratoryMeasurementDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LaboratoryMeasurementRepository extends JpaRepository<LaboratoryMeasurementDTO, String> {
}
