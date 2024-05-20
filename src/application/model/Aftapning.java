package application.model;

import java.time.LocalDate;

public class Aftapning {

    private VæskePåFad væskePåFad;
    private FærdigProdukt færdigProdukt;
    private double mængde;
    private LocalDate dato;

    public Aftapning(VæskePåFad væskePåFad, double mængde, FærdigProdukt færdigProdukt) {
        this.væskePåFad = væskePåFad;
        væskePåFad.addAftapning(this);
        this.færdigProdukt = færdigProdukt;
        this.mængde = mængde;
        this.dato = LocalDate.now();
    }

    public double getMængde() {
        return mængde;
    }

    public VæskePåFad getVæskePåFad() {
        return væskePåFad;
    }

    public FærdigProdukt getFærdigProdukt() {
        return færdigProdukt;
    }

    public LocalDate getDato() {
        return dato;
    }

    @Override
    public String toString() {
        return "fadnr: " + (væskePåFad.getFad() != null ? væskePåFad.getFad().getFadnr() : "null") + "Mængde: " + mængde;
    }
}
