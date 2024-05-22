package gui;

import application.controller.Controller;
import application.model.Fad;
import application.model.Lager;
import application.model.Reol;
import gui.util.GuiUtil;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.TilePane;
import javafx.scene.layout.VBox;
import storage.Storage;

public class TabLager extends GridPane {
    private final ListView<Fad> fadListView = new ListView<>();
    private TextArea txaValgtFadInfo = new TextArea();
    private CheckBox chkLedige = new CheckBox("Ledige");
    private ComboBox<String> cmbFadtype = new ComboBox<>();
    private ComboBox<Lager> cmbLager = new ComboBox<>();
    private ComboBox<Reol> cmbReol = new ComboBox<>();

    public TabLager() {
        // Buttons
        setPadding(new Insets(20, 20, 20, 20));
        createLagerPane(10, 10);
        createTopSideFunctions();
        createBottomSideFunctions();

        //_____________________________________________________________________________
        //Listview med insert
        fadListView.getItems().setAll(Controller.getFade());
        this.add(fadListView, 0, 1, 2, 5);
        fadListView.setPrefWidth(490);
        fadListView.setOnMouseClicked(e -> updateFieldFadInfo());

        txaValgtFadInfo.setPrefWidth(200);
        txaValgtFadInfo.setPrefHeight(500);


    }

    private void updateFieldFadInfo() {
        //TXA
        if (fadListView.getSelectionModel().getSelectedItem() != null)
            txaValgtFadInfo.setText(fadListView.getSelectionModel().getSelectedItem().infoString());
    }

    private void updateFieldFadList() {
            fadListView.getItems().setAll(Controller.findFade(chkLedige.isSelected(),
                    cmbFadtype.getSelectionModel().getSelectedItem(),
                    cmbLager.getSelectionModel().getSelectedItem(),
                    cmbReol.getSelectionModel().getSelectedItem()
            ));
    }

    private void createTopSideFunctions() {
        VBox vPane = new VBox();
        vPane.setSpacing(10);
        vPane.setPadding(new Insets(0, 0, 0, 20));
        //Funktioner for fad

        //txaFADINFO

        Button btnPåfyldFad = new Button("Påfyld");
        btnPåfyldFad.setOnAction(event -> openPåfyldFad());
        btnPåfyldFad.setPrefWidth(200);

        //@Todo:
        Button btnFlytFad = new Button("Flyt");
        btnFlytFad.setPrefWidth(200);


        //@Todo:
        Button btnomhældFad = new Button("Omhæld");
        btnomhældFad.setPrefWidth(200);

        //@Todo
        Button btnOpretLager = new Button("Opret Lager");
        btnOpretLager.setOnAction(event -> openOpretLager());
        btnOpretLager.setPrefWidth(200);


        Button btnOpretFad = new Button("Registrer fad");
        btnOpretFad.setOnAction(event -> openVindueOpretFad());
        btnOpretFad.setPrefWidth(200);

        chkLedige.setPrefWidth(200);
        chkLedige.setOnAction(e -> updateFieldFadList());

        cmbFadtype.getItems().setAll(Controller.getFadtyper());
        cmbFadtype.getItems().addFirst(null);
        cmbFadtype.setOnAction(e -> updateFieldFadList());
        cmbFadtype.setPrefWidth(200);


        vPane.getChildren().addAll(txaValgtFadInfo, btnPåfyldFad, btnFlytFad, btnomhældFad, btnOpretFad, chkLedige, cmbFadtype);
        add(vPane, 2, 4);

    }

    private void createBottomSideFunctions() {

        VBox vPane2 = new VBox();
        vPane2.setSpacing(10);
        vPane2.setPadding(new Insets(50, 0, 0, 20));

        cmbLager.setPrefWidth(200);
        cmbLager.getItems().setAll(Storage.getLager());

        //problem her, kan ikke reach filtering hvis "plads" er null
        cmbLager.setOnAction(e -> updateFieldFadList());

        cmbReol.setPrefWidth(200);

        Button btnNyReol = new Button("Ny reol");
        btnNyReol.setPrefWidth(200);

        Button btnNytLager = new Button("Nyt lager");
        btnNytLager.setPrefWidth(200);

        vPane2.getChildren().setAll(cmbLager, cmbReol, btnNytLager);

        add(vPane2, 2, 5);

    }

    private void createLagerPane(int height, int width) {
        TilePane tilePane = new TilePane();
        add(tilePane, 0, 0);
    }


    private void openVindueOpretFad() {
        VindueOpretFad vindueOpretFad = new VindueOpretFad();
        vindueOpretFad.showAndWait();
        updateFieldFadList();
    }

    private void openPåfyldFad() {
        Fad fad = GuiUtil.getSelectedItem(fadListView);

        if (fad != null) {
            VindueOpretPåfyldning vindueOpretPåfyldning = new VindueOpretPåfyldning(fad);
            vindueOpretPåfyldning.showAndWait();
            updateFieldFadList();
        } else {
            Alert alert = new Alert(Alert.AlertType.WARNING, "Du mangler at vælge et fad");
            alert.showAndWait();
        }
    }

    private void openOpretLager() {
    }
}
