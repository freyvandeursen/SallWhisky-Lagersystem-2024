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
    private double mængde;
    private boolean tom;

    public VæskePåFad(Fad fad) {
        this.fad = fad;
        mængde = 0;
        tom = false;
    }

    public Påfyldning opretPåfyldning(Medarbejder medarbejder) {
        Påfyldning påfyldning = new Påfyldning(fad, medarbejder, this);
        return påfyldning;
    }

    public void addPåfyldning(Påfyldning påfyldning) {
        if (!påfyldninger.contains(påfyldning)) {
            påfyldninger.add(påfyldning);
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
            tom = true;
        }
    }

    public void removeAftapning(Aftapning aftapning) {
        if (aftapninger.contains(aftapning)) {
            aftapninger.remove(aftapning);
        }
        mængde += aftapning.getMængde();
        if (tom && mængde > 0) {
            tom = false;
        }
    }

    public boolean erWhisky() {
        if (!påfyldninger.isEmpty()) {
            return påfyldninger.getLast().getDato().plusYears(3).isBefore(LocalDate.now());
        } else return false;
    }

    public LocalDate sidstePåfyldningsDato() {
        if (!påfyldninger.isEmpty()) {
            return påfyldninger.getLast().getDato();
        } else return null;
    }

    public Set<Destillat> getDestillatBlandning() {
        Set<Destillat> destillater = new HashSet<>();
        påfyldninger.forEach(påfyldning -> destillater.addAll(påfyldning.getDestillatBlandning()));
        return destillater;
    }

    public Fad getFad() {
        return fad;
    }

    public double getMængde() {
        return mængde;
    }

    public boolean isTom() {
        return tom;
    }

    public List<Påfyldning> getPåfyldninger() {
        return påfyldninger;
    }

    @Override
    public String toString() {
        return "fad=" + fad.getFadnr() + ", mængde= " + mængde + '}';
    }
}
