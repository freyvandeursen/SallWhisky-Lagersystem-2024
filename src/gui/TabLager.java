package gui;

import application.controller.Controller;
import application.model.Fad;
import application.model.Lager;
import application.model.Reol;
import gui.util.GuiUtil;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import storage.Storage;

public class TabLager extends GridPane {
    private final ListView<Fad> fadListView = new ListView<>();
    private TextArea txaValgtFadInfo = new TextArea();
    private CheckBox chkLedige = new CheckBox("Ledige");
    private ComboBox<String> cmbFadtype = new ComboBox<>();
    private ComboBox<Lager> cmbLager = new ComboBox<>();

    public TabLager() {
        // Buttons
        setPadding(new Insets(20, 20, 20, 20));
        setHgap(10);
        setVgap(10);
        createTopSideFunctions();
        createBottomFunctions();

        //_____________________________________________________________________________
        //Listview med insert
        fadListView.getItems().setAll(Controller.getFade());
        this.add(fadListView, 0, 0);
        fadListView.setPrefWidth(250);
        fadListView.setPrefHeight(300);
        fadListView.setOnMouseClicked(e -> updateFieldFadInfo());

        add(txaValgtFadInfo, 1, 0);
        txaValgtFadInfo.setPrefWidth(250);
        txaValgtFadInfo.setPrefHeight(300);


    }

    private void updateFieldFadInfo() {
        //TXA
        if (fadListView.getSelectionModel().getSelectedItem() != null)
            txaValgtFadInfo.setText(fadListView.getSelectionModel().getSelectedItem().infoString());
    }

    //todo: fucking index outta bounds somewhere
    private void updateFieldFadList() {
        fadListView.getItems().setAll(Controller.findFade(chkLedige.isSelected(),
                cmbFadtype.getSelectionModel().getSelectedItem(),
                cmbLager.getSelectionModel().getSelectedItem()));
    }

    private void createTopSideFunctions() {
        VBox vPane = new VBox();
        vPane.setSpacing(5);
        vPane.setPadding(new Insets(0, 0, 0, 0));
        //Funktioner for fad
        Label lbFilter = new Label("Filter:");
        lbFilter.setStyle("-fx-font-weight: bold;");


        lbFilter.setPadding(new Insets(0, 0, 10, 0));
        Label lbFadtype = new Label("Fadtype");
        Label lbLager = new Label("Lager");
        Label lbReol = new Label("Reol");

        lbLager.setPadding(new Insets(10, 0, 0, 0));
        chkLedige.setPadding(new Insets(10, 0, 0, 0));

        vPane.getChildren().addAll(lbFilter, lbFadtype, cmbFadtype, lbLager, cmbLager, chkLedige);

        chkLedige.setPrefWidth(200);
        chkLedige.setPadding(new Insets(20, 0, 0, 0));
        chkLedige.setOnAction(e -> updateFieldFadList());
        cmbFadtype.getItems().setAll(Controller.getFadtyper());
        cmbFadtype.getItems().addFirst(null);
        cmbFadtype.setOnAction(e -> updateFieldFadList());
        cmbFadtype.setPrefWidth(200);


        cmbLager.setPrefWidth(200);
        cmbLager.getItems().setAll(Storage.getLager());
        cmbLager.getItems().addFirst(null);
        cmbLager.setOnAction(e -> updateFieldFadList());
        add(vPane, 2, 0);

    }

    private void createBottomFunctions() {

        HBox hPane2 = new HBox();
        hPane2.setSpacing(20);
        hPane2.setPadding(new Insets(10, 0, 0, 0));

        cmbLager.getItems().setAll(Storage.getLager());
        cmbLager.getItems().addFirst(null);

        cmbLager.setOnAction(e -> updateFieldFadList());

        Button btnNytLager = new Button("Nyt lager");
        btnNytLager.setPrefWidth(85);
        btnNytLager.setPrefHeight(45);
        btnNytLager.setOnAction(e -> openVindueOpretLager());

        Button btnNyReol = new Button("Tilføj reol");
        btnNyReol.setPrefWidth(85);
        btnNyReol.setPrefHeight(45);
        btnNyReol.setOnAction(e -> openVindueAddReol());

        Button btnFlytFad = new Button("Flyt fad");
        btnFlytFad.setPrefWidth(85);
        btnFlytFad.setPrefHeight(45);
        btnFlytFad.setOnAction(e -> openVindueFlytFad());

        Button btnOpretFad = new Button("Nyt fad");
        btnOpretFad.setPrefWidth(85);
        btnOpretFad.setPrefHeight(45);
        btnOpretFad.setOnAction(event -> openVindueOpretFad());



        Button btnPåfyldFad = new Button("Påfyld fad");
        btnPåfyldFad.setPrefWidth(85);
        btnPåfyldFad.setPrefHeight(45);
        btnPåfyldFad.setOnAction(event -> openPåfyldFad());

        hPane2.getChildren().setAll(btnNytLager, btnNyReol, btnFlytFad, btnOpretFad, btnPåfyldFad);

        add(hPane2, 0, 2, 3, 1);

    }

    private void openVindueFlytFad() {
        if (fadListView.getSelectionModel().getSelectedItem() == null) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setContentText("Du mangler at vælge fad");
            alert.showAndWait();
        } else {
            VindueFlytFad vindueFlytFad = new VindueFlytFad(fadListView.getSelectionModel().getSelectedItem());
            vindueFlytFad.showAndWait();
            updateFieldFadInfo();
        }
    }

    private void openVindueAddReol() {
        VindueAddReol vindueAddReol = new VindueAddReol();
        vindueAddReol.showAndWait();
    }

    private void openVindueOpretLager() {
        VindueOpretLager vindueOpretLager = new VindueOpretLager();
        vindueOpretLager.showAndWait();
        updateFieldFadList();
        cmbLager.getItems().setAll(Storage.getLager());
        cmbLager.getItems().addFirst(null);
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

}
