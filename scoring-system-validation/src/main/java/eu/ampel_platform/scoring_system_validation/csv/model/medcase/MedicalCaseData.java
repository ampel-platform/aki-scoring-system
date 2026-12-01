package eu.ampel_platform.scoring_system_validation.csv.model.medcase;

import com.opencsv.bean.CsvBindByName;
import com.opencsv.bean.CsvDate;
import eu.ampel_platform.scoring_system_validation.csv.model.ValidationInputData;
import lombok.*;

import java.time.LocalDate;

@Getter
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Builder
public final class MedicalCaseData implements ValidationInputData {

    @CsvBindByName(column = "caseId")
    private String id;

    @CsvBindByName(column = "patientId")
    private String patientId;

    @CsvBindByName(column = "creationDate")
    @CsvDate(value = "yyyy-MM-dd")
    private LocalDate creationDate;
}
