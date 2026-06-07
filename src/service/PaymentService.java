package service;

import enums.PaymentMethod;
import pricelist.Pricelist;
import vehicle.Vehicle;

import java.util.*;

public class PaymentService {

    public PaymentResult pay(List<Vehicle> basketVehicles, double wallet, boolean hasSubscription, PaymentMethod paymentMethod, boolean allowPart) {

        double commission = (paymentMethod == PaymentMethod.CARD) ? 1.01 : 1.0;

        List<Vehicle> originalBasket = new ArrayList<>(basketVehicles);
        List<Vehicle> paidVehicles = new ArrayList<>();

        if (!allowPart) {
            double total = 0.0;

            for (Vehicle v : originalBasket) {
                double price = priceOf(v, v.getDistance(), hasSubscription);

                if (price < 0 || v.getDistance() <= 0) {
                    continue;
                }

                total += price * commission;
            }

            if (wallet >= total) {
                paidVehicles.addAll(originalBasket);

                return new PaymentResult(wallet - total, paidVehicles, new ArrayList<>(), false);
            }

            return new PaymentResult(wallet, new ArrayList<>(), new ArrayList<>(), true);
        }

        List<Vehicle> sortedBasket = new ArrayList<>(originalBasket);

        sortedBasket.sort(Comparator.comparingDouble(v -> {
            double price = priceOf(v, v.getDistance(), hasSubscription);

            if (price < 0 || v.getDistance() <= 0) {
                return Double.POSITIVE_INFINITY;
            }

            return price / v.getDistance();
        }));

        Set<Vehicle> fullyPaid = new HashSet<>();
        Map<Vehicle, Integer> partPaidKm = new HashMap<>();

        double spent = 0.0;

        for (Vehicle v : sortedBasket) {
            double price = priceOf(v, v.getDistance(), hasSubscription);

            if (price < 0 || v.getDistance() <= 0) {
                continue;
            }

            double fullPrice = price * commission;

            if (wallet >= spent + fullPrice) {
                spent += fullPrice;
                paidVehicles.add(v);
                fullyPaid.add(v);
            } else {
                double remainMoney = wallet - spent;
                int kmPayable = maxKmCanPay(v, remainMoney, commission, hasSubscription);

                if (kmPayable > 0) {
                    double partPrice = priceOf(v, kmPayable, hasSubscription) * commission;

                    spent += partPrice;

                    Vehicle paidPart = copyWithDistance(v, kmPayable, hasSubscription);
                    paidVehicles.add(paidPart);

                    partPaidKm.put(v, kmPayable);
                }
            }
        }

        List<Vehicle> remainingBasket = new ArrayList<>();

        for (Vehicle v : originalBasket) {
            if (fullyPaid.contains(v)) {
                continue;
            }

            Integer paidKm = partPaidKm.get(v);

            if (paidKm != null) {
                int remainingKm = v.getDistance() - paidKm;

                if (remainingKm > 0) {
                    remainingBasket.add(copyWithDistance(v, remainingKm, hasSubscription));
                }
            } else {
                remainingBasket.add(v);
            }
        }

        return new PaymentResult(wallet - spent, paidVehicles, remainingBasket, false);
    }

    private double priceOf(Vehicle v, int km, boolean hasSubscription) {
        return Pricelist.getPricelist().getPrice(v.getType(), v.getModel(), km, hasSubscription);
    }

    private int maxKmCanPay(Vehicle v, double money, double commission, boolean hasSubscription) {
        int result = 0;

        for (int km = 1; km <= v.getDistance(); km++) {
            double price = priceOf(v, km, hasSubscription);

            if (price < 0) {
                break;
            }

            if (price * commission <= money) {
                result = km;
            } else {
                break;
            }
        }

        return result;
    }

    private Vehicle copyWithDistance(Vehicle v, int km, boolean hasSubscription) {
        Vehicle copy = v.withDistance(km);
        copy.setHasSubscription(hasSubscription);
        return copy;
    }

    public static class PaymentResult {
        private final double walletAfterPayment;
        private final List<Vehicle> paidVehicles;
        private final List<Vehicle> remainingBasket;
        private final boolean clearWishlist;

        public PaymentResult(double walletAfterPayment, List<Vehicle> paidVehicles, List<Vehicle> remainingBasket, boolean clearWishlist) {
            this.walletAfterPayment = walletAfterPayment;
            this.paidVehicles = paidVehicles;
            this.remainingBasket = remainingBasket;
            this.clearWishlist = clearWishlist;
        }

        public double getWalletAfterPayment() {
            return walletAfterPayment;
        }

        public List<Vehicle> getPaidVehicles() {
            return paidVehicles;
        }

        public List<Vehicle> getRemainingBasket() {
            return remainingBasket;
        }

        public boolean shouldClearWishlist() {
            return clearWishlist;
        }
    }
}