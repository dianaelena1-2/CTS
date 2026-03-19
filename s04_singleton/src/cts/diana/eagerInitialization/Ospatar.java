package cts.diana.eagerInitialization;

public class Ospatar {
    private String nume;

    public Ospatar(String nume) {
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
        try {
            Restaurant.getInstance().ocupareMasa(id);
            System.out.println("Masa a fost ocupata\n");
        } catch (RuntimeException e){
            System.out.println("Masa nu este disponibila! Cauta alta varianta!\n");
        }
    }
    public void afisareMese(){
        Restaurant.getInstance().afisareMese();
    }

    @Override
    public String toString() {
        return "Ospatar{" +
                "nume='" + nume + '\'' +
                '}';
    }
}
