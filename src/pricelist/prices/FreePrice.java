package pricelist.prices;

import pricelist.PricePolicy;

public class FreePrice implements PricePolicy {

    private final int freeKmLimit;

    public FreePrice(int freeKmLimit) {
        this.freeKmLimit = freeKmLimit;
    }

    // Metoda dla darmowej ceny z abonementem
    @Override
    public double calculate(int km, boolean hasSubscription) {
        if(hasSubscription && km <= freeKmLimit)
            return 0.0;
        return -1;
    }

    @Override
    public String getPolicy(int km, boolean hasSubscription) {
        if(hasSubscription && km <= freeKmLimit)
            return "0.00";
        else
            return "brak ceny";
    }
}
