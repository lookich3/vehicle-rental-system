package pricelist;

import enums.VehicleType;
import pricelist.prices.FreePrice;
import pricelist.prices.SubscriptionPrice;
import pricelist.prices.OnePrice;
import pricelist.prices.TwoPrice;

import java.util.HashMap;
import java.util.Map;

public class Pricelist {

    private static Pricelist instance = null;
    private final Map<VehicleKey, PricePolicy> map = new HashMap<>();

    private Pricelist() {}

    // Metoda zwraca tylko jeden obiekt Pricelist, jeśli go niema to utworzy(singleton)
    public static Pricelist getPricelist() {
        if (instance == null)
            instance = new Pricelist();
        return instance;
    }

    // Metoda która dodaje cenę do cennika(6 parametrów)
    public void add(VehicleType type,String model,double priceWithSubscription, double priceWithoutSubscription, int prog, double afterThresholdKm) {
        map.put(new VehicleKey(type,model),new SubscriptionPrice(prog, priceWithSubscription, priceWithoutSubscription, afterThresholdKm));
    }

    // Metoda która dodaje cenę do cennika(5 parametrów)
    public void add(VehicleType type, String model, double priceBeforeThreshold, int thresholdKm, double priceAfterThreshold){
        map.put(new VehicleKey(type,model), new TwoPrice(priceBeforeThreshold,thresholdKm, priceAfterThreshold));
    }

    // Metoda która dodaje cenę do cennika(3 parametra)
    public void add(VehicleType type, String model, double price){
        map.put(new VehicleKey(type, model), new OnePrice(price));
    }

    // Metoda która dodaje cenę do cennika(3 parametra)
    public void add(VehicleType type, int freeKm, String model){
        map.put(new VehicleKey(type, model), new FreePrice(freeKm));
    }

    // Metoda do usunięcia ceny konkretnego pojazdu przyjmująca 2 parametry
    public void remove(VehicleType type, String model){
        map.remove(new VehicleKey(type, model));
    }

    // Metoda która szuka w PricePolicy obiekt dla konkretnego samohodu
    public PricePolicy getPolicy(VehicleType type, String model){
        return map.get(new VehicleKey(type, model));
    }

    // Metoda która sprawdza czy w PriceList czy dany typ samochodu ma cenę
    public boolean contains(VehicleType type, String model){
        return map.containsKey(new VehicleKey(type, model));
    }

    // Metoda szuka kontkretnej PricePolicy dla samochoda
    public double getPrice(VehicleType type, String model, int km, boolean hasSubscription){
        PricePolicy p = map.get(new VehicleKey(type, model));
        if(p == null)
            return -1;
        return p.calculate(km, hasSubscription);
    }
}
