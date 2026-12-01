package eu.ampel_platform.scoring_system_validation.csv.transform;

import com.opencsv.bean.CsvToBean;
import com.opencsv.bean.CsvToBeanBuilder;

import java.io.Reader;

public final class CsvToBeanFactory {

    private static final char COLUMN_SEPARATOR = ';';
    private static final char QUOTE_CHAR = '"';

    public CsvToBeanFactory() {
    }

    <T> CsvToBean<T> getCsvToBeanTransformer(Reader reader, Class<T> clazz) {
        return new CsvToBeanBuilder<T>(reader)
                .withType(clazz)
                .withSeparator(COLUMN_SEPARATOR)
                .withQuoteChar(QUOTE_CHAR)
                .withStrictQuotes(true)
                .withIgnoreEmptyLine(true)
                .build();
    }
}
