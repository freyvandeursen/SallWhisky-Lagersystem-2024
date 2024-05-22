package gui;

import application.controller.Controller;
import application.model.Lager;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

public class VindueOpretLager extends Stage {

    TextField txtAdresse = new TextField();
    public VindueOpretLager() {
        this.initStyle(StageStyle.UTILITY);
        this.initModality(Modality.APPLICATION_MODAL);
        this.setResizable(false);
        this.setTitle("Opret Lager");
        GridPane pane = new GridPane();
        pane.setPadding(new Insets(20));
        this.initContent(pane);
        Scene scene = new Scene(pane);
        this.setScene(scene);
    }

    private void initContent(GridPane pane) {
        pane.setVgap(10);
        Label lbAdresse = new Label("Indtast adresse:");
        pane.add(lbAdresse, 0, 1);
        pane.add(txtAdresse, 0, 2);

        Button btnOpretLager = new Button("Opret lager");
        btnOpretLager.setOnAction(e -> opretLager());
        pane.add(btnOpretLager, 0, 3);



    }

    private void opretLager() {
        Boolean errorOccured = false;
        if (txtAdresse.getText().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setContentText("Du mangler at indtaste en adresse");
            alert.showAndWait();
            errorOccured = true;
        }
        if (!errorOccured) {
            Lager lager = Controller.opretLager(txtAdresse.getText());
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setContentText("Lager oprettet." +
                    "\nLagerID: " + lager.getLagerID() + "\nAdresse: " + lager.getLokation());
            alert.showAndWait();
            close();
        }

    }
}
