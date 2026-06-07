package pricelist.prices;

import pricelist.PricePolicy;

public class TwoPrice implements PricePolicy {

    private final int thresholdKm;
    private final double priceBeforeThreshold;
    private final double priceAfterThreshold;

    public TwoPrice(double priceBeforeThreshold, int thresholdKm, double priceAfterThreshold) {
        this.priceBeforeThreshold = priceBeforeThreshold;
        this.thresholdKm = thresholdKm;
        this.priceAfterThreshold = priceAfterThreshold;
    }

    // Metoda dla znalezenia ceny nie wliczając abonementa
    @Override
    public double calculate(int km, boolean hasSubscription){
        if(km < thresholdKm)
            return priceBeforeThreshold * km;
        return priceBeforeThreshold * thresholdKm + priceAfterThreshold *(km - thresholdKm);
    }

    @Override
    public String getPolicy(int km, boolean hasSubscription) {
        return priceBeforeThreshold + " (do " + thresholdKm + "), " + priceAfterThreshold + " (od " + (thresholdKm + 1) + ") ";
    }
}
