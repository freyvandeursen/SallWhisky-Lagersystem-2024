package application.model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Påfyldning {
    private final List<DestillatAndel> destillatAndele = new ArrayList<>();
    private Medarbejder medarbejder;
    private Fad fad;
    private LocalDate dato = LocalDate.now();
    private String kommentar = "";

    public Påfyldning(Fad fad, Medarbejder medarbejder) {
        this.fad = fad;
        this.medarbejder = medarbejder;
        medarbejder.addPåfyldning(this);
    }

    public void addDestillatAndel(DestillatAndel destillatAndel) {
        if (!destillatAndele.contains(destillatAndel)) {
            destillatAndele.add(destillatAndel);
        }
    }

    public double mængdePåfyldt() {
        double mængdePåfyldt = 0;
        for (DestillatAndel destillatAndel : destillatAndele) {
            mængdePåfyldt += destillatAndel.getMængde();
        }
        return mængdePåfyldt;
    }

    public void tilføjKommentar(String kommentar) {
        this.kommentar = LocalTime.now() + "\n" +  this.kommentar + kommentar + "\n";
    }

    public LocalDate getDato() {
        return dato;
    }

    public Medarbejder getMedarbejder() {
        return medarbejder;
    }

    public String getKommentar() {
        return kommentar;
    }


}
