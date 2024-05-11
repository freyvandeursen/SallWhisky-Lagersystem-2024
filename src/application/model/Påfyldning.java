package application.model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.util.ArrayList;
import java.util.Iterator;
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

    public void removeDestillatAndel(DestillatAndel destillatAndel) {
        Iterator<DestillatAndel> iterator = destillatAndele.iterator();
        while (iterator.hasNext()) {
            DestillatAndel andel = iterator.next();
            if (andel.equals(destillatAndel)) {
                iterator.remove();
            }
        }
    }

    public double mængdePåfyldt() {
        double mængdePåfyldt = 0;
        for (DestillatAndel destillatAndel : destillatAndele) {
            mængdePåfyldt += destillatAndel.getMængde();
        }
        return mængdePåfyldt;
    }

    public void tilføjKommentar(String kommentar, Medarbejder medarbejder) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        this.kommentar = this.kommentar  + "\n" +
                "Påfyldning Oprettet kl: " + LocalTime.now().format(dateTimeFormatter) + " d. " + this.dato.toString() +
                " Påfylder: " + medarbejder.getNavn() + "\n" +
                kommentar + "\n";
    }

    public List<DestillatAndel> getDestillatAndele() {
        return new ArrayList<>(destillatAndele);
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
