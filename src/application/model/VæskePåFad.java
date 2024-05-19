package application.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class VæskePåFad {
    private Fad fad;
    private final List<Påfyldning> påfyldninger = new ArrayList<>();
    private final List<Aftapning> aftapninger = new ArrayList<>();
    private final List<Destillat> destillatBlandning = new ArrayList<>();
    private double mængde;

    public VæskePåFad(Fad fad) {
        this.fad = fad;
    }

    public Påfyldning opretPåfyldning(Medarbejder medarbejder) {
        Påfyldning påfyldning = new Påfyldning(fad, medarbejder, this);
        return påfyldning;
    }

    public void addPåfyldning(Påfyldning påfyldning) {
        if (!påfyldninger.contains(påfyldning)) {
            påfyldninger.add(påfyldning);
            destillatBlandning.addAll(påfyldning.getDestillatBlandning());
        }
        mængde += påfyldning.mængdePåfyldt();
    }

    public void removePåfyldning(Påfyldning påfyldning) {
        if (påfyldninger.contains(påfyldning)) {
            påfyldninger.remove(påfyldning);
        }
    }

    public void addAftapning(Aftapning aftapning) {
        if (!aftapninger.contains(aftapning)) {
            aftapninger.add(aftapning);
        }
        mængde -= aftapning.getMængde();

        if (mængde == 0) {
            fad.opretVæskePåFad();
        }
    }

    public String getVæske() {
        String væske = "Fadet er tomt";
        if (!påfyldninger.isEmpty()) {
            væske = påfyldninger.getFirst().getVæskeBlandning();
            for (int i = 1; i < påfyldninger.size(); i++) {
                væske += påfyldninger.get(i).getVæskeBlandning();
            }
        }
        return væske;
    }

    public boolean erWhisky() {
        if (!påfyldninger.isEmpty()) {
            return påfyldninger.getLast().getDato().plusYears(3).isBefore(LocalDate.now());
        }
        else return false;
    }

    public Fad getFad() {
        return fad;
    }

    public double getMængde() {
        return mængde;
    }

    public List<Påfyldning> getPåfyldninger() {
        return påfyldninger;
    }

    public List<Destillat> getDestillatBlandning() {
        return destillatBlandning;
    }

    @Override
    public String toString() {
        return "fad=" + fad.getFadnr() +
                ", mængde=" + mængde +
                '}';
    }
}
