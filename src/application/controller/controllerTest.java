package application.controller;

import application.model.*;

import java.time.LocalDate;

import static application.controller.Controller.*;

public class controllerTest {

    public static void main(String[] args) {

        Medarbejder med1 = opretMedarbejder("Snyder");
        Medarbejder med2 = opretMedarbejder("Snæver");
        Medarbejder med3 = opretMedarbejder("Sniper");

        Maltbatch mb1 = opretMaltbatch("Byg", "Lars mark no.2", 1);
        Maltbatch mb2 = opretMaltbatch("Byg", "Lars mark no.2", 5);
        Maltbatch mb3 = opretMaltbatch("Strå", "Lars mark no.5", 2);

        Destillat destillat1 = opretDestillat(LocalDate.of(2024, 5, 5), LocalDate.of(2024, 6, 6), 200, 79, med1, mb1);
        Destillat destillat2 = opretDestillat(LocalDate.of(2020, 4, 7), LocalDate.of(2020, 4, 8), 150, 70, med2, mb2);
        Destillat destillat3 = opretDestillat(LocalDate.of(2024, 3, 2), LocalDate.of(2024, 3, 7), 175, 60, med3, mb3);
        Destillat destillat4 = opretDestillat(LocalDate.of(2024, 3, 2), LocalDate.of(2024, 3, 7), 30, 52, med3, mb3);

        setRygemateriale(destillat3, "Halm");
        setKommentar(destillat1, "Se! En kommentar på destillat 1");

        Fad fad1 = opretFad("Fadpusher Javier", "Spanien", "Cherri", 30);
        Fad fad2 = opretFad("Fadpusher Javier", "Spanien", "Cherri", 50);
        Fad fad3 = opretFad("Tony Soprano", "Italien", "Bourbon", 30);


        //how-do?
        Påfyldning påfyldning = opretPåfyldning(fad1, med1);
        opretDestillatAndel(fad1, destillat1, 5, påfyldning);
        opretDestillatAndel(fad1, destillat1, 5, påfyldning);
        opretDestillatAndel(fad1, destillat1, 5, påfyldning);


        System.out.println("Påfyldningens andele " + påfyldning.getDestillatAndele());
        System.out.println("Destillatets andele " + destillat1.getDestillatAndele());
        påfyldning.setDato(LocalDate.of(2020, 10, 1));
        afslutPåfyldning(påfyldning, " ", med1, fad1);

        System.out.println("Mængde på fad1 " + fad1.nuværendeVæskePåFad().getMængde());

        FærdigProdukt færdigProdukt = opretFærdigProdukt();
        opretAftapning(fad1.nuværendeVæskePåFad(), 15, færdigProdukt);
        fad1.nuværendeVæskePåFad().getMængde();
        opretAftapning(fad1.nuværendeVæskePåFad(), 5, færdigProdukt);

        færdiggørFærdigProdukt(0, "Muld", 61.3, færdigProdukt);

        System.out.println(færdigProdukt);

        WhiskyHistorikGenerator whiskyHistorikGenerator = new WhiskyHistorikGenerator();

        whiskyHistorikGenerator.genererWhiskyHistorik(færdigProdukt);

//        System.out.println(whiskyHistorikGenerator.genererWhiskyHistorik(færdigProdukt));



    }
}
