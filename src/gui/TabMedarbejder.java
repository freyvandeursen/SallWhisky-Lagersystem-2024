package gui;

import application.model.Destillat;
import application.model.Medarbejder;
import application.model.Påfyldning;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import storage.Storage;


public class TabMedarbejder extends GridPane {

    ListView<Medarbejder> lswMedarbejdere = new ListView();
    ListView<Påfyldning> lswPåfyldningerAfMedarbejder = new ListView<>();
    ListView<Destillat> lswDestillaterAfMedarbejder = new ListView<>();
    TextArea txaInfo = new TextArea();

    public TabMedarbejder() {
        setPadding(new Insets(20, 20, 20, 20));
        setHgap(10);
        setVgap(10);

        Label lbMedarbejdere = new Label("Medarbejdere: ");
        add(lbMedarbejdere, 0, 0);
        VBox vBoxMedarbejder = new VBox();
        Button btnOpretMedarbejder = new Button("Opret medarbejder");
        btnOpretMedarbejder.setOnAction(e -> openVindueOpretMedarbejder());
        btnOpretMedarbejder.setPrefWidth(200);
        lswMedarbejdere.setPrefWidth(200);

        vBoxMedarbejder.getChildren().addAll(lswMedarbejdere, btnOpretMedarbejder);
        lswMedarbejdere.getItems().setAll(Storage.getMedarbejdere());
        lswMedarbejdere.setOnMouseClicked(e -> updateFields());
        lswMedarbejdere.setPrefHeight(500);

        add(vBoxMedarbejder, 0, 1, 1, 3);


        Label lbPåfyldninger = new Label("Medarbejderens påfyldninger: ");
        add(lbPåfyldninger, 1, 0);
        lswPåfyldningerAfMedarbejder.setPrefWidth(200);
        lswPåfyldningerAfMedarbejder.setOnMouseClicked(e -> updateTextInfoMedPåfyldning());
        add(lswPåfyldningerAfMedarbejder, 1, 1);

        Label lbDestilater = new Label("Medarbejderens destillater: ");
        add(lbDestilater, 1, 2);
        add(lswDestillaterAfMedarbejder, 1, 3);
        lswDestillaterAfMedarbejder.setPrefWidth(200);
        lswDestillaterAfMedarbejder.setOnMouseClicked(e -> updateTextInfoMedDestillat());

        txaInfo.setPrefWidth(340);
        add(txaInfo, 2, 1, 1, 3);


    }

    private void updateTextInfoMedDestillat() {
        if (lswDestillaterAfMedarbejder.getSelectionModel().getSelectedItem() != null) {
            txaInfo.setText(lswDestillaterAfMedarbejder.getSelectionModel().getSelectedItem().infoString());
        }
    }

    private void updateTextInfoMedPåfyldning() {
        if (lswPåfyldningerAfMedarbejder.getSelectionModel().getSelectedItem() != null) {
            txaInfo.setText(lswPåfyldningerAfMedarbejder.getSelectionModel().getSelectedItem().infoString());
        }
    }

    private void openVindueOpretMedarbejder() {
        VindueOpretMedarbejder vindueOpretMedarbejder = new VindueOpretMedarbejder();
        vindueOpretMedarbejder.showAndWait();
        updateMedarbejderList();
    }

    private void updateMedarbejderList() {
        lswMedarbejdere.getItems().setAll(Storage.getMedarbejdere());
        lswPåfyldningerAfMedarbejder.getItems().clear();
        lswDestillaterAfMedarbejder.getItems().clear();
    }

    private void updateFields() {
        if (lswMedarbejdere.getSelectionModel().getSelectedItem() != null) {
            if (lswMedarbejdere.getSelectionModel().getSelectedItem().getPåfyldninger() != null)
                lswPåfyldningerAfMedarbejder.getItems().setAll(lswMedarbejdere.getSelectionModel().getSelectedItem().getPåfyldninger());
            if (lswMedarbejdere.getSelectionModel().getSelectedItem().getDestillater() != null)
                lswDestillaterAfMedarbejder.getItems().setAll(lswMedarbejdere.getSelectionModel().getSelectedItem().getDestillater());
        }
    }


}
