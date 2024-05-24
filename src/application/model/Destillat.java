package application.model;

import java.text.DecimalFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Destillat {
    private final List<DestillatAndel> destillatAndele = new ArrayList<>();
    private Medarbejder medarbejder;
    private Maltbatch maltbatch;
    private LocalDate startDato;
    private LocalDate slutDato;
    private double mængde;
    private double alkoholprocent;
    private RygeMatriale rygemateriale;
    private String kommentar = "";
    private int newMake;
    private static int newMakeCounter = 0;

    public Destillat(LocalDate startDato, LocalDate slutDato, double mængde, double alkoholprocent, Medarbejder medarbejder, Maltbatch maltbatch) {
        this.startDato = startDato;
        this.slutDato = slutDato;
        this.mængde = mængde;
        this.alkoholprocent = alkoholprocent;
        this.medarbejder = medarbejder;
        medarbejder.addDestillat(this);
        this.maltbatch = maltbatch;
        this.newMake = ++newMakeCounter;
    }

    public DestillatAndel opretDestillatAndel(double mængde, Påfyldning påfyldning) {
        DestillatAndel destillatAndel = new DestillatAndel(mængde, påfyldning, this);
        addDestillatAndel(destillatAndel);
        return destillatAndel;
    }

    public void addDestillatAndel(DestillatAndel nyAndel) {
        boolean found = false;
        int i = 0;
        while (!found && i < destillatAndele.size()) {
            DestillatAndel andel = destillatAndele.get(i);
            if (andel.getPåfyldning().equals(nyAndel.getPåfyldning())) {
                found = true;
            }
            i++;
        }
        if (!found) {
            destillatAndele.add(nyAndel);
        }
    }

    public void removeDestillatAndel(DestillatAndel destillatAndel) {
        if (destillatAndele.contains(destillatAndel)) {
            destillatAndele.remove(destillatAndel);
        }
    }

    public double mængdeTilbage() {
        double mængdeTilbage = mængde;
        for (DestillatAndel destillatAndel : destillatAndele) {
            mængdeTilbage -= destillatAndel.getMængde();
        }
        return mængdeTilbage;
    }

    public String getNewMake() {
        return rygemateriale != null ? "NM" + this.newMake + "P" : "NM" + this.newMake + "";
    }

    public boolean erFordelt() {
        return mængdeTilbage() == 0;
    }

    public void setRygemateriale(RygeMatriale rygemateriale) {
        this.rygemateriale = rygemateriale;
    }

    public void setKommentar(String kommentar) {
        this.kommentar = kommentar;
    }

    public List<DestillatAndel> getDestillatAndele() {
        return destillatAndele;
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

    public String getKommentar() {
        return kommentar;
    }

    public double abv() {
        return alkoholprocent / 100;
    }

    public double getAlkoholprocent() {
        return alkoholprocent;
    }

    public RygeMatriale getRygemateriale() {
        return rygemateriale;
    }

    public Medarbejder getMedarbejder() {
        return medarbejder;
    }

    public Maltbatch getMaltbatch() {
        return maltbatch;
    }

    @Override
    public String toString() {
        return getNewMake();
    }

    public String infoString() {
        DecimalFormat decimalFormat = new DecimalFormat("0.0");
        String info = "";
        info = "Batchnummer: " + newMake + "\nStartdato: " + startDato + "\nSlutdato: " + slutDato + "\nMængde: " + mængde
                + "\nABV: " + decimalFormat.format(abv() * 100) + "\n\nMaltbatch: " + maltbatch.getBatchNummer() + "\nMark: "
                + maltbatch.getMark() + "\nKorn: " + maltbatch.getKorn() + "\nDyrket af: " + maltbatch.getMark().dyrker()
                + "\n\nKommentar: " + kommentar;
        return info;
    }
}
