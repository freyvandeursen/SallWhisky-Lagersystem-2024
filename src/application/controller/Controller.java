package application.controller;

import application.model.*;
import storage.Storage;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Controller {

    public static Destillat opretDestillat(LocalDate startDato, LocalDate slutDato, double mængde, double alkoholprocent, Medarbejder medarbejder, Maltbatch maltbatch) {
        Destillat destillat = new Destillat(startDato, slutDato, mængde, alkoholprocent, medarbejder, maltbatch);
        Storage.addDestillat(destillat);
        return destillat;
    }

    public static RygeMatriale opretRygematriale(String type, String oprindelse) {
        RygeMatriale rygeMatriale = new RygeMatriale(type, oprindelse);
        Storage.addRygeMatriale(rygeMatriale);
        return rygeMatriale;
    }

    public static void setRygemateriale(Destillat destillat, RygeMatriale rygemateriale) {
        destillat.setRygemateriale(rygemateriale);
    }

    public static void setKommentar(Destillat destillat, String kommentar) {
        destillat.setKommentar(kommentar);
    }

    public static Fad opretFad(String leverandør, String oprindelsesland, String fadtype, double størrelse) {
        Fad fad = new Fad(leverandør, oprindelsesland, fadtype, størrelse);
        fad.opretVæskePåFad();
        Storage.addFad(fad);
        return fad;
    }

    public static Påfyldning opretPåfyldning(Fad fad, Medarbejder medarbejder) {
        Påfyldning påfyldning = fad.nuværendeVæskePåFad().opretPåfyldning(medarbejder);
        return påfyldning;
    }

    public static DestillatAndel opretDestillatAndel(Fad fad, Destillat destillat, double mængde, Påfyldning påfyldning) throws IllegalArgumentException {
        if ((mængde > fad.pladsTilbage() - påfyldning.mængdePåfyldt()) || mængde > destillat.mængdeTilbage()) {
            throw new IllegalArgumentException("Der er ikke plads til den mængde på fadet");
        }
        DestillatAndel destillatAndel = destillat.opretDestillatAndel(mængde, påfyldning);
        return destillatAndel;
    }

    public static void afslutPåfyldning(Påfyldning påfyldning, String kommentar, Medarbejder medarbejder, Fad fad) {
        VæskePåFad væskePåFad = fad.nuværendeVæskePåFad();

        if (væskePåFad.isTom()) {
            væskePåFad = fad.opretVæskePåFad();
        }

        if (!påfyldning.erTom()) {

            // TODO: 16/05/2024 Medarbejder bør muligvis ikke sendes med her
            påfyldning.tilføjKommentar(kommentar, medarbejder);
            væskePåFad.addPåfyldning(påfyldning);
        } else {
            væskePåFad.removePåfyldning(påfyldning);
        }
    }


    public static void annullerPåfyldning(List<DestillatAndel> destillatAndele) {
        for (DestillatAndel destillatAndel : destillatAndele) {
            Destillat destillat = destillatAndel.getDestillat();
            destillat.removeDestillatAndel(destillatAndel);
        }
    }

    public static ArrayList<VæskePåFad> getVæskerSomErWhisky() {
        ArrayList<VæskePåFad> væskerPåfadMedWhisky = new ArrayList<>();
        for (Fad fad : Storage.getFade()) {
            if (!fad.getVæskerPåFad().isEmpty()) {
                for (VæskePåFad væskePåFad : fad.getVæskerPåFad()) {
                    if (væskePåFad.erWhisky()) {
                        væskerPåfadMedWhisky.add(væskePåFad);
                    }
                }
            }
        }
        return væskerPåfadMedWhisky;
    }

    public static Aftapning opretAftapning(VæskePåFad væskePåFad, double mængde, FærdigProdukt færdigProdukt) {
        if (mængde > væskePåFad.getMængde()) {
            throw new IllegalArgumentException("Angivet mængde overskrider fadmængden");
        } else {
            Aftapning aftapning = færdigProdukt.opretAftapning(væskePåFad, mængde);
            return aftapning;
        }
    }

    public static void fortrydAftapning(FærdigProdukt færdigProdukt, Aftapning aftapning) {
        færdigProdukt.removeAftapning(aftapning);
        VæskePåFad væskePåFad = aftapning.getVæskePåFad();
        væskePåFad.removeAftapning(aftapning);
    }

    public static FærdigProdukt opretFærdigProdukt() {
        FærdigProdukt færdigProdukt = new FærdigProdukt();
        Storage.addFærdigProdukt(færdigProdukt);
        return færdigProdukt;
    }

    public static void removeDestillatAndel(Påfyldning påfyldning, DestillatAndel destillatAndel) {
        påfyldning.removeDestillatAndel(destillatAndel);
        Destillat destillat = destillatAndel.getDestillat();
        destillat.removeDestillatAndel(destillatAndel);
    }

    public static Maltbatch opretMaltbatch(Korn korn, Mark mark) {
        Maltbatch maltbatch = new Maltbatch(korn, mark);
        Storage.addMaltbatch(maltbatch);
        return maltbatch;
    }

    public static Korn opretKorn(String type) {
        Korn korn = new Korn(type);
        return korn;
    }

    public static Mark opretMark(String lokation, String dyrker) {
        Mark mark = new Mark(lokation, dyrker);
        return mark;
    }

    public static Medarbejder opretMedarbejder(String navn) {
        Medarbejder medarbejder = new Medarbejder(navn);
        Storage.addMedarbejder(medarbejder);
        return medarbejder;
    }


    public static FærdigProdukt færdiggørFærdigProdukt(double vandmængde, String navn, double abv, FærdigProdukt færdigProdukt) {
        færdigProdukt.setVandMængde(vandmængde);
//        færdigProdukt.setAbv(abv);
        færdigProdukt.setNavn(navn);
        return færdigProdukt;
    }

    public static Lager opretLager(String lokation) {
        Lager lager = new Lager(lokation);
        Storage.addLager(lager);
        return lager;
    }

    public static Reol opretReol(Lager lager, int højde, int bredde) {
        Reol reol = lager.createAndAddReol(højde, bredde);
        return reol;
    }

    public static void addFadTilPlads(Reol reol, int række, int plads, Fad fad) {
        if (række > reol.getLængde() || plads > reol.getHøjde()) {
            throw new IndexOutOfBoundsException("Række eller reol out of bounds");
        } else
            reol.getPlads(række, plads).addFadTilPlads(fad);
    }

    public static void initStorage() {
        Medarbejder med1 = opretMedarbejder("Snyder");
        Medarbejder med2 = opretMedarbejder("Snæver");
        Medarbejder med3 = opretMedarbejder("Sniper");

        Korn korn = opretKorn("evergreen vårbyg");

        Mark mark1 = opretMark("Kvolbæk", "Lars");
        Mark mark2 = opretMark("Stadsgaard", "Lars");

        Maltbatch mb1 = opretMaltbatch(korn, mark1);
        Maltbatch mb2 = opretMaltbatch(korn, mark2);
        Maltbatch mb3 = opretMaltbatch(korn, mark2);

        Destillat destillat1 = opretDestillat(LocalDate.of(2024, 5, 5), LocalDate.of(2024, 6, 6), 200, 63, med1, mb1);
        Destillat destillat2 = opretDestillat(LocalDate.of(2020, 4, 7), LocalDate.of(2020, 4, 8), 150, 70, med2, mb2);
        Destillat destillat3 = opretDestillat(LocalDate.of(2024, 3, 2), LocalDate.of(2024, 3, 7), 175, 60, med3, mb3);
        Destillat destillat4 = opretDestillat(LocalDate.of(2024, 3, 2), LocalDate.of(2024, 3, 7), 30, 52, med3, mb3);

        setRygemateriale(destillat3, opretRygematriale("Tørv", "Moselauget i Moseby"));
        setKommentar(destillat1, "Se! En kommentar på destillat 1");

        Fad fad1 = opretFad("Fadpusher Javier", "Spanien", "Sherry", 125);
        Fad fad2 = opretFad("Fadpusher Javier", "Spanien", "Sherry", 50);
        Fad fad3 = opretFad("Tony Soprano", "Italien", "Bourbon", 30);

        Lager lager1 = opretLager("Hos Lars");
        Lager lager2 = opretLager("Hos Peter");

        Reol reol1 = lager1.createAndAddReol(3, 8);
        Reol reol2 = lager2.createAndAddReol(3, 12);

        fad1.addFadTilPlads(1, 1, reol1, fad1);
        fad2.addFadTilPlads(2, 2, reol2, fad2);

        System.out.println(lager1.getLokation());
        System.out.println(reol1.getLager().getLokation());
        System.out.println(lager1.getReoler().get(0).getReolID());
        System.out.println(lager2.getReoler().get(0).getReolID());



        //how-do?
        Påfyldning påfyldning1 = opretPåfyldning(fad1, med1);
        opretDestillatAndel(fad1, destillat1, 50, påfyldning1);
        påfyldning1.setDato(LocalDate.of(2020, 10, 1));
        afslutPåfyldning(påfyldning1, "Yes", med1, fad1);

        Påfyldning påfyldning2 = opretPåfyldning(fad1, med1);
        opretDestillatAndel(fad1, destillat2, 50, påfyldning2);
        opretDestillatAndel(fad1, destillat3, 25, påfyldning2);
        påfyldning2.setDato(LocalDate.of(2020, 10, 2));
        afslutPåfyldning(påfyldning2, "Yes", med1, fad1);


        FærdigProduktController færdigProduktController = new FærdigProduktController();

        FærdigProdukt færdigProdukt = færdigProduktController.opretFærdigProdukt();
        færdigProduktController.opretAftapning(fad1.nuværendeVæskePåFad(), 50, færdigProdukt);
        færdigProduktController.setVandMængde(færdigProdukt, 10);
        færdigProduktController.færdiggørFærdigProdukt(færdigProdukt, "Tørv", "2.1");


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

    public static List<FærdigProdukt> getFærdigeProdukter() {
        return Storage.getFærdigeProdukter();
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

    public static List<RygeMatriale> getRygematrialer() {
        return Storage.getRygematrialer();
    }
    public static List<String> getFadtyper() {
        ArrayList<String> fadtyper = new ArrayList<>();
        for (Fad fad : Storage.getFade()) {
            if (!fadtyper.contains(fad.getFadtype()))
                fadtyper.add(fad.getFadtype());
        }
        return fadtyper;
    }

    public static List<Fad> findFade(Boolean erLedig, String fadtype, Lager lager) {
        return Storage.getFade().stream()
                .filter(fad -> fad != null)
                .filter(fad -> fadtype == null || (fad.getFadtype() != null && fad.getFadtype().equals(fadtype)))
                .filter(fad -> {
                    if (lager == null) {
                        return true;
                    }
                    if (fad.getPlads() == null || fad.getPlads().getReol() == null) {
                        return false;
                    }
                    return fad.getPlads().getReol().getLager() != null && fad.getPlads().getReol().getLager().equals(lager);
                })
                .filter(fad -> (erLedig == false || fad.erLedig() == erLedig))
                .collect(Collectors.toList());
    }



}
