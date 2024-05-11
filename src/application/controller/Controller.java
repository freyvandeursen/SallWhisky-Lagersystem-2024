package application.controller;

import application.model.Destillat;
import application.model.Fad;
import application.model.Maltbatch;
import application.model.Medarbejder;
import storage.Storage;

import java.time.LocalDate;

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

        Destillat destillat1 = opretDestillat(LocalDate.of(2024, 5, 5), LocalDate.of(2024, 6, 6), 200, 79,med1, mb1);
        Destillat destillat2 = opretDestillat(LocalDate.of(2024, 4, 7), LocalDate.of(2024, 4, 8), 150, 70, med2, mb2);
        Destillat destillat3 = opretDestillat(LocalDate.of(2024, 3, 2), LocalDate.of(2024, 3, 7), 175, 60, med3, mb3);

        setRygemateriale(destillat3, "Halm");
        setKommentar(destillat1, "Se! En kommentar på destillat 1");

        opretFad("Fadpusher Javier", "Spanien", "Cherri", 30);
        opretFad("Fadpusher Javier", "Spanien", "Cherri", 50);
        opretFad("Tony Soprano", "Italien", "Bourbon", 30);
    }


}
