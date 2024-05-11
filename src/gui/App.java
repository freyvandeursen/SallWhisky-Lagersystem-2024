package gui;
import application.controller.Controller;
import application.model.Destillat;
import application.model.Maltbatch;
import application.model.Medarbejder;
import javafx.application.Application;

import java.time.LocalDate;

public class App {
    public static void main(String[] args) {
        Controller.initStorage();
        Application.launch(Forside.class);
    }


}
