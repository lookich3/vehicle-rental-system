package client.itemList;

import client.Client;
import vehicle.Vehicle;

import java.util.ArrayList;
import java.util.List;

public abstract class ItemList {

    protected final List<Vehicle> list = new ArrayList<>();
    private final Client owner;

    protected ItemList(Client owner) {
        this.owner = owner;
    }

    public void add(Vehicle vehicle) {
        list.add(vehicle);
    }

    public List<Vehicle> getAll() {
        return new ArrayList<>(list);
    }

    public void clear() {
        list.clear();
    }

    @Override
    public String toString() {
        if (list.isEmpty()) {
            return owner.getName() + ":\n -- pusto";
        }

        StringBuilder sb = new StringBuilder();
        sb.append(owner.getName()).append(":\n");

        for (Vehicle vehicle : list) {
            sb.append(vehicle).append("\n");
        }

        return sb.toString().trim();
    }
}