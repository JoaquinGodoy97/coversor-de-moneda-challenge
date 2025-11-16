package modelos;

import java.util.ArrayList;
import java.util.List;

public class Coin {
    public String baseCoin;
    public String targetCoin;
    public double conversionRate;
    private List<ConversionRecord> conversions;

    public Coin (CoinAPI newCoinAPI) {
        this.baseCoin = newCoinAPI.base_code();
        this.targetCoin = newCoinAPI.target_code();
        this.conversionRate = Double.parseDouble(newCoinAPI.conversion_rate());
        this.conversions = new ArrayList<>();
    }

    public List<ConversionRecord> getConversions() {
        return conversions;
    }

    public String getBaseCoin() {
        return baseCoin;
    }

    public void setBaseCoin(String baseCoin) {
        this.baseCoin = baseCoin;
    }

    public String getTargetCoin() {
        return targetCoin;
    }

    public void setTargetCoin(String targetCoin) {
        this.targetCoin = targetCoin;
    }

    public double getConversionRate() {
        return conversionRate;
    }

    public void setConversionRate(double conversionRate) {
        this.conversionRate = conversionRate;
    }

    public void addToHistory(double originalValue, double conversion) {
        this.conversions.add(new ConversionRecord(originalValue ,conversion, targetCoin, baseCoin, conversionRate));
    }

    public double convertTo(double amountToConvert){
        double amountConverted = amountToConvert * this.conversionRate;
        amountConverted = Math.round(amountConverted * 100.0) / 100.0;
        this.addToHistory(amountToConvert, amountConverted);
        return amountConverted;
    }

    @Override
    public String toString() {
        return "(Base Coin: " + this.baseCoin +
                ", Target Coin: " + this.targetCoin+
                ", Conversion Rate: "+ this.conversionRate + ")";
    }
}