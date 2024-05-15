package application.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FærdigProdukt {
    private final List<Flaske> flasker = new ArrayList<>();
    private final List<Aftapning> aftapninger = new ArrayList<>();
    private String navn;
    private double vandMængde;
    private double totalMængde;
    private double alkoholProcent;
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


}
