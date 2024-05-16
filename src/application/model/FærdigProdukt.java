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

    public FærdigProdukt(String navn, double vandMængde, LocalDate dato) {
        this.navn = navn;
        this.vandMængde = vandMængde;
        this.dato = dato;
    }

    public Aftapning opretAftapning(VæskePåFad væskePåFad, double mængde) {
        Aftapning aftapning = new Aftapning(væskePåFad, mængde, this);
        aftapninger.add(aftapning);
        return aftapning;
    }

    public Flaske opretFlaske(double størrelse) {
        Flaske flaske = new Flaske(størrelse, (flasker.size() + 1), this);
        flasker.add(flaske);
        return flaske;
    }

    public int fyldteFlasker() {
        return flasker.size();
    }

    public double totalmængde() {
        double totalmængde = 0;
        for (Aftapning aftapning : aftapninger) {
            totalmængde += aftapning.getMængde();
        }
        return totalmængde + vandMængde;
    }

    public int muligeFlaskeFyldninger(double flaskeStørrelse) {
        return (int) (totalmængde() / flaskeStørrelse);
    }

}
