package application.model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalUnit;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class FærdigProdukt {
    private final List<Flaske> flasker = new ArrayList<>();
    private final List<Aftapning> aftapninger = new ArrayList<>();
    private static int whiskyIdCounter = 0;
    private int whiskyId;
    private String navn;
    private double vandMængde;
    private LocalDate dato;
    private double ABV;
    private String serie;

    public FærdigProdukt(String navn, double vandMængde) {
        this.whiskyId = ++whiskyIdCounter;
        this.navn = navn;
        this.vandMængde = vandMængde;
        this.dato = LocalDate.now();
    }

    public FærdigProdukt() {
        this.whiskyId = ++whiskyIdCounter;
        this.dato = LocalDate.now();
    }

    public Aftapning opretAftapning(VæskePåFad væskePåFad, double mængde) {
        Aftapning aftapning = new Aftapning(væskePåFad, mængde, this);
        aftapninger.add(aftapning);
        return aftapning;
    }

    public void removeAftapning(Aftapning aftapning) {
        if (aftapninger.contains(aftapning)) {
            aftapninger.remove(aftapning);
        }
    }

    public Flaske opretFlaske(double størrelse) {
        Flaske flaske = new Flaske(størrelse, (flasker.size() + 1), this);
        flasker.add(flaske);
        return flaske;
    }

    public int fyldteFlasker() {
        return flasker.size();
    }

    public double whiskyMængdeUVand() {
        double totalmængde = 0;
        for (Aftapning aftapning : aftapninger) {
            totalmængde += aftapning.getMængde();
        }
        return totalmængde;
    }

    public double totalMængde() {
        return whiskyMængdeUVand() + vandMængde;
    }

    public int muligeFlaskeFyldninger(double flaskeStørrelse) {
        return (int) (whiskyMængdeUVand() / flaskeStørrelse);
    }

    public void setNavn(String navn) {
        this.navn = navn;
    }

    public String getNavn() {
        return navn;
    }

    public void setABV(double ABV) {
        this.ABV = ABV;
    }

    public double getABV() {
        return ABV;
    }

    public void setVandMængde(double vandMængde) {
        this.vandMængde = vandMængde;
    }

    public double getVandMængde() {
        return vandMængde;
    }

    public List<Aftapning> getAftapninger() {
        return new ArrayList<>(aftapninger);
    }

    public String getSerie() {
        return serie;
    }

    public Set<VæskePåFad> getVæskeBlandning() {
        Set<VæskePåFad> væskerPåFade = new HashSet<>();
        aftapninger.forEach(aftapning -> væskerPåFade.add(aftapning.getVæskePåFad()));
        return væskerPåFade;
    }

    public String singleCask() {
        return null;
    }

    public double alder() {
        Set<VæskePåFad> væskerPåFade = getVæskeBlandning();
        LocalDate senestePåfyldningsDato = væskerPåFade.stream().
                map(VæskePåFad::sidstePåfyldningsDato).
                max(LocalDate::compareTo).orElse(null);

        long dage = ChronoUnit.DAYS.between(senestePåfyldningsDato, this.dato);

        return Math.floor(((double) dage / 365) * 100) / 100;
    }

//    public Double getAlkoholProcent() {
//        double alkoholProcent = 0;
//        double totalAlkoholMængde = 0;
//        for (Aftapning aftapning : aftapninger) {
//            for (Påfyldning påfyldning : aftapning.getVæskePåFad().getPåfyldninger()) {
//                for (DestillatAndel destillatAndel : påfyldning.getDestillatAndele()) {
//                    totalAlkoholMængde += destillatAndel.getAlkoholMængde();
//                }
//            }
//        }
//        alkoholProcent = totalAlkoholMængde / totalMængde() + 100;
//        return null;
//    }

    @Override
    public String toString() {
        return ", navn='" + navn + '\'' +
                ", aftapninger=" + aftapninger +
                ", whiskyId=" + whiskyId +
                ", vandMængde=" + vandMængde +
                "ABV=" + ABV +
                ", dato=" + dato +
                '}';
    }
}
