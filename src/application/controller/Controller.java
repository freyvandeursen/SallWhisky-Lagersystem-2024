package application.controller;

import application.model.*;
import storage.Storage;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Controller {

    public static Destillat opretDestillat(LocalDate startDato, LocalDate slutDato, double mængde, double alkoholprocent, Medarbejder medarbejder, Maltbatch maltbatch) {
        Destillat destillat = new Destillat(startDato, slutDato, mængde, alkoholprocent, medarbejder, maltbatch);
        Storage.addDestillat(destillat);
        return destillat;
    }

    public static void setRygemateriale(Destillat destillat, String rygemateriale) {
        destillat.setRygemateriale(rygemateriale);
    }

    public static void setKommentar(Destillat destillat, String kommentar) {
        destillat.setKommentar(kommentar);
    }

    public static Fad opretFad(String leverandør, String oprindelsesland, String fadtype, double størrelse) {
        Fad fad = new Fad(leverandør, oprindelsesland, fadtype, størrelse);
        Storage.addFad(fad);
        return fad;
    }

    public static Påfyldning opretPåfyldning(Fad fad, Medarbejder medarbejder) {
       return fad.opretPåfyldning(medarbejder);
    }

    public static void SetVæskePåFad(Fad fad, VæskePåFad væskePåFad) {
        fad.setVæskePåFad(væskePåFad);
    }

    public static VæskePåFad opretVæskePåFad() {
        return new VæskePåFad();
    }

    public static DestillatAndel opretDestillatAndel(Fad fad, Destillat destillat, double mængde, Påfyldning påfyldning) {
        if (mængde > fad.pladsTilbage()) {
            throw new IllegalArgumentException("Der er ikke plads til den mængde på fadet");
        }
        return destillat.opretDestillatAndel(mængde, påfyldning);
    }

    public static void afslutPåfyldning(Påfyldning påfyldning, String kommentar, Medarbejder medarbejder, Fad fad) {

        if (!påfyldning.getDestillatAndele().isEmpty()) {
            påfyldning.tilføjKommentar(kommentar, medarbejder);

            VæskePåFad væskePåFad = fad.getVæskePåFad();

            if (væskePåFad == null) {
                væskePåFad = opretVæskePåFad();
                væskePåFad.addFad(fad);
            }

            væskePåFad.addPåfyldning(påfyldning);

            System.out.println("VæskePåFad påfyldninger: " + væskePåFad.getPåfyldninger());
        } else {
            fad.removePåfyldning(påfyldning);
        }

        System.out.println("fad påfyldninger: " + fad.getPåfyldninger());
    }

    public static void removeDestillatAndel(Påfyldning påfyldning, DestillatAndel destillatAndel) {
        påfyldning.removeDestillatAndel(destillatAndel);
        Destillat destillat = destillatAndel.getDestillat();
        destillat.removeDestillatAndel(destillatAndel);
    }

    // TODO: 16/05/2024 Skal muligvis skiftes ud / udvides
    public static void anullerPåfyldning(Fad fad) {
        fad.anullerPåfyldning();
    }

    public static Maltbatch opretMaltbatch(String kornsort, String mark, int batchNummer) {
        Maltbatch maltbatch = new Maltbatch(kornsort, mark);
        Storage.addMaltbatch(maltbatch);
        return maltbatch;
    }

    public static Medarbejder opretMedarbejder(String navn) {
        Medarbejder medarbejder = new Medarbejder(navn);
        Storage.addMedarbejder(medarbejder);
        return medarbejder;
    }

    public static void initStorage() {
        Medarbejder med1 = opretMedarbejder("Snyder");
        Medarbejder med2 = opretMedarbejder("Snæver");
        Medarbejder med3 = opretMedarbejder("Sniper");

        Maltbatch mb1 = opretMaltbatch("Byg", "Lars mark no.2", 1);
        Maltbatch mb2 = opretMaltbatch("Byg", "Lars mark no.2", 5);
        Maltbatch mb3 = opretMaltbatch("Strå", "Lars mark no.5", 2);

        Destillat destillat1 = opretDestillat(LocalDate.of(2024, 5, 5), LocalDate.of(2024, 6, 6), 200, 79, med1, mb1);
        Destillat destillat2 = opretDestillat(LocalDate.of(2024, 4, 7), LocalDate.of(2024, 4, 8), 150, 70, med2, mb2);
        Destillat destillat3 = opretDestillat(LocalDate.of(2024, 3, 2), LocalDate.of(2024, 3, 7), 175, 60, med3, mb3);

        setRygemateriale(destillat3, "Halm");
        setKommentar(destillat1, "Se! En kommentar på destillat 1");

        opretFad("Fadpusher Javier", "Spanien", "Cherri", 30);
        opretFad("Fadpusher Javier", "Spanien", "Cherri", 50);
        opretFad("Tony Soprano", "Italien", "Bourbon", 30);
    }

    public static List<Destillat> ikkeFordelteDestillater() {
        List<Destillat> ikkeFordelteDestillater = new ArrayList<>();
        for (Destillat destillat : Storage.getDestillater()) {
            if (!destillat.erFordelt()) {
                ikkeFordelteDestillater.add(destillat);
            }
        }
        return ikkeFordelteDestillater;
    }

    public static List<Fad> ikkeFyldteFade() {
        List<Fad> ikkeFyldteFade = new ArrayList<>();
        for (Fad fad : Storage.getFade()) {
            if (fad.erLedig()) {
                ikkeFyldteFade.add(fad);
            }
        }
        return ikkeFyldteFade;
    }

    public static List<DestillatAndel> dagensPåfyldninger(Fad fad) {
        List<DestillatAndel> destillatAndele = new ArrayList<>();
        Påfyldning påfyldning = fad.dagensPåfyldning();
        if (påfyldning != null) {
            destillatAndele.addAll(påfyldning.getDestillatAndele());
        }
        return destillatAndele;
    }

    public static List<Destillat> getDestillater() {
        return Storage.getDestillater();
    }

    public static List<Fad> getFade() {
        return Storage.getFade();
    }

    public static List<Medarbejder> getMedarbejdere() {
        return Storage.getMedarbejdere();
    }

    public static List<Maltbatch> getMaltbatches() {
        return Storage.getMaltbatches();
    }
}
