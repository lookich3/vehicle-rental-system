package vehicle.carsType;

import enums.VehicleType;
import vehicle.Vehicle;

public class Vintage extends Vehicle {

    public Vintage(String model, int distance) {
        super(model, distance, VehicleType.VINTAGE);
    }

    @Override
    public Vehicle withDistance(int newDistance) {
        return new Vintage(this.model, newDistance);
    }
}
