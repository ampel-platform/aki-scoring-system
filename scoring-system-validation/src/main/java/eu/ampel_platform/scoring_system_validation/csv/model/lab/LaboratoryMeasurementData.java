package eu.ampel_platform.scoring_system_validation.csv.model.lab;

import com.opencsv.bean.CsvBindByName;
import com.opencsv.bean.CsvCustomBindByName;
import com.opencsv.bean.CsvDate;
import eu.ampel_platform.scoring_system_validation.csv.model.ValidationInputData;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Builder
public final class LaboratoryMeasurementData implements ValidationInputData {

    @CsvBindByName(column = "caseId")
    private String medicalCaseId;

    @CsvBindByName(column = "patientId")
    private String patientId;

    @CsvBindByName(column = "orderId")
    private String orderId;

    @CsvBindByName(column = "documentCreationTimestamp")
    @CsvDate(value = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;

    @CsvBindByName(column = "originatingSystem")
    private String originatingSystem;

    @CsvBindByName(column = "analyte")
    private String analyte;

    @CsvBindByName(column = "analyteText")
    private String analyteText;

    @CsvCustomBindByName(column = "analyteValue", converter = AnalyteValueConverter.class)
    private Float analyteValue;

    @CsvBindByName(column = "analyteUnit")
    private String analyteUnit;

    @CsvBindByName(column = "analyteMeasuringTimestamp")
    @CsvDate(value = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime measuredAt;
}
