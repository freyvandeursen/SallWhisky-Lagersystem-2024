package application.controller;

import application.model.Destillat;
import application.model.Fad;
import application.model.Maltbatch;
import application.model.Medarbejder;
import storage.Storage;

import java.time.LocalDate;

public class Controller {

//    public static Destillat opretDestillat(LocalDate startDato, LocalDate slutDato, double mængde, double alkoholprocent, Medarbejder medarbejder, Maltbatch maltbatch) {
//        Destillat destillat = new Destillat(startDato, slutDato, mængde, alkoholprocent, medarbejder, maltbatch);
//        Storage.addDestillat(destillat);
//        return destillat;
//    }


    public static Destillat opretDestillat(LocalDate startDato, LocalDate slutDato, double mængde, double alkoholprocent, String medarbejder) {
        Destillat destillat = new Destillat(startDato, slutDato, mængde, alkoholprocent, medarbejder);
        Storage.addDestillat(destillat);
        return destillat;
    }

    public static Fad opretFad(String leverandør, String oprindelsesland, String fadtype, double størrelse) {
        Fad fad = new Fad(leverandør, oprindelsesland, fadtype, størrelse);
        Storage.addFad(fad);
        return fad;
    }

    public static Maltbatch opretMaltbatch(String kornsort, String mark, int batchNummer) {
        Maltbatch maltbatch = new Maltbatch(kornsort, mark);
        Storage.addMaltbatch(maltbatch);
        return maltbatch;
    }

    public static void setRygemateriale(Destillat destillat, String rygemateriale) {
        destillat.setRygemateriale(rygemateriale);
    }

    public static void setKommentar(Destillat destillat, String kommentar) {
        destillat.setKommentar(kommentar);
    }

    public static void setMaltbatchPaaDestillat(Destillat destillat, Maltbatch maltbatch) {
        destillat.setMaltbatch(maltbatch);
    }


}
