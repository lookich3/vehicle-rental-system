package vehicle.carsType;

import enums.VehicleType;
import vehicle.Vehicle;

public class Free extends Vehicle {

    public Free(String model, int distance){
        super(model,distance, VehicleType.FREE);
    }

    @Override
    public Vehicle withDistance(int newDistance) {
        return new Free(this.model, newDistance);
    }
}
