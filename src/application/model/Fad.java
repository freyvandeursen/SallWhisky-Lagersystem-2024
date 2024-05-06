package application.model;

import java.util.ArrayList;

public class Fad {
    private static int fadnr = 0;
    private String leverandør;
    private String oprindelsesland;
    private String fadtype;
    private double størrelse;
    private ArrayList<Destillat> destillater;

    public Fad(String leverandør, String oprindelsesland, String fadtype, double størrelse) {
        this.fadnr = ++fadnr;
        this.leverandør = leverandør;
        this.oprindelsesland = oprindelsesland;
        this.fadtype = fadtype;
        this.størrelse = størrelse;
    }

    public int getFadnr() {
        return fadnr;
    }

    public void setFadnr(int fadnr) {
        this.fadnr = fadnr;
    }

    public String getLeverandør() {
        return leverandør;
    }

    public void setLeverandør(String leverandør) {
        this.leverandør = leverandør;
    }

    public String getOprindelsesland() {
        return oprindelsesland;
    }

    public void setOprindelsesland(String oprindelsesland) {
        this.oprindelsesland = oprindelsesland;
    }

    public String getFadtype() {
        return fadtype;
    }

    public void setFadtype(String fadtype) {
        this.fadtype = fadtype;
    }

    public double getStørrelse() {
        return størrelse;
    }

    public void setStørrelse(double størrelse) {
        this.størrelse = størrelse;
    }

    public void addDestillat(Destillat destillat) {
        destillater.add(destillat);
    }
}
