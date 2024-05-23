package storage;

import application.model.*;

import java.util.ArrayList;
import java.util.List;

public class Storage {
    private static final List<Destillat> destillater = new ArrayList<>();
    private static final List<RygeMatriale> rygematrialer = new ArrayList<>();
    private static final List<Fad> fade = new ArrayList<>();
    private static final List<Maltbatch> maltbatches = new ArrayList<>();
    private static final List<Korn> korntyper = new ArrayList<>();
    private static final List<Mark> marker = new ArrayList<>();
    private static final List<Medarbejder> medarbejdere = new ArrayList<>();
    private static final List<VæskePåFad> væskerPåFad = new ArrayList<>();
    private static final List<FærdigProdukt> færdigProdukter = new ArrayList<>();
    private static final List<Påfyldning> påfyldninger = new ArrayList<>();
    private static final List<Lager> lager = new ArrayList<>();

    public static List<Destillat> getDestillater() {
        return new ArrayList<Destillat>(destillater);
    }

    public static List<Fad> getFade() {
        return new ArrayList<Fad>(fade);
    }

    public static List<Lager> getLager(){return new ArrayList<Lager>(lager);}

    public static List<VæskePåFad> getVæskerPåFad() {
        return new ArrayList<VæskePåFad>(væskerPåFad);
    }

    public static List<Maltbatch> getMaltbatches() {
        return new ArrayList<Maltbatch>(maltbatches);
    }

    public static List<Korn> getKorntyper() {return new ArrayList<Korn>(korntyper);}

    public static List<Mark> getMarker() {return new ArrayList<Mark>(marker);}

    public static List<RygeMatriale> getRygematrialer() {
        return new ArrayList<RygeMatriale>(rygematrialer);
    }

    public static List<Medarbejder> getMedarbejdere() {
        return new ArrayList<Medarbejder>(medarbejdere);
    }

    public static List<FærdigProdukt> getFærdigeProdukter() {
        return new ArrayList<FærdigProdukt>(færdigProdukter);
    }

    public static List<Påfyldning> getPåfyldninger() {
        return new ArrayList<Påfyldning>(påfyldninger);
    }

    public static void addDestillat(Destillat destillat) {
        destillater.add(destillat);
    }

    public static void addFad(Fad fad) {
        fade.add(fad);
    }
    public static void addLager(Lager lager1){lager.add(lager1);}

    public static void addPåfyldning(Påfyldning påfyldning) {
        påfyldninger.add(påfyldning);
    }

    public static void addMedarbejder(Medarbejder medarbejder) {
        medarbejdere.add(medarbejder);
    }

    public static void addMaltbatch(Maltbatch maltbatch) {
        maltbatches.add(maltbatch);
    }

    public static void addKorn(Korn korn) {
            korntyper.add(korn);
    }

    public static void addMark(Mark mark) {marker.add(mark);}

    public static void addVæskePåFad(VæskePåFad væskePåFad) {
        væskerPåFad.add(væskePåFad);
    }

    public static void addFærdigProdukt(FærdigProdukt færdigProdukt) {
        færdigProdukter.add(færdigProdukt);
    }

    public static void addRygeMatriale(RygeMatriale rygeMatriale) {
        rygematrialer.add(rygeMatriale);
    }


}
