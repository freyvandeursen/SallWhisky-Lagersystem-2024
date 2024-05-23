package gui;

import application.controller.Controller;
import application.model.Lager;
import application.model.Reol;
import gui.util.controls.IntegerTextField;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import org.w3c.dom.Text;
import storage.Storage;

public class VindueAddReol extends Stage {
    ListView<Lager> lswLager = new ListView();
    IntegerTextField txtAntalRækker = new IntegerTextField();
    IntegerTextField txtPladserPrRække = new IntegerTextField();

    public VindueAddReol() {
        this.initStyle(StageStyle.UTILITY);
        this.initModality(Modality.APPLICATION_MODAL);
        this.setResizable(false);
        this.setTitle("Tilføj reol");
        GridPane pane = new GridPane();
        pane.setPadding(new Insets(20));
        this.initContent(pane);
        Scene scene = new Scene(pane);
        this.setScene(scene);
    }

    private void initContent(GridPane pane) {
        pane.setVgap(10);
        Label lbVælgLager = new Label("Vælg lager: ");
        pane.add(lbVælgLager, 0, 0);

        lswLager.getItems().setAll(Storage.getLager());
        lswLager.setPrefHeight(200);
        pane.add(lswLager, 0, 1, 2, 1);

        Label lbAntalRækker = new Label("Antal rækker:");
        lbAntalRækker.setPadding(new Insets(20, 70, 0, 0));
        pane.add(lbAntalRækker, 0, 2);
        txtAntalRækker.prefWidth(50);
        txtAntalRækker.setMaxWidth(50);
        pane.add(txtAntalRækker, 0, 3);


        Label lbPladserPrRække = new Label("Pladser pr. række:");
        pane.add(lbPladserPrRække, 1, 2);
        lbPladserPrRække.setPadding(new Insets(20, 0, 0, 0));
        txtPladserPrRække.setPrefWidth(50);
        txtPladserPrRække.setMaxWidth(50);
        pane.add(txtPladserPrRække, 1, 3);

        HBox hBox = new HBox();
        Button btnTilføjReol = new Button("Tilføj reol");
        btnTilføjReol.setOnAction(e -> addReol());
        Button btnAnnuller = new Button("Annuller");
        btnAnnuller.setOnAction(e -> close());
        hBox.getChildren().addAll(btnTilføjReol, btnAnnuller);
        pane.add(hBox, 0, 6, 2, 1);
        hBox.setPadding(new Insets(20, 0, 0, 0));
        hBox.setSpacing(120);


    }

    private void addReol() {
        Boolean errorOccured = false;
        if (txtAntalRækker.getText().isEmpty() || txtPladserPrRække.getText().isEmpty() ||
                Integer.parseInt(txtAntalRækker.getText()) < 1 || Integer.parseInt(txtPladserPrRække.getText()) < 1) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setContentText("Indtast Antal rækker og pladser pr. række");
            alert.showAndWait();
            errorOccured = true;
        }
        if (lswLager.getSelectionModel().getSelectedItem() == null && !errorOccured) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setContentText("Du mangler at vælge hvilket lager du vil tilføje reolen til");
            alert.showAndWait();
            errorOccured = true;
        }
        if (!errorOccured) {
            Reol reol = Controller.opretReol(lswLager.getSelectionModel().getSelectedItem(),
                    Integer.parseInt(txtPladserPrRække.getText()), Integer.parseInt(txtAntalRækker.getText()));
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setContentText("Reol oprettet!" + "\nReolnummer: " + reol.getReolID()
                    + "\nLager: " + reol.getLager().getLagerID() + " " + reol.getLager().getLokation()
                    + "\nRækker: " + reol.getLængde()
                    + "\nAntal pladser pr. række: " + reol.getHøjde());
            alert.showAndWait();
            close();
        }

    }

}
