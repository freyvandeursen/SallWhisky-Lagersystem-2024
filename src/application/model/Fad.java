package application.model;

import java.time.LocalDate;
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

    @Override
    public String toString() {
        return "fadnr: " + fadnr + " " + fadtype + " " + oprindelsesland;
    }
}
