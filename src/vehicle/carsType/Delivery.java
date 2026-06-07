package vehicle.carsType;

import enums.VehicleType;
import vehicle.Vehicle;

public class Delivery extends Vehicle {

    public Delivery(String model, int distance){
        super(model, distance, VehicleType.DELIVERY);
    }

    @Override
    public Vehicle withDistance(int newDistance) {
        return new Delivery(this.model, newDistance);
    }
}
