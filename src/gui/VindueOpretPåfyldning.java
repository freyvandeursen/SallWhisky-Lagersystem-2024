package gui;

import application.controller.Controller;
import application.model.*;
import gui.util.GuiUtil;
import gui.util.NumericTextField;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.VPos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import storage.Storage;

import java.util.ArrayList;
import java.util.List;

public class VindueOpretPåfyldning extends Stage {
    private Fad fad;
    private final Label lblFadnr = new Label();
    private final TextField txtDestillatTilbage = new TextField();
    private final TextField txtFadPladsTilbage = new TextField();
    private final NumericTextField txtMængde = new NumericTextField();
    private final TextArea txaKommentar = new TextArea();
    private final ListView<Destillat> destillatListView = new ListView<>();
    private final ListView<DestillatAndel> destillatAndelListView = new ListView<>();
    private final ComboBox<Medarbejder> medarbejderComboBox = new ComboBox<>();

    public VindueOpretPåfyldning(Fad fad) {
        this.fad = fad;
        initStage();
        int prefWidth = 470, prefHeight = 470;
        BorderPane borderPane = createMainLayout(prefWidth, prefHeight);
        borderPane.setPrefSize(prefWidth, prefHeight);
        Scene scene = new Scene(borderPane, prefWidth, prefHeight);
        this.setScene(scene);
    }

    private void initStage() {
        this.initStyle(StageStyle.UTILITY);
        this.initModality(Modality.APPLICATION_MODAL);
        this.setResizable(false);
        this.setTitle("Registrer påfyldning");
    }

    private BorderPane createMainLayout(int prefWidth, int prefHeight) {
        BorderPane borderPane = new BorderPane();
        borderPane.setPadding(new Insets(20));
        borderPane.setTop(createTopLayout(prefWidth));
        borderPane.setCenter(createCenterLayout(prefWidth));
        borderPane.setBottom(createBottomLayout(prefWidth));
        return borderPane;
    }

    private GridPane createTopLayout(int prefWidth) {
        GridPane topPane = new GridPane();
        ColumnConstraints columnConstraints = new ColumnConstraints();
        columnConstraints.setHgrow(Priority.ALWAYS);
        topPane.getColumnConstraints().addAll(columnConstraints);

        Label lblTitel = new Label("Registrer Påfyldning");
        lblTitel.setFont(new Font(24));
        lblFadnr.setText("Fadnr " + fad.getFadnr() + "#");

        topPane.add(lblTitel, 0, 0);
        topPane.add(lblFadnr, 1, 0);
        return topPane;
    }

    private GridPane createCenterLayout(int prefWidth) {
        GridPane centerPane = new GridPane();
        centerPane.setVgap(5);
        centerPane.setHgap(20);
        centerPane.setPadding(new Insets(15, 0, 0, 0));
        int width = 170;

        GridPane transferContainer = new GridPane();
        transferContainer.setPrefSize(60, 200);

        RowConstraints row1 = new RowConstraints();
        row1.setValignment(VPos.TOP);
        RowConstraints row2 = new RowConstraints();
        row2.setVgrow(Priority.ALWAYS);
        transferContainer.getRowConstraints().addAll(row1, row2);

        Button btnTransfer = new Button("->>");
        btnTransfer.setOnAction(event -> opretDestillatOverførsel());
        btnTransfer.setPrefWidth(60);

        Button btnRemove = new Button("<<-");
        btnRemove.setOnAction(event -> fortrydDestillatOverførsel());
        btnRemove.setPrefWidth(60);

        VBox transferButtons = new VBox();
        transferButtons.setSpacing(10);
        transferButtons.setAlignment(Pos.BOTTOM_CENTER);
        transferButtons.getChildren().addAll(btnTransfer, btnRemove);

        txtMængde.setPrefWidth(50);
        HBox mængdeBox = new HBox(5, txtMængde, new Label("l."));
        mængdeBox.setAlignment(Pos.BOTTOM_LEFT);
        transferContainer.add(mængdeBox, 0, 0);
        transferContainer.add(transferButtons, 0, 1);

        destillatListView.setPrefSize(width, 200);
        destillatListView.getItems().setAll(Controller.ikkeFordelteDestillater());
        destillatListView.getSelectionModel().selectedItemProperty().addListener((observable, oldDestillat, newDestillat) -> {
            visDestillatMængdeTilbage(newDestillat);
        });
        destillatAndelListView.setPrefSize(width, 200);
        destillatAndelListView.getItems().setAll(dagensPåfyldninger());

        centerPane.add(new Label("Destillater"), 0, 0);
        centerPane.add(destillatListView, 0, 1);

        centerPane.add(transferContainer, 1, 1);

        centerPane.add(new Label("Påfyldninger i dag"), 2, 0);
        centerPane.add(destillatAndelListView, 2, 1);

        txtDestillatTilbage.setPrefWidth(50);
        txtDestillatTilbage.setEditable(false);
        HBox box1 = new HBox(5, txtDestillatTilbage, new Label("l. tilbage"));
        box1.setAlignment(Pos.BOTTOM_LEFT);
        centerPane.add(box1, 0, 2);

        txtFadPladsTilbage.setPrefWidth(50);
        txtFadPladsTilbage.setEditable(false);
        txtFadPladsTilbage.setText("" + fad.pladsTilbage());
        HBox box2 = new HBox(5, txtFadPladsTilbage, new Label("l. tilbage på fad"));
        box2.setAlignment(Pos.BOTTOM_LEFT);
        centerPane.add(box2, 2, 2);
        return centerPane;
    }

    private GridPane createBottomLayout(int prefWidth) {
        GridPane bottomPane = new GridPane();
        bottomPane.setPadding(new Insets(0, 0, 0, 0));
        txaKommentar.setMaxWidth(170);
        VBox vLeft = new VBox(5, new Label("Kommentar"), txaKommentar);
        vLeft.setPrefSize(170, 100);
        bottomPane.add(vLeft, 0, 0);

        GridPane leftContainer = new GridPane();
        leftContainer.setPrefSize(170, 100);
        Button btnAfslutPåfyldning = new Button("Afslut påfyldning");
        btnAfslutPåfyldning.setOnAction(event -> afslutPåfyldningAction());
        btnAfslutPåfyldning.setPrefWidth(110);
        medarbejderComboBox.setPrefWidth(110);
        medarbejderComboBox.getItems().setAll(Storage.getMedarbejdere());
        medarbejderComboBox.getSelectionModel().selectFirst();
        VBox vRight = new VBox(5, new Label("Medarbejder"), medarbejderComboBox);
        vRight.setPrefHeight(100);
        leftContainer.add(vRight, 0, 0);
        leftContainer.add(btnAfslutPåfyldning, 0, 1);

        RowConstraints row1 = new RowConstraints();
        row1.setValignment(VPos.TOP);
        RowConstraints row2 = new RowConstraints();
        row2.setVgrow(Priority.ALWAYS);
        leftContainer.getRowConstraints().addAll(row1, row2);

        ColumnConstraints col1 = new ColumnConstraints();
        col1.setHgrow(Priority.ALWAYS);
        ColumnConstraints col2 = new ColumnConstraints();
        col2.setHalignment(HPos.RIGHT);

        bottomPane.getColumnConstraints().addAll(col1, col2);

        bottomPane.add(leftContainer, 1, 0);
        return bottomPane;
    }

    private void afslutPåfyldningAction() {
        Controller.afslutPåfyldning(txaKommentar.getText(), medarbejderComboBox.getValue(), fad);
        System.out.println(fad.dagensPåfyldning().getKommentar());
        this.close();
    }

    private void visDestillatMængdeTilbage(Destillat destillat) {
        txtDestillatTilbage.setText(destillat.mængdeTilbage() + "");
    }

    private void visPladsTilbage() {
        txtFadPladsTilbage.setText(fad.pladsTilbage() + "");
    }

    private List<DestillatAndel> dagensPåfyldninger() {
        List<DestillatAndel> destillatAndele = new ArrayList<>();
        Påfyldning påfyldning = fad.dagensPåfyldning();
        if (påfyldning != null) {
            destillatAndele.addAll(påfyldning.getDestillatAndele());
        }
        return destillatAndele;
    }

    private void fortrydDestillatOverførsel() {
        DestillatAndel destillatAndel = destillatAndelListView.getSelectionModel().getSelectedItem();
        if (destillatAndel != null) {
            Controller.fjernDestillatAndelFraPåfyldning(fad, destillatAndel);
            updateFields(destillatAndel.getDestillat());
        } else {
            Alert alert = new Alert(Alert.AlertType.WARNING, "Du mangler at vælge en påfyldning der skal fjernes");
            alert.showAndWait();
        }
    }

    public boolean validateInput(Destillat destillat, double mængde) {
        boolean errorNotOcurred = true;
        Alert alert = new Alert(Alert.AlertType.WARNING);

        if (mængde <= 0.0) {
            errorNotOcurred = false;
            alert.setContentText("Du mangler at angive en mængde");
            alert.showAndWait();
        }

        if (errorNotOcurred && mængde > fad.pladsTilbage()) {
            errorNotOcurred = false;
            alert.setContentText("Der er ikke plads i fadet til den angivet mængde");
            alert.showAndWait();
        }

        if (errorNotOcurred && destillat == null) {
            errorNotOcurred = false;
            alert.setContentText("Du mangler at vælge et destillat");
            alert.showAndWait();
        }
        return errorNotOcurred;
    }

    private void opretDestillatOverførsel() {
        double mængde = 0.0;
        if (!txtMængde.getText().isEmpty()) {
            mængde = Double.parseDouble(txtMængde.getText());
        }
        Destillat destillat = destillatListView.getSelectionModel().getSelectedItem();
        if (validateInput(destillat, mængde)) {
            Controller.opretPåfyldning(fad, destillat, medarbejderComboBox.getValue(), mængde);
            updateFields(destillat);
        }
    }

    private void updateFields(Destillat destillat) {
        visDestillatMængdeTilbage(destillat);
        visPladsTilbage();
        destillatAndelListView.getItems().setAll(dagensPåfyldninger());
    }

}
