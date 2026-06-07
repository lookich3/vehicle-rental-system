package pricelist.prices;

import pricelist.PricePolicy;

public class OnePrice implements PricePolicy {

    private final double price;

    public OnePrice(double price) {
        this.price = price;
    }

    // Metoda do znalezenia ceny
    @Override
    public double calculate(int km, boolean hasSubscription) {
        return price * km;
    }

    @Override
    public String getPolicy(int km, boolean hasSubscription) {
        return price + " zł";
    }
}
