package application.model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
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
        this.mængde = 0;
        this.tom = false;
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

    public void addAftapning(Aftapning nyAftapning) {
        boolean found = false;
        int i = 0;
        while (!found && i < aftapninger.size()) {
            Aftapning aftapning = aftapninger.get(i);
            if (nyAftapning.getFærdigProdukt().equals(aftapning.getFærdigProdukt())) {
                found = true;
            }
            i++;
        }

        if (!found && !aftapninger.contains(nyAftapning)) {
            aftapninger.add(nyAftapning);
        }

        mængde -= nyAftapning.getMængde();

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
        return sidstePåfyldningsDato().plusYears(3).isBefore(LocalDate.now());
    }

    public LocalDate sidstePåfyldningsDato() {
        if (!påfyldninger.isEmpty()) {
            return påfyldninger.getLast().getDato();
        } else return LocalDate.now();
    }

    public Set<Destillat> getDestillatBlandning() {
        Set<Destillat> destillater = new HashSet<>();
        påfyldninger.forEach(påfyldning -> destillater.addAll(påfyldning.getDestillatBlandning()));
        return destillater;
    }

    public double alder() {
        LocalDate senestePåfyldningsDato = påfyldninger.stream().
                map(Påfyldning::getDato).
                max(LocalDate::compareTo).orElse(null);

        long dage = ChronoUnit.DAYS.between(senestePåfyldningsDato, LocalDate.now());
        return Math.floor(((double) dage / 365) * 100) / 100;
    }

    public double abv() {
        double alkoholMængde = 0;
        double samletMængde = 0;
        for (Påfyldning påfyldning : påfyldninger) {
            double mængdePåfyldt = påfyldning.mængdePåfyldt();
            alkoholMængde += (påfyldning.abv() * mængdePåfyldt);
            samletMængde += mængdePåfyldt;
        }
        return alkoholMængde / samletMængde;
    }
    // sum(p * v) / sum(v)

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

    public List<Aftapning> getAftapninger() {
        return aftapninger;
    }

    @Override
    public String toString() {
        return "fadnr: #" + fad.getFadnr() + " Ex-" + fad.getFadtype() + " Lagringstid: " + alder() + " abv " + this.abv() + " Destillat blandning: " + getDestillatBlandning() + " mængde: " + mængde;
    }
}


