package gui;

import application.controller.Controller;
import application.model.Fad;
import gui.util.GuiUtil;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.GridPane;

public class TabLager extends GridPane {
    private final ListView<Fad> fadListView = new ListView<>();

    public TabLager() {
        // Buttons
        Button btnOpretFad = new Button("Registrer fad");
        this.add(btnOpretFad, 0, 0);
        btnOpretFad.setOnAction(event -> openVindueOpretFad());

        Button btnPåfyldFad = new Button("Påfyld fad");
        this.add(btnPåfyldFad,1,0);
        btnPåfyldFad.setOnAction(event -> openPåfyldFad());

        Button btnOpretLager = new Button("Opret Lager");
        this.add(btnOpretLager,2,0);
        btnOpretLager.setOnAction(event -> openOpretLager());

        Button btnOpretProdukt = new Button("Opret Produkt");
        this.add(btnOpretProdukt, 3, 0);
        btnOpretProdukt.setOnAction(e -> openOpretProdukt());

        //_____________________________________________________________________________
        //Listview med insert
        fadListView.getItems().setAll(Controller.ikkeFyldteFade());
        this.add(fadListView, 0, 1, 2, 4);
    }

    private void openOpretProdukt() {
        VindueOpretProdukt vindueOpretProdukt = new VindueOpretProdukt("Opret produkt");
        vindueOpretProdukt.showAndWait();
    }

    private void openVindueOpretFad() {
        VindueOpretFad vindueOpretFad = new VindueOpretFad();
        vindueOpretFad.showAndWait();
    }
    private void openPåfyldFad() {
        Fad fad = GuiUtil.getSelectedItem(fadListView);

        if (fad != null) {
            gui.VindueOpretPåfyldning vindueOpretPåfyldning = new gui.VindueOpretPåfyldning(fad);
            vindueOpretPåfyldning.showAndWait();
        } else {
            Alert alert = new Alert(Alert.AlertType.WARNING, "Du mangler at vælge et fad");
            alert.showAndWait();
        }
    }
    private void openOpretLager(){
    }
}
