package application.model;

import java.util.ArrayList;
import java.util.List;

public class VæskePåFad {
    private double mængde;
    private List<Påfyldning> påfyldninger = new ArrayList<>();
    private List<Fad> fade = new ArrayList<>();
    private List<Aftapning> aftapninger = new ArrayList<>();

    public double getMængde() {
        return mængde;
    }

    public List<Påfyldning> getPåfyldninger() {
        return påfyldninger;
    }

    public List<Fad> getFade() {
        return fade;
    }

    public List<Aftapning> getAftapninger() {
        return aftapninger;
    }

    public double getAlkoholProcent(){
        double alkoholProcent = 0;
        int sizeMeasure = 0;
        for (Påfyldning påfyldning : påfyldninger) {
            for (DestillatAndel destillatAndel : påfyldning.getDestillatAndele()) {
                alkoholProcent += destillatAndel.getDestillat().getAlkoholprocent();
                sizeMeasure++;
            }
        } return alkoholProcent / sizeMeasure;
    }
}
