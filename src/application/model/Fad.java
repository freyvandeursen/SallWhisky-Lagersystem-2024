package application.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Fad {
    private final List<Påfyldning> påfyldninger = new ArrayList<>();
    private static int fadnrCounter = 0;
    private int fadnr;
    private String leverandør;
    private String oprindelsesland;
    private String fadtype;
    private double størrelse;

    public Fad(String leverandør, String oprindelsesland, String fadtype, double størrelse) {
        this.fadnr = ++fadnrCounter;
        this.leverandør = leverandør;
        this.oprindelsesland = oprindelsesland;
        this.fadtype = fadtype;
        this.størrelse = størrelse;
    }

    public Påfyldning opretPåfyldning(Medarbejder medarbejder) {
        Påfyldning påfyldning = new Påfyldning(this, medarbejder);
        påfyldninger.add(påfyldning);
        return påfyldning;
    }

    public void removePåfyldning(Påfyldning påfyldning) {
        if (påfyldninger.contains(påfyldning)) {
            påfyldninger.remove(påfyldning);
        }
    }

    public void fjernDestillatAndelFraPåfyldning(DestillatAndel destillatAndel) {
        Påfyldning påfyldning = dagensPåfyldning();
        påfyldning.removeDestillatAndel(destillatAndel);

        if (påfyldning.getDestillatAndele().isEmpty()) {
            removePåfyldning(påfyldning);
        }
    }

    public void anullerPåfyldning() {
        Påfyldning dagensPåfyldning = dagensPåfyldning();
        if (dagensPåfyldning != null) {
            for (Påfyldning påfyldning : påfyldninger) {
                for (DestillatAndel destillatAndel : påfyldning.getDestillatAndele()) {
                    destillatAndel.getDestillat().removeDestillatAndel(destillatAndel);
                    påfyldning.removeDestillatAndel(destillatAndel);
                }
            }
        }
    }

    public double pladsTilbage() {
        double pladsTilbage = størrelse;
        for (Påfyldning påfyldning : påfyldninger) {
            pladsTilbage -= påfyldning.mængdePåfyldt();
        }
        return pladsTilbage;
    }

    public Påfyldning sidstePåfyldning() {
        return påfyldninger.getLast();
    }

    public Påfyldning dagensPåfyldning() {
        if (!påfyldninger.isEmpty()) {
            Påfyldning last = påfyldninger.getLast();
            if (last.getDato().equals(LocalDate.now())) {
                return last;
            } else {
                return null;
            }
        } else {
            return null;
        }
    }

    public void tilføjKommentarTilPåfyldning(String kommentar, Medarbejder medarbejder) {
        Påfyldning påfyldning = dagensPåfyldning();
        if (påfyldning != null) {
            påfyldning.tilføjKommentar(kommentar, medarbejder);
        }
    }


    public boolean erLedig() {
        return pladsTilbage() > 0;
    }

    public List<Påfyldning> getPåfyldninger() {
        return påfyldninger;
    }

    public int getFadnr() {
        return fadnr;
    }

    public String getLeverandør() {
        return leverandør;
    }

    public String getOprindelsesland() {
        return oprindelsesland;
    }

    public String getFadtype() {
        return fadtype;
    }

    public double getStørrelse() {
        return størrelse;
    }

    public boolean erWhisky(){
        if (!erLedig()) {
            if (påfyldninger.getLast().getDato().plusYears(3).isAfter(LocalDate.now())) {
                return true;
            }
        } return false;
    }
}
