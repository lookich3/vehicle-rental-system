package enums;

public enum VehicleType {
    CAR("osobowy"),
    DELIVERY("dostawczy"),
    VINTAGE("zabytkowy"),
    FREE("darmowy");

    private final String displayName;

    VehicleType(String displayName) {
        this.displayName = displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
