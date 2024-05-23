package application.model;

import java.util.ArrayList;
import java.util.List;

public class Fad {
    private final List<VæskePåFad> væskerPåFad = new ArrayList<>();
    private static int fadnrCounter = 0;
    private int fadnr;
    private String leverandør;
    private String oprindelsesland;
    private String fadtype;
    private double størrelse;
    private Plads plads;

    public Fad(String leverandør, String oprindelsesland, String fadtype, double størrelse) {
        this.fadnr = ++fadnrCounter;
        this.leverandør = leverandør;
        this.oprindelsesland = oprindelsesland;
        this.fadtype = fadtype;
        this.størrelse = størrelse;
    }

    public VæskePåFad opretVæskePåFad() {
        VæskePåFad væskePåFad = new VæskePåFad(this);
        væskerPåFad.add(væskePåFad);
        return væskePåFad;
    }

    public double pladsTilbage() {
        return størrelse - nuværendeVæskePåFad().getMængde();
    }

    public boolean erLedig() {
        return pladsTilbage() > 0;
    }

    public VæskePåFad nuværendeVæskePåFad() {
        return væskerPåFad.getLast();
    }

    public List<VæskePåFad> getVæskerPåFad() {
        return væskerPåFad;
    }

    public int getFadnr() {
        return fadnr;
    }

    public String getLeverandør() {
        return leverandør;
    }

    public String getOprindelsesland() {
        return oprindelsesland;
    }

    public String getFadtype() {
        return fadtype;
    }

    public double getStørrelse() {
        return størrelse;
    }

    public Plads getPlads() {
        return plads;
    }

    public void setPlads(Plads plads) {
        this.plads = plads;
    }

    public void addPladsTilFad(int række, int højde, Reol reol, Fad fad) {
        reol.getPlads(række, højde).addFadTilPlads(fad);
    }

    public String infoString() {
        String nuværendeVæske = "";
        String info = "";
        if (!this.nuværendeVæskePåFad().isTom()) {
            for (Påfyldning påfyldning : this.nuværendeVæskePåFad().getPåfyldninger()) {
                for (DestillatAndel desAndel : påfyldning.getDestillatAndele()) {
                    String temp = nuværendeVæske;
                    nuværendeVæske = temp + desAndel.getMængde() + "L " + "Batch: " + desAndel.getDestillat().getNewMake() + "\n";
                }
            }
        }

        String lagerString = "";
        String placering = "";
        String reol = "";
        if (plads != null) {
            lagerString = plads.getReol().getLager().getLokation();
            reol = "" + plads.getReol().getReolID();
            placering = "" + plads.getRække() + ", " + plads.getPladsNr();
        }
        if (!nuværendeVæske.isEmpty()) {
            info = "Fadnummer: " + fadnr + "\nStørrelse: " + størrelse +
                    "\nNuværende indhold: " + nuværendeVæske +
                    "\nResterende plads: " + pladsTilbage() +
                    "\nFadtype: " + fadtype +
                    "\nLager: " + lagerString +
                    "\nReol: " + reol +
                    "\nPlacering: " + placering;
        }
        else {
            info = "Fadnummer: " + fadnr + "\nStørrelse: " + størrelse +
                    "\nNuværende indhold: " + "tomt" +
                    "\nResterende plads: " + pladsTilbage() +
                    "\nFadtype: " + fadtype +
                    "\nLager: " + lagerString +
                    "\nReol: " + reol +
                    "\nPlacering: " + placering;
        }

        return info;
    }

    @Override
    public String toString() {
        return "fadnr: " + fadnr + " " + fadtype + " " + oprindelsesland;
    }
}
