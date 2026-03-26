package cts.diana.lazyInitialization;

import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;

public class RestaurantLazy {
    private String denumire;
    private Map<Integer, MasaLazy> mapa;
    private static RestaurantLazy instance;
    private RestaurantLazy(){
        mapa = new HashMap<Integer, MasaLazy>();
    }
    public static RestaurantLazy getInstance(){
        if(instance == null){
            instance = new RestaurantLazy();
        }
        return instance;
    }

    public void addMasa(MasaLazy masa){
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
