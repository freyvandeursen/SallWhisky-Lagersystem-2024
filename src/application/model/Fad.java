package application.model;

import java.time.LocalDate;
import java.util.ArrayList;

public class Fad {
    private static int fadnr = 0;
    private String leverandør;
    private String oprindelsesland;
    private String fadtype;
    private double størrelse;
    private ArrayList<Destillat> destillater;
    private ArrayList<Transaktion> transaktioner;

    public Fad(String leverandør, String oprindelsesland, String fadtype, double størrelse) {
        this.fadnr = ++fadnr;
        this.leverandør = leverandør;
        this.oprindelsesland = oprindelsesland;
        this.fadtype = fadtype;
        this.størrelse = størrelse;
    }

    public Transaktion opretPåfyldning(LocalDate dato, double mængde, String medarbejder, String kommentar) {
        Transaktion transaktion = new Transaktion(dato, mængde, medarbejder, kommentar);
        if (transaktion.getMængde() > størrelse - getFadMængde())
            throw new IllegalArgumentException("Mængde for stor");
        else {
            transaktioner.add(transaktion);
        } return transaktion;
    }

    public Transaktion opretAftapning(LocalDate dato, double mængde, String medarbejder, String kommentar) {
        //Sætter mængde til minus
        mængde = mængde - (mængde * 2);
        Transaktion transaktion = new Transaktion(dato, mængde, medarbejder, kommentar);
        if (transaktion.getMængde() - getFadMængde() < 0) {
            throw new IllegalArgumentException("Der er ikke nok destillat på fadet");
        }
        else {
            transaktioner.add(transaktion);
        } return transaktion;
    }

    public void addTransaktion(Transaktion transaktion){
        if (!transaktioner.contains(transaktion))
            transaktioner.add(transaktion);
    }

    public double getFadMængde() {
        double mængde = 0;
        if (transaktioner.isEmpty())
            return mængde;
        else {
            for (Transaktion transaktion : transaktioner) {
                mængde = transaktion.getMængde();
            }
        }
        return mængde;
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

    //@todo: Check ledige fade og kast dem tilbage som liste.
}
