package application.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FærdigProdukt {
    private final List<Flaske> flasker = new ArrayList<>();
    private final List<Aftapning> aftapninger = new ArrayList<>();
    private String navn;
    private double vandMængde;
    private LocalDate dato;


    public FærdigProdukt(String navn, double vandMængde, double totalMængde, double alkoholProcent, LocalDate dato) {
        this.navn = navn;
        this.vandMængde = vandMængde;
        this.dato = dato;
    }

    public Flaske opretFlaske(double størrelse) {
        Flaske flaske = new Flaske(størrelse);
        flasker.add(flaske);
        return flaske;
    }

    public double getTotalMængde() {
        double totalMængde = 0;
        if (aftapninger != null) {
            for (Aftapning aftapning : aftapninger) {
                totalMængde += aftapning.getMængde();
            }
        } return totalMængde;
    }

    public double getTotalMængdeMVand() {
        return getTotalMængde() + vandMængde;
    }

    public double getAlkoholProcent() {
        double totalAlkoholProcent = 0;
        double mængdeWhisky = 0;
        int sizeMeasure = 0;
        for (Aftapning aftapning : aftapninger) {
            totalAlkoholProcent += aftapning.getVæskePåFad().getAlkoholProcent();
            sizeMeasure++;
        }
        totalAlkoholProcent = totalAlkoholProcent / sizeMeasure;
        double totalMængdeAlkohol = totalAlkoholProcent / 100 * getTotalMængde();
        return totalMængdeAlkohol / getTotalMængdeMVand() * 100;
    }
}
