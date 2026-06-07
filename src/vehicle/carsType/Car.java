package vehicle.carsType;

import enums.VehicleType;
import vehicle.Vehicle;

public class Car extends Vehicle {

    public Car(String model,int distance) {
        super(model,distance,VehicleType.CAR);
    }

    @Override
    public Vehicle withDistance(int newDistance) {
        return new Car(this.model, newDistance);
    }
}
