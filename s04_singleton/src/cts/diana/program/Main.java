package cts.diana.program;

import cts.diana.eagerInitialization.Masa;
import cts.diana.eagerInitialization.Ospatar;
import cts.diana.eagerInitialization.Restaurant;
import cts.diana.lazyInitialization.MasaLazy;
import cts.diana.lazyInitialization.OspatarLazy;
import cts.diana.lazyInitialization.RestaurantLazy;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Restaurant restaurant = Restaurant.getInstance();
        restaurant.setDenumire("Trattoria");
        restaurant.adaugaMasa(new Masa(1));
        restaurant.adaugaMasa(new Masa(2));
        restaurant.adaugaMasa(new Masa(3));

        Ospatar ospatar1 = new Ospatar("Andrei");
        Ospatar ospatar2 = new Ospatar("Matei");
        ospatar1.preluareClient(1);
        ospatar2.preluareClient(2);
        ospatar2.preluareClient(1);

        ospatar1.afisareMese();
        ospatar2.afisareMese();
        System.out.println("\n");

        RestaurantLazy restaurantLazy = RestaurantLazy.getInstance();
        restaurantLazy.addMasa(new MasaLazy(1));
        restaurantLazy.addMasa(new MasaLazy(2));

        OspatarLazy ospatarLazy1 = new OspatarLazy("Maria");
        OspatarLazy ospatarLazy2 = new OspatarLazy("Cristi");
        ospatarLazy1.preluareClient(1);
        //ospatarLazy2.preluareClient(2);
        ospatarLazy1.afisareMese();
        //ospatarLazy2.afisareMese();
    }
}