package client.itemList;

import client.Client;
import pricelist.Pricelist;

public class Wishlist extends ItemList {

    public Wishlist(Client owner) {
        super(owner);
    }

    public void removeAvailableVehicles(boolean hasSubscription) {
        Pricelist pricelist = Pricelist.getPricelist();

        list.removeIf(v -> pricelist.getPrice(v.getType(), v.getModel(), v.getDistance(), hasSubscription) >= 0);
    }
}