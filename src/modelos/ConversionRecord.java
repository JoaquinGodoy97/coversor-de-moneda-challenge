package modelos;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class ConversionRecord {

    private final double value;
    private final String targetCurrency;
    private final String baseCurrency;
    private final String formattedTimestamp;

    public ConversionRecord(double value, String targetCurrency, String baseCurrency) {
        this.value = value;
        this.targetCurrency = targetCurrency;
        this.baseCurrency = baseCurrency;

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
        return value + " ... " + formattedTimestamp + " " + targetCurrency;
    }
}
