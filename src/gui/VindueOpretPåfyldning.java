package gui;

import application.controller.Controller;
import application.model.*;
import gui.util.controls.NumericTextField;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.util.Optional;

public class VindueOpretPåfyldning extends Stage {
    private Fad fad;
    private Påfyldning påfyldning;
    private final Label lblFadnr = new Label();
    private final Label lblDestillatTilbage = new Label("l tilbage: ");
    private final Label lblPladsTilbagePåFad = new Label();
    private final NumericTextField txtMængde = new NumericTextField();
    private final TextArea txaKommentar = new TextArea();
    private final ListView<Destillat> destillatListView = new ListView<>();
    private final ListView<DestillatAndel> destillatAndelListView = new ListView<>();
    private final ComboBox<Medarbejder> medarbejderComboBox = new ComboBox<>();

    public VindueOpretPåfyldning(Fad fad) {
        this.fad = fad;
        // TODO: 16/05/2024 Log in så en medarbejder også sendes med til vinduet
        this.påfyldning = Controller.opretPåfyldning(fad, new Medarbejder("Venter på todo"));
        initStage();
        int prefWidth = 480, prefHeight = 440;
        BorderPane borderPane = createMainLayout(prefWidth, prefHeight);
        borderPane.setPrefSize(prefWidth, prefHeight);
        Scene scene = new Scene(borderPane, prefWidth, prefHeight);
        this.setOnCloseRequest(event -> {
            event.consume();
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Hvis du fortsætter slettes påfyldningen helt. Tryk istedet på 'Afslut påfyldning' for at gemme evt. ændringer.");
            alert.setTitle("Bekræftelse");
            alert.setHeaderText("Er du sikker på du lukke vinduet?");
            Optional<ButtonType> result = alert.showAndWait();
            if (result.isPresent() && result.get() == ButtonType.OK) {
                Controller.annullerPåfyldning(påfyldning.getDestillatAndele());
                this.close();

            }
        });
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
        borderPane.setTop(createTopLayout());
        borderPane.setCenter(createCenterLayout());
        borderPane.setBottom(createBottomLayout());
        return borderPane;
    }

    private GridPane createTopLayout() {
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

    private GridPane createCenterLayout() {
        GridPane centerPane = new GridPane();
        centerPane.setVgap(5);
        centerPane.setHgap(20);
        centerPane.setPadding(new Insets(15, 0, 0, 0));
        int widthSide = 170;
        int widthCenter = 60;
        int height = 200;
        GridPane transferContainer = new GridPane();
        transferContainer.setPrefSize(60, 200);

        txtMængde.setPrefWidth(50);
        HBox mængdeBox = new HBox(5, txtMængde, new Label("l"));
        mængdeBox.setAlignment(Pos.BOTTOM_LEFT);

        RowConstraints row1 = new RowConstraints();
        row1.setVgrow(Priority.ALWAYS);
        transferContainer.getRowConstraints().addAll(row1);

        Button btnTransfer = new Button("»");
        btnTransfer.setOnAction(event -> opretDestillatOverførsel());
        btnTransfer.setPrefWidth(60);

        Button btnRemove = new Button("«");
        btnRemove.setOnAction(event -> fortrydDestillatOverførsel());
        btnRemove.setPrefWidth(60);

        VBox transferButtons = new VBox(10, mængdeBox, btnTransfer, btnRemove);

        transferContainer.add(transferButtons, 0, 1);

        destillatListView.setPrefSize(widthSide, 200);
        destillatListView.getItems().setAll(Controller.ikkeFordelteDestillater());
        destillatListView.getSelectionModel().selectedItemProperty().addListener((observable, oldDestillat, newDestillat) -> {
            visDestillatMængdeTilbage(newDestillat);
        });
        destillatAndelListView.setPrefSize(widthSide, 200);
        destillatAndelListView.getItems().setAll(påfyldning.getDestillatAndele());

        centerPane.add(new Label("Destillater:"), 0, 0);
        centerPane.add(destillatListView, 0, 1);

        centerPane.add(transferContainer, 1, 1);

        centerPane.add(new Label("Påfyldninger i dag:"), 2, 0);
        centerPane.add(destillatAndelListView, 2, 1);

        centerPane.add(lblDestillatTilbage, 0, 2);

        lblPladsTilbagePåFad.setText("l tilbage på fad: " + fad.pladsTilbage());
        centerPane.add(lblPladsTilbagePåFad, 2, 2);
        return centerPane;
    }

    private GridPane createBottomLayout() {
        GridPane bottomPane = new GridPane();
        bottomPane.setVgap(5);
        bottomPane.setHgap(20);
        int height = 90;

        bottomPane.setPrefHeight(height);
        txaKommentar.setMaxWidth(170);
        txaKommentar.setWrapText(true);
        VBox vLeft = new VBox(5, new Label("Kommentar:"), txaKommentar);
        vLeft.setPrefSize(170, height);
        bottomPane.add(vLeft, 2, 0);

        GridPane leftContainer = new GridPane();
        medarbejderComboBox.setPrefWidth(170);
        medarbejderComboBox.getItems().setAll(Controller.getMedarbejdere());
        medarbejderComboBox.getSelectionModel().selectFirst();
        VBox vRight = new VBox(5, new Label("Medarbejder:"), medarbejderComboBox);

        Button btnAfslutPåfyldning = new Button("Afslut påfyldning");
        btnAfslutPåfyldning.setOnAction(event -> afslutPåfyldningAction());
        btnAfslutPåfyldning.setPrefWidth(170);
        vRight.setPrefHeight(height);
        leftContainer.add(vRight, 0, 0);
        leftContainer.add(btnAfslutPåfyldning, 0, 1);

        bottomPane.add(leftContainer, 0, 0);

        ColumnConstraints col1 = new ColumnConstraints(170);
        col1.setHalignment(HPos.LEFT);
        ColumnConstraints col2 = new ColumnConstraints(60);
        ColumnConstraints col3 = new ColumnConstraints(170);
        col3.setHalignment(HPos.RIGHT);

        bottomPane.getColumnConstraints().addAll(col1, col2, col3);
        return bottomPane;
    }

    private void afslutPåfyldningAction() {
        Alert alert;
        try {
            Controller.afslutPåfyldning(påfyldning, txaKommentar.getText(), medarbejderComboBox.getValue(), fad);
        } catch (IllegalArgumentException e) {
            alert = new Alert(Alert.AlertType.INFORMATION, "Ingen Væsker tilføjet til fadet, så påfyldningen blev ikke oprettet");
            alert.showAndWait();
        }
        alert = new Alert(Alert.AlertType.INFORMATION, påfyldning.getKommentar());
        alert.showAndWait();
        this.close();
    }

    private void visDestillatMængdeTilbage(Destillat destillat) {
        lblDestillatTilbage.setText("l tilbage: " + destillat.mængdeTilbage());
    }

    private void visPladsTilbage() {
        lblPladsTilbagePåFad.setText("l tilbage på fad: " + (fad.pladsTilbage() - påfyldning.mængdePåfyldt()));
    }

    private void fortrydDestillatOverførsel() {
        DestillatAndel destillatAndel = destillatAndelListView.getSelectionModel().getSelectedItem();
        if (destillatAndel != null) {
            Controller.removeDestillatAndel(påfyldning, destillatAndel);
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

        if (errorNotOcurred && mængde > (fad.pladsTilbage() - påfyldning.mængdePåfyldt())) {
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
        double mængde = txtMængde.getDoubleValue();
        Destillat destillat = destillatListView.getSelectionModel().getSelectedItem();
        if (validateInput(destillat, mængde)) {
            System.out.println(mængde);
            try {
                Controller.opretDestillatAndel(fad, destillat, mængde, påfyldning);
            } catch (IllegalArgumentException e) {
                Alert alert = new Alert(Alert.AlertType.WARNING, "Der er ikke nok destillat tilbage til at oprette påfyldningen");
                alert.show();
            }
            updateFields(destillat);
        }
    }

    private void updateFields(Destillat destillat) {
        visDestillatMængdeTilbage(destillat);
        visPladsTilbage();
        destillatAndelListView.getItems().setAll(påfyldning.getDestillatAndele());
    }

}
