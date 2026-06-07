package vehicle;
import enums.VehicleType;
import pricelist.PricePolicy;
import pricelist.Pricelist;



public abstract class Vehicle {

    protected String model;
    protected int distance;
    protected VehicleType type;
    protected boolean hasSubscription;

    public Vehicle(String model, int distance, VehicleType type) {
        this.model = model;
        this.distance = distance;
        this.type = type;
    }

    public void setHasSubscription(boolean hasSubscription) {
        this.hasSubscription = hasSubscription;
    }

    public String getModel() {
        return model;
    }

    public int getDistance() {
        return distance;
    }

    public VehicleType getType() {
        return type;
    }

    public abstract Vehicle withDistance(int newDistance);


    // Metoda która wylicza cenę wynajmu konkretnego samochoda za jego distance z wliczaniem abonementu
    public double calculatePrice(boolean hasSubscription){
        return Pricelist.getPricelist().getPrice(type, model, distance, hasSubscription);
    }

    public double calculatePrice() {
        return calculatePrice(hasSubscription);
    }

        @Override
        public String toString() {
            PricePolicy p = Pricelist.getPricelist().getPolicy(type,model);

            String t;
            if(p == null){
                t = "brak ceny";
            }else
                t = p.getPolicy(distance, hasSubscription);
            return model + " typ: " + type + ", ile: " + distance + " km" + ", cena " + t;
    }
}
