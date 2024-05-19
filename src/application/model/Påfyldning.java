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
    private final Set<Destillat> destillatBlandning = new HashSet<>();
    private Fad fad;
    private VæskePåFad væskePåFad;
    private Medarbejder medarbejder;
    private String kommentar = "";
    private LocalDate dato = LocalDate.now();

    public Påfyldning(Fad fad, Medarbejder medarbejder, VæskePåFad væskePåFad) {
        this.fad = fad;
        this.medarbejder = medarbejder;
        medarbejder.addPåfyldning(this);
    }

    public void addDestillatAndel(DestillatAndel nyAndel) {
        boolean found = false;
        int i = 0;
        while(!found && i < destillatAndele.size()) {
            DestillatAndel andel = destillatAndele.get(i);
            if (andel.getDestillat().equals(nyAndel.getDestillat())) {
                andel.tilføjMængde(nyAndel.getMængde());
                found = true;
            }
            i++;
        }

        if (!found) {
            destillatAndele.add(nyAndel);
            destillatBlandning.add(nyAndel.getDestillat());
        }
    }

//    public void addDestillatAndel(DestillatAndel destillatAndel) {
//        if (!destillatAndele.contains(destillatAndel)) {
//            destillatAndele.add(destillatAndel);
//        }
//    }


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

    public void tilføjKommentar(String kommentar, Medarbejder medarbejder) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        if (!kommentar.isEmpty()) {
            this.kommentar = this.kommentar +
                    "Påfyldning Oprettet kl: " + LocalTime.now().format(dateTimeFormatter) + " d. " + this.dato.toString() +
                    " Påfylder: " + medarbejder.getNavn() + "\n" +
                    kommentar + "\n";
        }
    }

    public String getVæskeBlandning() {
        String væskeBlandning = destillatAndele.getFirst().getDestillat().getNewMake();
        for (int i = 1; i < destillatAndele.size(); i++) {
            væskeBlandning += ", " + destillatAndele.get(i).getDestillat().getNewMake();
        }
        return væskeBlandning;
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

    public String getKommentar() {
        return kommentar;
    }

    public Fad getFad() {
        return fad;
    }

    public Set<Destillat> getDestillatBlandning() {
        return destillatBlandning;
    }
}
