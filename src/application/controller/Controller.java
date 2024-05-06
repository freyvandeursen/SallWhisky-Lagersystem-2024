package application.controller;

import application.model.Destillat;
import application.model.Fad;
import application.model.Maltbatch;

import java.time.LocalDate;

public class Controller {

    public static Destillat opretDestillat(LocalDate startDato, LocalDate slutDato, double mængde, double alkoholprocent, String medarbejder) {
        Destillat destillat = new Destillat(startDato, slutDato, mængde, alkoholprocent, medarbejder);
        return destillat;
    }

    public static Fad opretFad(int fadnr, String leverandør, String oprindelsesland, String fadtype, double størrelse) {
        Fad fad = new Fad(fadnr, leverandør, oprindelsesland, fadtype, størrelse);
        return fad;
    }

    public static Maltbatch opret(String kornsort, String mark, int batchNummer) {
        Maltbatch maltbatch = new Maltbatch(kornsort, mark, batchNummer);
        return maltbatch;
    }

}
