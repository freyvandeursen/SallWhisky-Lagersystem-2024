package application.model;

import java.util.ArrayList;
import java.util.List;

public class VæskePåFad {
    private final List<Fad> fade = new ArrayList<>();
    private final List<Påfyldning> påfyldninger = new ArrayList<>();
    private final List<Aftapning> aftapninger = new ArrayList<>();
    private double mængde;

    public void addFad(Fad fad) {
        if (!fade.contains(fad)) {
            fade.add(fad);
        }
    }

    public void addPåfyldning(Påfyldning påfyldning) {
        if (!påfyldninger.contains(påfyldning)) {
            påfyldninger.add(påfyldning);
        }
        mængde += påfyldning.mængdePåfyldt();
    }

    public void addAftapning(Aftapning aftapning) {
        if (!aftapninger.contains(aftapning)) {
            aftapninger.add(aftapning);
        }
        mængde -= aftapning.getMængde();
    }

    public double getMængde() {
        return mængde;
    }
}
