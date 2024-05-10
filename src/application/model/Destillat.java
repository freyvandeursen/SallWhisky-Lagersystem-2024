package application.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Destillat {
    private Maltbatch maltbatch;
    private Medarbejder medarbejder;
    private LocalDate startDato;
    private LocalDate slutDato;
    private double mængde;
    private double restMængde;
    private double alkoholprocent;
    private String rygemateriale;
    private String kommentar;
    private static int newMake = 0;
    private final List<DestillatAndel> destillatAndele = new ArrayList<>();

    public Destillat(LocalDate startDato, LocalDate slutDato, double mængde, double alkoholprocent, Medarbejder medarbejder) {
        this.startDato = startDato;
        this.slutDato = slutDato;
        this.mængde = mængde;
        this.alkoholprocent = alkoholprocent;
        this.medarbejder = medarbejder;
        this.maltbatch = maltbatch;
        this.newMake = ++newMake;
    }

    public DestillatAndel opretDestillatAndel(double mængde, Påfyldning påfyldning) {
        DestillatAndel destillatAndel = new DestillatAndel(mængde, påfyldning, this);
        destillatAndele.add(destillatAndel);
        påfyldning.addDestillatAndel(destillatAndel);
        return destillatAndel;
    }

    public void setRygemateriale(String rygemateriale) {
        this.rygemateriale = rygemateriale;
    }

    public void setKommentar(String kommentar) {
        this.kommentar = kommentar;
    }

    public void setMaltbatch(Maltbatch maltbatch) {
        this.maltbatch = maltbatch;
    }

    public String getNewMake() {
        return rygemateriale != null ? this.newMake + "P" : this.newMake + "";
    }

    public double mængdeTilbage() {
        double mængdeTilbage = mængde;
        for (DestillatAndel destillatAndel : destillatAndele) {
            mængdeTilbage -= destillatAndel.getMængde();
        }
        return mængdeTilbage;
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

    public Medarbejder getMedarbejder() {
        return medarbejder;
    }

    public String getKommentar() {
        return kommentar;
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
                ", medarbejder='" + medarbejder.toString() + '\'' +
                ", kommentar='" + kommentar + '\'';
    }
}
