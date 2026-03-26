package cts.diana.lazyInitialization;

public class OspatarLazy {
    private String nume;

    public OspatarLazy(String nume) {
        this.nume = nume;
    }

    public String getNume() {
        return nume;
    }

    public void setNume(String nume) {
        this.nume = nume;
    }

    public void preluareClient(int id){
        System.out.println("Ospatarul preia clientul");
        try{
            RestaurantLazy.getInstance().ocupareMasa(id);
            System.out.println("Masa a fost ocupata\n");
        } catch (RuntimeException e){
            System.out.println("Masa nu este disponibila! Cauta alta varianta!\n");
        }
    }
    public void afisareMese(){
        RestaurantLazy.getInstance().afisareMese();
    }

    @Override
    public String toString() {
        return "Ospatar{" +
                "nume='" + nume + '\'' +
                '}';
    }
}
