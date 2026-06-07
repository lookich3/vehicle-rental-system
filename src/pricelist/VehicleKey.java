package pricelist;

import enums.*;

// Klasa dla połączenia VehiclType i Model
public class VehicleKey {

    private final VehicleType type;
    private final String model;

    VehicleKey(VehicleType type, String model) {
        this.type = type;
        this.model = model;
    }

    // Porównanie dwóch obiektów VehicleKey czy one są takie same
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        VehicleKey vehicleKey = (VehicleKey) o;
        return type == vehicleKey.type && model.equals(vehicleKey.model);
    }

    @Override
    public int hashCode() {
        return model.hashCode() * 31 + type.hashCode();
    }
}
