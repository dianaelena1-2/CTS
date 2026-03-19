package cts.diana.program;

import cts.diana.eagerinitialization.Masa;
import cts.diana.eagerinitialization.Ospatar;
import cts.diana.eagerinitialization.Restaurant;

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
    }
}