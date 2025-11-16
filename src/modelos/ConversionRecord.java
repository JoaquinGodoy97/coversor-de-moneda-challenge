package modelos;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class ConversionRecord {

    private final double value;
    private final String targetCurrency;
    private final String baseCurrency;
    private final String formattedTimestamp;
    public final double conversionRate;
    private final double originalValue;

    public ConversionRecord(double originalValue, double value, String targetCurrency, String baseCurrency, double conversionRate) {
        this.value = value;
        this.targetCurrency = targetCurrency;
        this.baseCurrency = baseCurrency;
        this.conversionRate = conversionRate;
        this.originalValue = originalValue;

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
                .withZone(ZoneId.systemDefault());
        this.formattedTimestamp = formatter.format(Instant.now());
    }

    public String getTargetCurrency() {
        return targetCurrency;
    }

    public double getValue() {
        return value;
    }

    public String getFormattedTimestamp() {
        return formattedTimestamp;
    }

    public String getBaseCurrency() {
        return baseCurrency;
    }

    @Override
    public String toString() {

        return "Convertiste " + originalValue + " " + baseCurrency + " a " +
                value + " " + targetCurrency + " ... " + formattedTimestamp + ".";
    }
}
