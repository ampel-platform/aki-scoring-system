package eu.ampel_platform.scoring_system_validation.csv.model.patient;

import com.opencsv.bean.CsvBindByName;
import com.opencsv.bean.CsvCustomBindByName;
import com.opencsv.bean.CsvDate;
import eu.ampel_platform.scoring_system_validation.csv.model.ValidationInputData;
import lombok.*;

import java.time.LocalDate;

@Getter
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Builder
public final class PatientData implements ValidationInputData {

    @CsvBindByName(column = "patientId")
    private String id;

    @CsvBindByName(column = "dateOfBirth")
    @CsvDate(value = "yyyy-MM-dd")
    private LocalDate dateOfBirth;

    @CsvCustomBindByName(column = "deceased", converter = PatientDeceasedConverter.class)
    private Boolean deceased;

    @CsvBindByName(column = "creationDate")
    @CsvDate(value = "yyyy-MM-dd")
    private LocalDate creationDate;
}
