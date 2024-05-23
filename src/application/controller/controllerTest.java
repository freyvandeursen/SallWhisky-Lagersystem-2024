package application.controller;

import application.model.*;

import java.time.LocalDate;

import static application.controller.Controller.*;

public class controllerTest {

    public static void main(String[] args) {

        FærdigProduktController færdigProduktController = new FærdigProduktController();


        Medarbejder med1 = opretMedarbejder("Snyder");
        Medarbejder med2 = opretMedarbejder("Snæver");
        Medarbejder med3 = opretMedarbejder("Sniper");

        Korn korn = opretKorn("Vårbyg");

        Mark mark1 = opretMark("Kvolbæk", "Lars");
        Mark mark2 = opretMark("Stadsgaard", "Lars");

        Maltbatch mb1 = opretMaltbatch(korn, mark1);
        Maltbatch mb2 = opretMaltbatch(korn, mark2);
        Maltbatch mb3 = opretMaltbatch(korn, mark2);

        Destillat destillat1 = opretDestillat(LocalDate.of(2024, 5, 5), LocalDate.of(2024, 6, 6), 200, 79, med1, mb1);
        Destillat destillat2 = opretDestillat(LocalDate.of(2020, 4, 7), LocalDate.of(2020, 4, 8), 150, 70, med2, mb2);
        Destillat destillat3 = opretDestillat(LocalDate.of(2024, 3, 2), LocalDate.of(2024, 3, 7), 175, 60, med3, mb1);
        Destillat destillat4 = opretDestillat(LocalDate.of(2024, 3, 2), LocalDate.of(2024, 3, 7), 30, 52, med3, mb3);

        setRygemateriale(destillat3, opretRygematriale("Tørv", "Moseby"));
        setKommentar(destillat1, "Se! En kommentar på destillat 1");

        Fad fad1 = opretFad("Fadpusher Javier", "Spanien", "Sherry", 30);
        Fad fad2 = opretFad("Fadpusher Javier", "Spanien", "Sherry", 50);
        Fad fad3 = opretFad("Tony Soprano", "Italien", "Bourbon", 30);

        //how-do?
        Påfyldning påfyldning = opretPåfyldning(fad1, med1);
        opretDestillatAndel(fad1, destillat2, 15, påfyldning);
        opretDestillatAndel(fad1, destillat3, 15, påfyldning);

        påfyldning.setDato(LocalDate.of(2020, 10, 1));
        afslutPåfyldning(påfyldning, " ", med1, fad1);


        FærdigProdukt færdigProdukt = færdigProduktController.opretFærdigProdukt();
        færdigProduktController.opretAftapning(fad1.nuværendeVæskePåFad(), 15, færdigProdukt);
        færdigProduktController.opretAftapning(fad1.nuværendeVæskePåFad(), 15, færdigProdukt);

        færdigProduktController.færdiggørFærdigProdukt(færdigProdukt,"Muld", "2");

//        for (int i = 0; i < 100; i++) {
//            færdigProdukt.opretFlaske(0.7);
//        }

        WhiskyHistorikGenerator whiskyHistorikGenerator = new WhiskyHistorikGenerator(færdigProdukt);

        System.out.println("Whisky historik:");
        System.out.println(whiskyHistorikGenerator.genererWhiskyHistorik());


    }
}
