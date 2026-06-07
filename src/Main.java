import client.itemList.Basket;
import client.itemList.Wishlist;
import pricelist.*;
import enums.*;
import vehicle.Vehicle;
import vehicle.carsType.Car;
import vehicle.carsType.Delivery;
import vehicle.carsType.Free;
import vehicle.carsType.Vintage;
import client.*;

import static enums.PaymentMethod.CARD;
import static enums.PaymentMethod.TRANSFER;
import static enums.VehicleType.DELIVERY;

public class Main {

    //cena pojazdów danej marki z koszyka
    static double price(Basket b, String vehicleName) {
        double sum = 0;

        for (Vehicle v : b.getAll()) {
            if (v.getModel().equals(vehicleName)) {
                double price = v.calculatePrice();

                if (price >= 0) {
                    sum += price;
                }
            }
        }

        return Math.round(sum * 100.0) / 100.0;
    }

    public static void main(String[] args) {

        // cennik
        Pricelist cennik = Pricelist.getPricelist();

        // dodawanie nowych cen do cennika
        cennik.add(VehicleType.CAR, "Syrena", 1.5, 2.5, 100, 1.85);  	// metoda przyjmująca 6 parametrów
        // (kolejność, typy i oznaczenie parametrów są obowiązkowe, podane argumenty wywołania są przykładowe):
        // "próg" odległości (km): 100
        // 1.5 zł za 1 km jeśli klient posiada abonament
        // w przeciwnym przypadku: 2.5 zł za 1 km (do 100 km), 1.85 zł za 1 km (od 101-ego kilometra)

        cennik.add(DELIVERY, "Żuk", 4, 150, 3);			// metoda przyjmująca 5 parametrów
        // (kolejność, typy i oznaczenie parametrów są obowiązkowe, podane argumenty wywołania są przykładowe):
        // "próg" odległości (km): 150
        // 4 zł za 1 km (do 150 km)
        // 3 zł za 1 km (od 151-tego kilometra)

        cennik.add(VehicleType.VINTAGE, "Ford T", 10);			// metoda przyjmująca 3 parametry (z których drugi jest typu String)
        // (kolejność, typy i oznaczenie parametrów są obowiązkowe, podane argumenty wywołania są przykładowe):
        // 10 zł za 1 km

        cennik.add(VehicleType.VINTAGE, "Ikarus", 20);


        cennik.add(VehicleType.FREE, 50, "Tuk-Tuk");			// metoda przyjmująca 3 parametry (z których trzeci jest typu String)
        // (metoda ma zastosowanie tylko dla damowego pojazdu):
        // darmowy przejazd tylko dla abonentów (do 50 km)

        cennik.remove(VehicleType.VINTAGE, "Ikarus");			// metoda remove (do usunięcia ceny konkretnego pojazdu) przyjmująca 2 parametry


        // Klient f1 deklaruje kwotę 900 zł na zamównienia; true oznacza, że klient posiada abonament
        Client f1 = new Client("f1", 900, true);

        // Klient f1 dodaje do listy życzeń różne pojazdy:
        // "Syrena" typu osobowego na maks. 80 km
        // "Żuk" typu dostawczego na maks. 200 km,
        // "Lublin" typu zabytkowego na maks. 30 km,
        // "Tuk-Tuk" typu darmowego na maks. 60 km (ale może tylko do 50 km).
        f1.add(new Car("Syrena", 80));
        f1.add(new Delivery("Żuk", 200));
        f1.add(new Vintage("Lublin", 30));
        f1.add(new Free("Tuk-Tuk", 60));

        // Lista życzeń klienta f1
        Wishlist listaF1 = f1.getWishlist();

        System.out.println("Lista życzeń klienta " + listaF1);

        System.out.println();

        // Przed płaceniem, klient przepakuje pojazdy z listy życzeń do koszyka (po uprzednim wyczyszczeniu).
        // Możliwe, że na liście życzeń są pojazdy niemające ceny w cenniku,
        // w takim przypadku nie trafiłyby do koszyka
        Basket koszykF1 = f1.getBasket();
        f1.pack();

        // Co jest na liście życzeń klienta f1
        System.out.println("Po przepakowaniu, lista życzeń klienta " + f1.getWishlist());

        System.out.println();

        // Co jest w koszyku klienta f1
        System.out.println("Po przepakowaniu, koszyk klienta " + koszykF1);

        System.out.println();

        // Ile wynosi cena wszystkich pojazdów "Syrena" w koszyku klienta f1
        System.out.println("Pojazdy Syrena w koszyku klienta f1 kosztowały:  " + price(koszykF1, "Syrena"));

        // Klient zapłaci...
        f1.pay(CARD, false);		// płaci kartą płatniczą, prowizja 1%
        // true oznacza, że w przypadku braku środków aplikacja sam odłoży nadmiarowe kilometry/pojazdy,
        // false oznacza rezygnację z płacenia razem z wyczyszczeniem koszyka i listy życzeń

        // Ile klientowi f1 zostało pieniędzy?
        System.out.println("Po zapłaceniu, klientowi f1 zostało: " + f1.getWallet() + " zł");

        System.out.println();

        // Mogło klientowi zabraknąć srodków, wtedy, opcjonalnie, pojazdy/kilometry mogą być odkładane,
        // w przeciwnym przypadku, koszyk jest pusty po zapłaceniu
        System.out.println("Po zapłaceniu, koszyk klienta " + f1.getBasket());
        System.out.println("Po zapłaceniu, koszyk klienta " + koszykF1);

        System.out.println();

        // Teraz przychodzi klient dakar,
        // deklaruje 850 zł na zamówienia
        Client dakar = new Client("dakar", 850, false);

        // Zamówił za dużo jak na tę kwotę
        dakar.add(new Delivery("Żuk", 100));
        dakar.add(new Vintage("Ford T", 50));

        // Co klient dakar ma na swojej liście życzeń
        System.out.println("Lista życzeń klienta " + dakar.getWishlist());

        System.out.println();

        Basket koszykDakar = dakar.getBasket();
        dakar.pack();

        // Co jest na liście życzeń klienta dakar
        System.out.println("Po przepakowaniu, lista życzeń klienta " + dakar.getWishlist());

        System.out.println();

        // A co jest w koszyku klienta dakar
        System.out.println("Po przepakowaniu, koszyk klienta " + dakar.getBasket());

        System.out.println();

        // klient dakar płaci
       dakar.pay(TRANSFER, true);	// płaci przelewem, bez prowizji

        // Ile klientowi dakar zostało pieniędzy?
        System.out.println("Po zapłaceniu, klientowi dakar zostało: " + dakar.getWallet() + " zł");

        // Co zostało w koszyku klienta dakar (za mało pieniędzy miał)
        System.out.println("Po zapłaceniu, koszyk klienta " + koszykDakar);

        System.out.println();

        dakar.returnVehicle(DELIVERY, "Żuk", 50);	// zwrot (do koszyka) 50 km dostawczego "Żuka" z ostatniej transakcji

        // Ile klientowi dakar zostało pieniędzy?
        System.out.println("Po zwrocie, klientowi dakar zostało: " + dakar.getWallet() + " zł");

        System.out.println();

        // Co zostało w koszyku klienta dakar
        System.out.println("Po zwrocie, koszyk klienta " + koszykDakar);

    }
}