package eu.ampel_platform.scoring_system_validation.csv.model.procedure;

import com.opencsv.bean.CsvBindByName;
import com.opencsv.bean.CsvDate;
import eu.ampel_platform.scoring_system_validation.csv.model.ValidationInputData;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Builder
public final class ProcedureData implements ValidationInputData {

    @CsvBindByName(column = "procedureId")
    private String id;

    @CsvBindByName(column = "caseId")
    private String medicalCaseId;

    @CsvBindByName(column = "procedureCode")
    private String code;

    @CsvBindByName(column = "performedOnTimestamp")
    @CsvDate(value = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime performedOn;
}
