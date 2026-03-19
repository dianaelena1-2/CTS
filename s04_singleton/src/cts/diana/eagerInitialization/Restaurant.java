package cts.diana.eagerInitialization;

import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;

public class Restaurant {
    private String denumire;
    private Map<Integer, Masa> mapa;
    private static final Restaurant instance = new Restaurant();

    private Restaurant() {
        mapa = new HashMap<Integer, Masa>();
    }

    public static Restaurant getInstance(){
        return instance;
    }

    public String getDenumire() {
        return denumire;
    }

    public void setDenumire(String denumire) {
        this.denumire = denumire;
    }

    public void adaugaMasa(Masa masa){
        if(masa == null){
            throw new IllegalArgumentException("Masa nu poate fi null!");
        }
        mapa.put(masa.getId(), masa);
    }
    public void ocupareMasa(int id){
        if(!mapa.containsKey(id)){
            throw new NoSuchElementException("Masa nu exista");
        }
        if(!mapa.get(id).isEsteDisponibila()){
            throw new RuntimeException("Masa este deja ocupata");
        }
        mapa.get(id).setEsteDisponibila(false);
    }
    public void afisareMese(){
        System.out.println(this);
    }

    @Override
    public String toString() {
        return "Restaurant{" +
                "denumire='" + denumire + '\'' +
                ", mapa=" + mapa +
                '}';
    }
}
