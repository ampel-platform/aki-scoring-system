package eu.ampel_platform.scoring_system_validation.csv.model.lab;

import com.opencsv.bean.AbstractBeanField;

public final class AnalyteValueConverter extends AbstractBeanField<Float, String> {
    @Override
    protected Object convert(String s) {
        try {
            return Float.parseFloat(s);
        } catch (NullPointerException | NumberFormatException e) {
            return Float.NaN;
        }
    }
}
