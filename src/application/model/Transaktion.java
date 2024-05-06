package application.model;

import java.time.LocalDate;

public class Transaktion {
    private LocalDate dato;
    private double mængde;
    private String medarbejder;
    private String kommentar;


    public Transaktion(LocalDate dato, double mængde, String medarbejder, String kommentar) {
        this.dato = dato;
        this.mængde = mængde;
        this.medarbejder = medarbejder;
        this.kommentar = kommentar;
    }

    public LocalDate getDato() {
        return dato;
    }

    public double getMængde() {
        return mængde;
    }

    public String getMedarbejder() {
        return medarbejder;
    }

    public String getKommentar() {
        return kommentar;
    }
}
