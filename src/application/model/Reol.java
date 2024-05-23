package application.model;

import java.util.ArrayList;
import java.util.List;

public class Reol {
    private int reolID;
    private int højde;
    private int længde;
    private Lager lager;
    private Plads[][] pladser = new Plads[0][0];

    public Reol(int reolID, int højde, int længde, Lager lager) {
        this.reolID = reolID;
        this.højde = højde;
        this.længde = længde;
        this.lager = lager;
        this.pladser = new Plads[længde][højde];
        for (int i = 0; i < længde; i++) {
            for (int j = 0; j < højde; j++) {
                pladser[i][j] = new Plads(i, j);
                pladser[i][j].setReol(this);
            }
        }
    }

    public Lager getLager() {
        return lager;
    }

    public Plads getPlads(int række, int nr) {
        return pladser[række][nr];
    }

    public int getHøjde() {
        return højde;
    }

    public int getLængde() {
        return længde;
    }

    public int getReolID() {
        return reolID;
    }

    public List<Plads> getReolPladser() {
        ArrayList<Plads> pladser = new ArrayList<>();
        for (int i = 0; i < længde; i++) {
            for (int j = 0; j < højde; j++) {
                pladser.add(this.pladser[i][j]);
            }
        }
        return pladser;
    }

    @Override
    public String toString() {
        return "Reol: " + reolID +
                " Rækker: " + længde +
                " Pladser pr. række: " + højde;
    }
}
