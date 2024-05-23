package application.controller;

import application.model.*;
import storage.Storage;

import java.time.LocalDate;
import java.util.List;

public class DestillatController {

    public Destillat opretDestillat(LocalDate startDato, LocalDate slutDato, double mængde, double alkoholprocent, Medarbejder medarbejder, Maltbatch maltbatch) {
        Destillat destillat = new Destillat(startDato, slutDato, mængde, alkoholprocent, medarbejder, maltbatch);
        Storage.addDestillat(destillat);
        return destillat;
    }

    public void setKommentar(Destillat destillat, String kommentar) {
        destillat.setKommentar(kommentar);
    }

    public RygeMatriale opretRygematriale(String type, String oprindelse) {
        RygeMatriale rygeMatriale = new RygeMatriale(type, oprindelse);
        Storage.addRygeMatriale(rygeMatriale);
        return rygeMatriale;
    }

    public void setRygemateriale(Destillat destillat, RygeMatriale rygemateriale) {
        destillat.setRygemateriale(rygemateriale);
    }


    public Maltbatch opretMaltbatch(Korn korn, Mark mark) {
        Maltbatch maltbatch = new Maltbatch(korn, mark);
        Storage.addMaltbatch(maltbatch);
        return maltbatch;
    }

    public Korn opretKorn(String type) {
        Korn korn = new Korn(type);
        return korn;
    }

    public Mark opretMark(String lokation, String dyrker) {
        Mark mark = new Mark(lokation, dyrker);
        return mark;
    }


    public List<Destillat> getDestillater() {
        return Storage.getDestillater();
    }

    public List<Maltbatch> getMaltbatches() {
        return Storage.getMaltbatches();
    }

    public List<Korn> getKorntyper() {
        return Storage.getKorntyper();
    }

    public List<Mark> getMarker() {
        return Storage.getMarker();
    }

    public List<RygeMatriale> getRygematrialer() {
        return Storage.getRygematrialer();
    }

}
