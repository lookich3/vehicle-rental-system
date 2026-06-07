package pricelist;

public interface PricePolicy {

    double calculate(int km, boolean hasSubscription);

    String getPolicy(int km, boolean hasSubscription);
}
