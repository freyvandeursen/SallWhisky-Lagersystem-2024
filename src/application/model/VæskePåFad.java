package application.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class VæskePåFad {
    private final List<Fad> fade = new ArrayList<>();
    private final List<Påfyldning> påfyldninger = new ArrayList<>();
    private final List<Aftapning> aftapninger = new ArrayList<>();
    private double mængde;

    public void addFad(Fad fad) {
        if (!fade.contains(fad)) {
            if (!fade.isEmpty()) {
                nuværendeFad().setVæskePåFad(null);
            }
            fade.add(fad);
            fad.setVæskePåFad(this);
        }
    }

    public void addPåfyldning(Påfyldning påfyldning) {
        if (!påfyldninger.contains(påfyldning)) {
            påfyldninger.add(påfyldning);
            påfyldning.setVæskePåFad(this);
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
            påfyldninger.clear();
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
        return påfyldninger.getLast().getDato().plusYears(3).isBefore(LocalDate.now());
    }
    
    public Fad nuværendeFad() {
        return fade.getLast();
    }

    public double getMængde() {
        return mængde;
    }

    public List<Påfyldning> getPåfyldninger() {
        return påfyldninger;
    }
}
