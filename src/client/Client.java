package client;

import client.itemList.*;
import enums.PaymentMethod;
import enums.VehicleType;
import pricelist.Pricelist;
import service.PaymentService;
import vehicle.Vehicle;

import java.util.*;


public class Client {

    private final String name;
    private double wallet;
    private final boolean hasSubscription;
    private final Wishlist wishlist;
    private final Basket basket;
    private List<Vehicle> lastPaid = new ArrayList<>();

    public Client(String name, double wallet, boolean hasSubscription) {
        this.name = name;
        this.wallet = wallet;
        this.hasSubscription = hasSubscription;
        this.wishlist = new Wishlist(this);
        this.basket = new Basket(this);
    }

    // Metoda dodaje transport w wishlist i odrazu ustala czy jest abonement
    public void add(Vehicle v) {
        v.setHasSubscription(this.hasSubscription);
        wishlist.add(v);
    }

    public Wishlist getWishlist() {
        return wishlist;
    }

    public Basket getBasket() {
        return basket;
    }

    public double getWallet() {
        return Math.round(wallet * 100.0) / 100.0;
    }

    public String getName() {
        return name;
    }


    // Metoda która pakuje pojazdy z wishlist w koszyk, jeśli niema ceny to nie popada w koszyk
    public void pack() {
        basket.clear();

        for (Vehicle v : wishlist.getAll()) {
            double price = Pricelist.getPricelist().getPrice(v.getType(), v.getModel(), v.getDistance(), hasSubscription);

            if (price >= 0) {
                basket.add(v);
            }

        }
        wishlist.removeAvailableVehicles(hasSubscription);
    }

    // Realizuje płatność za pojazdy znajdujące się w koszyku
    public void pay(PaymentMethod pm, boolean allowPart) {
        PaymentService paymentService = new PaymentService();

        PaymentService.PaymentResult result = paymentService.pay(basket.getAll(), wallet, hasSubscription, pm, allowPart);

        wallet = result.getWalletAfterPayment();
        lastPaid = result.getPaidVehicles();

        basket.clear();
        for (Vehicle v : result.getRemainingBasket()) {
            basket.add(v);
        }

        if (result.shouldClearWishlist()) {
            wishlist.clear();
        }
    }

    private Vehicle copyWithDistance(Vehicle v, int km) {
        Vehicle copy = v.withDistance(km);
        copy.setHasSubscription(hasSubscription);
        return copy;
    }

    public void returnVehicle(VehicleType type, String model, int km) {
        if (km <= 0) {
            return;
        }

        for (int i = 0; i < lastPaid.size(); i++) {
            Vehicle v = lastPaid.get(i);

            if (v.getModel().equals(model) && v.getType() == type && v.getDistance() >= km) {
                Vehicle returned = copyWithDistance(v, km);
                double returnPrice = returned.calculatePrice(hasSubscription);

                if (returnPrice < 0) {
                    return;
                }

                wallet += returnPrice;

                int remainingKm = v.getDistance() - km;
                lastPaid.remove(i);

                if (remainingKm > 0) {
                    lastPaid.add(copyWithDistance(v, remainingKm));
                }

                List<Vehicle> vehiclesInBasket = basket.getAll();
                boolean merged = false;

                for (int j = 0; j < vehiclesInBasket.size(); j++) {
                    Vehicle basketVehicle = vehiclesInBasket.get(j);

                    if (basketVehicle.getModel().equals(model) && basketVehicle.getType() == type) {
                        Vehicle mergedVehicle = copyWithDistance(basketVehicle, basketVehicle.getDistance() + km);

                        vehiclesInBasket.set(j, mergedVehicle);
                        merged = true;
                        break;
                    }
                }

                if (!merged) {
                    vehiclesInBasket.add(returned);
                }

                basket.clear();
                for (Vehicle basketVehicle : vehiclesInBasket) {
                    basket.add(basketVehicle);
                }
                return;
            }
        }
    }
}