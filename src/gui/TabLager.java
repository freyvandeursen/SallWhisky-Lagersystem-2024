package gui;

import application.controller.Controller;
import application.model.Fad;
import application.model.Lager;
import application.model.Reol;
import gui.util.GuiUtil;
import javafx.geometry.Orientation;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.TilePane;
import javafx.scene.layout.VBox;

public class TabLager extends GridPane {
    private final ListView<Fad> fadListView = new ListView<>();

    public TabLager() {
        // Buttons
        createLagerPane(10, 10);
        createSideFunctions();

        //_____________________________________________________________________________
        //Listview med insert
        fadListView.getItems().setAll(Controller.ikkeFyldteFade());
        this.add(fadListView, 0, 1, 2, 4);
    }

    private void createSideFunctions() {
        VBox vPane = new VBox();

        //Funktioner for fad

        TextArea txaValgtTøndeInfo = new TextArea();

        Button btnPåfyldFad = new Button("Påfyld");
        btnPåfyldFad.setOnAction(event -> openPåfyldFad());

        //@Todo:
        Button btnFlytFad = new Button("Flyt");

        //@Todo:
        Button btnomhældFad = new Button("Omhæld");

        //@Todo
        Button btnOpretLager = new Button("Opret Lager");
        btnOpretLager.setOnAction(event -> openOpretLager());


        Button btnOpretFad = new Button("Registrer fad");
        btnOpretFad.setOnAction(event -> openVindueOpretFad());

        CheckBox chkLedige = new CheckBox("Ledige");

        ComboBox<String> cmbFadtype = new ComboBox<>();

        ComboBox<Lager> cmbLager = new ComboBox<>();

        ComboBox<Reol> cmbReol = new ComboBox<>();

        Button btnNyReol = new Button("Ny reol");

        Button btnNytLager = new Button("Nyt lager");

        vPane.getChildren().addAll(txaValgtTøndeInfo, btnPåfyldFad, btnFlytFad, btnomhældFad, btnOpretFad, chkLedige, cmbFadtype, cmbLager, cmbReol, btnNytLager);
        add(vPane, 2, 4);
    }

    private void createLagerPane(int height, int width) {
        TilePane tilePane = new TilePane();
        add(tilePane, 0, 0);
    }


    private void openVindueOpretFad() {
        VindueOpretFad vindueOpretFad = new VindueOpretFad();
        vindueOpretFad.showAndWait();
    }
    private void openPåfyldFad() {
        Fad fad = GuiUtil.getSelectedItem(fadListView);

        if (fad != null) {
            VindueOpretPåfyldning vindueOpretPåfyldning = new VindueOpretPåfyldning(fad);
            vindueOpretPåfyldning.showAndWait();
        } else {
            Alert alert = new Alert(Alert.AlertType.WARNING, "Du mangler at vælge et fad");
            alert.showAndWait();
        }
    }
    private void openOpretLager(){
    }
}
