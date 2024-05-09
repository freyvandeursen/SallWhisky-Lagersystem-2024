package application.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Locale;

public class Destillat {
    private Maltbatch maltbatch;
    private String medarbejder;
    private LocalDate startDato;
    private LocalDate slutDato;
    private double mængde;
    private double restMængde;
    private double alkoholprocent;
    private String rygemateriale;
    private String kommentar;
    private static int newMake = 0;
    Boolean røget;
    private ArrayList<DestillatAndel> destillatAndele;

    public Destillat(LocalDate startDato, LocalDate slutDato, double mængde, double alkoholprocent, String medarbejder) {
        this.startDato = startDato;
        this.slutDato = slutDato;
        this.mængde = mængde;
        this.alkoholprocent = alkoholprocent;
        this.medarbejder = medarbejder;
        this.newMake = ++newMake;
    }

    public void setRygemateriale(String rygemateriale) {
        this.rygemateriale = rygemateriale;
    }

    public void setKommentar(String kommentar) {
        this.kommentar = kommentar;
    }

    public LocalDate getStartDato() {
        return startDato;
    }

    public LocalDate getSlutDato() {
        return slutDato;
    }

    public double getMængde() {
        return mængde;
    }

    public double getAlkoholprocent() {
        return alkoholprocent;
    }

    public String getRygemateriale() {
        return rygemateriale;
    }

    public String getMedarbejder() {
        return medarbejder;
    }

    public String getKommentar() {
        return kommentar;
    }

    public void setMaltbatch(Maltbatch maltbatch) {
        this.maltbatch = maltbatch;
    }

    @Override
    public String toString() {
        return "Destillat{" +
                "New make nummerr: " + newMake +
                ", maltbatch=" + maltbatch +
                ", startDato=" + startDato +
                ", slutDato=" + slutDato +
                ", mængde=" + mængde +
                ", alkoholprocent=" + alkoholprocent +
                ", rygemateriale='" + rygemateriale + '\'' +
                ", medarbejder='" + medarbejder + '\'' +
                ", kommentar='" + kommentar + '\'' +
                ", røget=" + røget +
                '}';
    }
}
