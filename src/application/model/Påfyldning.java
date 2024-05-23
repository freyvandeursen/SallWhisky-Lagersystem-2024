package application.model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Påfyldning {
    private final List<DestillatAndel> destillatAndele = new ArrayList<>();
    private Fad fad;
    private VæskePåFad væskePåFad;
    private Medarbejder medarbejder;
    private String kommentar = "";
    private LocalDate dato = LocalDate.now();

    public Påfyldning(Fad fad, Medarbejder medarbejder, VæskePåFad væskePåFad) {
        this.fad = fad;
        this.medarbejder = medarbejder;
        this.væskePåFad = væskePåFad;
        medarbejder.addPåfyldning(this);
    }

    public void addDestillatAndel(DestillatAndel nyAndel) {
        boolean found = false;
        int i = 0;
        while (!found && i < destillatAndele.size()) {
            DestillatAndel andel = destillatAndele.get(i);
            if (andel.getDestillat().equals(nyAndel.getDestillat())) {
                andel.tilføjMængde(nyAndel.getMængde());
                found = true;
            }
            i++;
        }

        if (!found) {
            destillatAndele.add(nyAndel);
        }
    }

    public void removeDestillatAndel(DestillatAndel destillatAndel) {
        if (destillatAndele.contains(destillatAndel)) {
            destillatAndele.remove(destillatAndel);
        }
    }

    public double mængdePåfyldt() {
        double mængdePåfyldt = 0;
        for (DestillatAndel destillatAndel : destillatAndele) {
            mængdePåfyldt += destillatAndel.getMængde();
        }
        return mængdePåfyldt;
    }

    public double abv() {
        double alkoholMængde = 0;
        double samletMængde = 0;
        for (DestillatAndel destillatAndel : destillatAndele) {
            double mængde = destillatAndel.getMængde();
            alkoholMængde += (destillatAndel.abv() * mængde);
            samletMængde += mængde;
        }
        return alkoholMængde / samletMængde;
    }

    // sum(p * v) / sum(v)

    public void tilføjKommentar(String kommentar, Medarbejder medarbejder) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        this.kommentar = "Påfyldning Oprettet kl: " + LocalTime.now().format(dateTimeFormatter) + " \nd. " + this.dato.toString() +
                " \nPåfylder: " + medarbejder.getNavn() + "\n" +
                kommentar + "\n";
    }

    public boolean erTom() {
        return destillatAndele.isEmpty();
    }

    public List<DestillatAndel> getDestillatAndele() {
        return new ArrayList<>(destillatAndele);
    }

    public LocalDate getDato() {
        return dato;
    }

    public void setDato(LocalDate dato) {
        this.dato = dato;
    }

    public Medarbejder getMedarbejder() {
        return medarbejder;
    }

    public void setMedarbejder(Medarbejder medarbejder) {
        this.medarbejder = medarbejder;
    }

    public String getKommentar() {
        return kommentar;
    }

    public Fad getFad() {
        return fad;
    }

    public Set<Destillat> getDestillatBlandning() {
        Set<Destillat> destillater = new HashSet<>();
        destillatAndele.forEach(destillatAndel -> destillater.add(destillatAndel.getDestillat()));
        return destillater;
    }

    @Override
    public String toString() {
        return "" + dato;
    }

    public String infoString() {
        String desAndele = "";
        String temp = "";
        String lager = "";
        String reol = "";
        String plads = "";

        if (fad.getPlads() != null) {
            lager = "" + fad.getPlads().getReol().getLager().getLagerID() + ", Adresse: " + fad.getPlads().getReol().getLager().getLokation();
            reol = "" + fad.getPlads().getReol().getReolID();
            plads = "" + fad.getPlads().getRække() + ", " + fad.getPlads().getPladsNr();

        }
        for (DestillatAndel desAndel : destillatAndele) {
            temp = desAndele;
            desAndele = temp + desAndel.getDestillat().getNewMake() + ", Mængde: "
                    + desAndel.getMængde() + ", ABV: " + desAndel.getDestillat().getAlkoholprocent() + "\n";
        }

        return "Dato for påfyldning: " + dato + "\nDestillatandele: " + "\n" + desAndele + "Totalmængde: "
                + mængdePåfyldt() + ", ABV: " + abv() * 100 + "\n\nFad: " + fad.getFadnr() + "\nType: " + fad.getFadtype() +
                "\nStørrelse: " + fad.getStørrelse() + "\nLager: " + lager + "\nReol: " + reol + "\nPlads: " + plads
                + "\n\nKommentar: " + kommentar;

    }
}
