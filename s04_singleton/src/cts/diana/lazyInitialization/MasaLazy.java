package cts.diana.lazyInitialization;

public class MasaLazy {
    private int id;
    private boolean esteDisponibila;
    public MasaLazy(int id) {
        this.id = id;
        this.esteDisponibila = true;
    }

    public int getId() {
        return id;
    }

    public boolean isEsteDisponibila() {
        return esteDisponibila;
    }

    public void setEsteDisponibila(boolean esteDisponibila) {
        this.esteDisponibila = esteDisponibila;
    }

    @Override
    public String toString() {
        return "Masa{" +
                "id=" + id +
                ", esteDisponibila=" + esteDisponibila +
                '}';
    }
}
