package gui;

import application.controller.Controller;
import application.model.Fad;
import gui.util.GuiUtil;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.scene.layout.GridPane;
import storage.Storage;

import java.util.function.UnaryOperator;


public class TabDestillater extends GridPane {


    public TabDestillater() {
        this.setGridLinesVisible(true);
        this.setPadding(new Insets(20));
        this.setHgap(10);
        this.setVgap(10);

        //________________________________________________
        //Buttons
        Button btnOpretdestilat = new Button("Registrer destilat");
        this.add(btnOpretdestilat, 0, 0);
        btnOpretdestilat.setOnAction(event -> openVindueOpretDestillat());

        Button btnOpretMaltbach = new Button("Opret maltbach");
        this.add(btnOpretMaltbach,1,0);
        btnOpretMaltbach.setOnAction(event -> openVindueOpretMaltbach());

        //________________________________________________
    }

    private void openVindueOpretDestillat() {
        VindueOpretDestillat vindueOpretDestillat = new VindueOpretDestillat("Opret Destillat");
        vindueOpretDestillat.showAndWait();
    }
    private void openVindueOpretMaltbach(){
    }
}