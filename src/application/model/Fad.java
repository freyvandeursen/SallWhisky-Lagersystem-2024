package application.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class Fad {
    private final List<Påfyldning> påfyldninger = new ArrayList<>();
    private static int fadnr = 0;
    private String leverandør;
    private String oprindelsesland;
    private String fadtype;
    private double størrelse;

    public Fad(String leverandør, String oprindelsesland, String fadtype, double størrelse) {
        this.fadnr = ++fadnr;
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

    public void tilføjKommentarTilPåfyldning(String kommentar) {
        Påfyldning påfyldning = dagensPåfyldning();

        if (påfyldning != null) {
            påfyldning.tilføjKommentar(kommentar);
        }
    }

    public boolean erLedig() {
        return !(størrelse == pladsTilbage());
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

    //@todo: Check ledige fade og kast dem tilbage som liste.


}
