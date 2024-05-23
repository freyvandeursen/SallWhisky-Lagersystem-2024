package application.model;

import java.util.ArrayList;
import java.util.List;

public class Lager {
    private String lokation;
    private static int lagerIDCount = 0;
    private int lagerID = 0;
    private List<Reol> reoler = new ArrayList<>();
    private static int reolId = 1;

    public int getLagerID() {
        return lagerID;
    }

    public Lager(String lokation) {
        this.lokation = lokation;
        this.lagerID = ++lagerIDCount;
    }

    public List<Reol> getReoler() {
        return reoler;
    }

    public Reol createAndAddReol(int højde, int længde) {
        Reol reol = new Reol(reolId, højde, længde, this);
        ++reolId;
        reoler.add(reol);
        return reol;
    }

    public String getLokation() {
        return lokation;
    }

    @Override
    public String toString() {
        return "Lager: " + lagerID +
                " Adresse: '" + lokation;
    }
}
