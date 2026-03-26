package cts.curs.Cuptor;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Cuptor {
    private static Cuptor instance;
    private static Map<String, Cuptor> listaCuptoare;

    //SingletonData-NU SUNT STATICE
    private int gradeMax;
    private List<Preparat> listaAsteptare;

    //constructor
    private Cuptor() {
        listaAsteptare = new ArrayList<Preparat>();
    }

    public static Cuptor getInstance(){
        if(instance == null){
            instance = new Cuptor();
        }
        return instance;
    }

    //Singleton operations
    public void addPreparat(Preparat p){
        instance.listaAsteptare.add(p);
    }

    @Override
    public String toString() {
        return "Cuptor{" +
                "gradeMax=" + gradeMax +
                ", listaAsteptare=" + listaAsteptare +
                '}';
    }
}
