package gui;

import application.controller.Controller;
import application.model.Fad;
import application.model.Lager;
import application.model.Plads;
import application.model.Reol;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import storage.Storage;

public class VindueFlytFad extends Stage {
    ListView<Lager> lswLager = new ListView<>();
    ListView<Reol> lswReoler = new ListView<>();
    ListView<Plads> lswPladser = new ListView<>();
    TextArea txaFadInfo = new TextArea();
    public VindueFlytFad(Fad fad) {
        this.initStyle(StageStyle.UTILITY);
        this.initModality(Modality.APPLICATION_MODAL);
        this.setResizable(false);
        this.setTitle("Flyt fad");
        GridPane pane = new GridPane();
        pane.setPadding(new Insets(20));
        this.initContent(pane, fad);
        Scene scene = new Scene(pane);
        this.setScene(scene);
        txaFadInfo.setText(fad.infoString());
    }

    private void initContent(GridPane pane, Fad fad) {
        pane.setVgap(10);
        pane.setHgap(10);

        txaFadInfo.setPrefWidth(200);
        lswPladser.setPrefWidth(200);
        lswLager.setPrefWidth(200);
        lswReoler.setPrefWidth(200);

        lswReoler.setPrefHeight(200);
        lswPladser.setPrefHeight(200);
        lswLager.setPrefHeight(200);
        txaFadInfo.setPrefHeight(150);


        Label lbLager = new Label("Lager: ");
        pane.add(lbLager, 0, 0);
        pane.add(lswLager, 0, 1);
        lswLager.getItems().setAll(Storage.getLager());
        lswLager.setOnMouseClicked(e -> updateFieldReoler());

        Label lbReol = new Label("Reoler: ");
        pane.add(lbReol, 1, 0);
        pane.add(lswReoler, 1, 1);
        lswReoler.setOnMouseClicked(e -> updateFieldPladser());

        Label lbPladser = new Label("Pladser");
        lbPladser.setPadding(new Insets(20, 0, 0, 0));
        pane.add(lbPladser, 0, 2);
        pane.add(lswPladser, 0, 3, 1, 2);

        Label lbFadInfo = new Label("Valgt fad: ");
        lbFadInfo.setPadding(new Insets(20, 0, 0, 0));
        pane.add(lbFadInfo, 1, 2);
        pane.add(txaFadInfo, 1, 3);


        Button btnAnnuller = new Button("Annuller");
        btnAnnuller.setPrefWidth(85);
        btnAnnuller.setOnAction(e -> close());

        Button btnFlyt = new Button("Flyt fad");
        btnFlyt.setOnAction(e -> opretFlytning(fad));
        btnFlyt.setPrefWidth(85);

        HBox hBox = new HBox();
        hBox.setSpacing(70);
        hBox.setPadding(new Insets(20, 0, 0, 0));
        hBox.getChildren().addAll(btnAnnuller, btnFlyt);
        pane.add(hBox, 1, 4);

    }

    private void opretFlytning(Fad fad) {
        boolean errorOccured = false;
        Alert alert;

        if (lswLager.getSelectionModel().getSelectedItem().equals(null)) {
            alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setContentText("Du mangler at vælge lager");
            alert.showAndWait();
            errorOccured = true;
        }

        if (lswReoler.getSelectionModel().getSelectedItem().equals(null) && !errorOccured) {
            alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setContentText("Du mangler at vælge reol");
            alert.showAndWait();
            errorOccured = true;
        }

        if (lswPladser.getSelectionModel().getSelectedItem().equals(null) && !errorOccured) {
            alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setContentText("Du mangler at vælge plads");
            alert.showAndWait();
            errorOccured = true;
        }

        if (lswPladser.getSelectionModel().getSelectedItem().getFad() == null && !errorOccured) {
            addFadTilPlads(fad);
        }
        else {
            alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setContentText("Pladsen er optaget. Vil du erstatte det nuværende fad?");
            alert.showAndWait()
                    .filter(response -> response == ButtonType.OK)
                    .ifPresent(response -> addFadTilPlads(fad));
        }
    }

    private void addFadTilPlads(Fad fad) {
        Alert alert;
        Controller.addFadTilPlads(lswReoler.getSelectionModel().getSelectedItem(),
                lswPladser.getSelectionModel().getSelectedItem().getRække(),
                lswPladser.getSelectionModel().getSelectedItem().getPladsNr(),
                fad);
        alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText("Fad flyttet til plads: " + fad.getPlads().toString());
        alert.showAndWait();
        updateFieldPladser();

    }


    private void updateFieldReoler() {
        if (lswLager.getSelectionModel().getSelectedItem() != null)
            lswReoler.getItems().setAll(lswLager.getSelectionModel().getSelectedItem().getReoler());
    }

    private void updateFieldPladser() {
        if (lswReoler.getSelectionModel().getSelectedItem() != null)
            lswPladser.getItems().setAll(lswReoler.getSelectionModel().getSelectedItem().getReolPladser());
    }
}
