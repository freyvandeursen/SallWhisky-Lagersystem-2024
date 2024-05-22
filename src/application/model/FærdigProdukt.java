package application.model;

import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class FærdigProdukt {
    private final List<Flaske> flasker = new ArrayList<>();
    private final List<Aftapning> aftapninger = new ArrayList<>();
    private static int whiskyIdCounter = 0;
    private int whiskyId;
    private double vandMængde = 0;
    private String navn;
    private String serie;
    private LocalDate dato;

    public FærdigProdukt() {
        this.whiskyId = ++whiskyIdCounter;
        this.dato = LocalDate.now();
    }

    public Aftapning opretAftapning(VæskePåFad væskePåFad, double mængde) {
        Aftapning aftapning = new Aftapning(væskePåFad, mængde, this);
        addAftapning(aftapning);
        return aftapning;
    }

    public void addAftapning(Aftapning nyAftapning) {
        boolean found = false;
        int i = 0;
        while (!found && i < aftapninger.size()) {
            Aftapning aftapning = aftapninger.get(i);
            if (nyAftapning.getVæskePåFad().equals(aftapning.getVæskePåFad())) {
                aftapning.tilføjMængde(nyAftapning.getMængde());
                found = true;
            }
            i++;
        }

        if (!found && !aftapninger.contains(nyAftapning)) {
            aftapninger.add(nyAftapning);
        }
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

    public double whiskyMængdeUdenVand() {
        double totalmængde = 0;
        for (Aftapning aftapning : aftapninger) {
            totalmængde += aftapning.getMængde();
        }
        return totalmængde;
    }

    public double totalMængde() {
        return whiskyMængdeUdenVand() + vandMængde;
    }

    public double mængdeTilbage() {
        double mængdeTilbage = totalMængde();
        for (Flaske flaske : flasker) {
            mængdeTilbage -= flaske.getStørrelse();
        }
        return mængdeTilbage;
    }

    public int muligeFlaskeFyldninger(double flaskeStørrelse) {
        return (int) Math.floor(mængdeTilbage() / flaskeStørrelse);
    }

    public void setNavn(String navn) {
        this.navn = navn;
    }

    public String getNavn() {
        return navn;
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

    public void setSerie(String serie) {
        this.serie = serie;
    }

    public boolean erTom() {
        return aftapninger.isEmpty();
    }

    public Set<VæskePåFad> getVæskeBlandning() {
        Set<VæskePåFad> væskerPåFade = new HashSet<>();
        aftapninger.forEach(aftapning -> væskerPåFade.add(aftapning.getVæskePåFad()));
        return væskerPåFade;
    }

    public String singleCask() {
        return null;
    }

    public double abv() {
        double alkoholMængde = 0;
        double samletMængde = vandMængde;
        for (Aftapning aftapning : aftapninger) {
            double aftapningsMængde = aftapning.getMængde();
            alkoholMængde += (aftapning.abv() * aftapningsMængde);
            samletMængde += aftapningsMængde;
        }
        double abv = alkoholMængde / samletMængde;
        if (alkoholMængde == samletMængde) {
            abv = 0.0;
        }
        return abv;
    }

    public double alder() {
        Set<VæskePåFad> væskerPåFade = getVæskeBlandning();
        LocalDate senestePåfyldningsDato = væskerPåFade.stream().
                map(VæskePåFad::sidstePåfyldningsDato).
                max(LocalDate::compareTo).orElse(null);

        long dage = 0;
        if (senestePåfyldningsDato != null)
            dage = ChronoUnit.DAYS.between(senestePåfyldningsDato, this.dato);

        return Math.floor(((double) dage / 365) * 100) / 100;
    }

    @Override
    public String toString() {
        DecimalFormat decimalFormat = new DecimalFormat("0.0");
        String serieStr = serie == null ? "" : serie;
        return navn + " " + serieStr + ", ABV: " + decimalFormat.format(abv() * 100) + " Total " + decimalFormat.format(totalMængde()) + " Vand: " + vandMængde;
    }
}
