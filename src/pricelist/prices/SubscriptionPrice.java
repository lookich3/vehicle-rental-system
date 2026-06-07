package pricelist.prices;

import pricelist.PricePolicy;

public class SubscriptionPrice implements PricePolicy {

    private final int thresholdKm;
    private final double priceWithSubscription;
    private final double priceWithoutSubscription;
    private final double afterThresholdKm;

    public SubscriptionPrice(int thresholdKm, double priceWithSubscription, double priceWithoutSubscription, double afterThresholdKm) {
        this.thresholdKm = thresholdKm;
        this.priceWithSubscription = priceWithSubscription;
        this.priceWithoutSubscription = priceWithoutSubscription;
        this.afterThresholdKm = afterThresholdKm;
    }

    // Metoda do znalezenia ceny kiedy jest abonement lub nie
    @Override
    public double calculate(int km, boolean hasSubscription) {
        if (hasSubscription)
            return priceWithSubscription * km;
        if (km < thresholdKm)
            return priceWithoutSubscription * km;
        return priceWithoutSubscription * thresholdKm + afterThresholdKm * (km - thresholdKm);
    }

    @Override
    public String getPolicy(int km, boolean hasSubscription) {
        if (hasSubscription)
            return priceWithSubscription + " zł";
        else
            return priceWithoutSubscription + " (do " + thresholdKm + "), " + afterThresholdKm + " (od " + (thresholdKm + 1) + ")";
    }
}
