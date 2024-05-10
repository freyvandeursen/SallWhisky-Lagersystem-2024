package gui;
import application.controller.Controller;
import application.model.Destillat;
import application.model.Maltbatch;
import application.model.Medarbejder;
import javafx.application.Application;

import java.time.LocalDate;

public class App {
    public static void main(String[] args) {
        initStorage();
        Application.launch(Forside.class);
    }

    private static void initStorage() {
        Medarbejder med1 = Controller.opretMedarbejder("Snyder");
        Medarbejder med2 = Controller.opretMedarbejder("Snæver");
        Medarbejder med3 = Controller.opretMedarbejder("Sniper");

        Destillat destillat1 = Controller.opretDestillat(LocalDate.of(2024, 5, 5), LocalDate.of(2024, 6, 6), 200, 79,med1);
        Destillat destillat2 = Controller.opretDestillat(LocalDate.of(2024, 4, 7), LocalDate.of(2024, 4, 8), 150, 70, med2);
        Destillat destillat3 = Controller.opretDestillat(LocalDate.of(2024, 3, 2), LocalDate.of(2024, 3, 7), 175, 60, med3);

        Maltbatch mb1 = Controller.opretMaltbatch("Byg", "Lars mark no.2", 1);
        Maltbatch mb2 = Controller.opretMaltbatch("Byg", "Lars mark no.2", 5);
        Maltbatch mb3 = Controller.opretMaltbatch("Strå", "Lars mark no.5", 2);

        Controller.setMaltbatchPaaDestillat(destillat1, mb2);
        Controller.setMaltbatchPaaDestillat(destillat2, mb2);
        Controller.setMaltbatchPaaDestillat(destillat3, mb3);

        Controller.setRygemateriale(destillat3, "Halm");

        Controller.setKommentar(destillat1, "Se! En kommentar på destillat 1");

        Controller.opretFad("Fadpusher Javier", "Spanien", "Cherri", 30);
        Controller.opretFad("Fadpusher Javier", "Spanien", "Cherri", 50);
        Controller.opretFad("Tony Soprano", "Italien", "Bourbon", 30);



    }
}
