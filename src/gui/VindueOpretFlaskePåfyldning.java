package gui;

import application.controller.FærdigProduktController;
import application.model.FærdigProdukt;
import gui.util.controls.CustomGridPane;
import gui.util.controls.IntegerTextField;
import gui.util.controls.NumericTextField;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.text.DecimalFormat;

public class VindueOpretFlaskePåfyldning extends Stage {

    private final Label lblFlasker = new Label("Antal Flasker: ");
    private final Label lblMuligeStandardFlasker = new Label();
    private final Label lblWhiskyTilbage = new Label("Whisky Tilbage (l): ");
    private final Label lblWarningLabel = new Label("Ikke nok tilgængelig væske");
    private final IntegerTextField txtStandard = new IntegerTextField();
    private final IntegerTextField txtSmagsprøve = new IntegerTextField();
    private TabProdukt tabProdukt;
    private FærdigProdukt færdigProdukt;
    private FærdigProduktController færdigProduktController;

    public VindueOpretFlaskePåfyldning(TabProdukt tabProdukt, FærdigProdukt færdigProdukt, FærdigProduktController færdigProduktController) {
        this.færdigProduktController = færdigProduktController;
        this.færdigProdukt = færdigProdukt;
        this.tabProdukt = tabProdukt;

        this.initStyle(StageStyle.UTILITY);
        this.initModality(Modality.APPLICATION_MODAL);
//        this.initModality(Modality.NONE);
        this.setResizable(false);

        this.setTitle("Opret Flasker");
        CustomGridPane pane = createMainLayout();
        pane.setPadding(new Insets(20));
        Scene scene = new Scene(pane);
        this.setScene(scene);
        scene.getRoot().requestFocus();
        scene.setOnMouseClicked(e -> scene.getRoot().requestFocus());
    }

    private CustomGridPane createMainLayout() {
        CustomGridPane pane = new CustomGridPane();
        ColumnConstraints col = new ColumnConstraints();
        col.setHgrow(Priority.ALWAYS);
        pane.getColumnConstraints().add(col);

        pane.add(lblFlasker, 0, 0);
        pane.add(lblWhiskyTilbage, 0, 1);
        lblMuligeStandardFlasker.setText("Mulige Standard Flasker: " + færdigProdukt.muligeFlaskeFyldninger(0.7));
        pane.add(lblMuligeStandardFlasker, 0, 2);

        pane.add(new Separator(Orientation.HORIZONTAL), 0, 3);

        txtStandard.textProperty().addListener((observable, ov, nv) -> updateAmount());
        VBox standardVBox = new VBox(5, new Label("Standard (70cl):"), txtStandard);
        pane.add(standardVBox, 0, 4);

        txtSmagsprøve.textProperty().addListener((observable2, ov2, nv2) -> updateAmount());
        VBox smagsprøveVBox = new VBox(5, new Label("Smagsprøve (3cl):"), txtSmagsprøve, lblWarningLabel);
        pane.add(smagsprøveVBox, 0, 5);

        lblWarningLabel.setVisible(false);
        lblWarningLabel.setStyle("-fx-text-fill: red;");

        Button btnAfslut = new Button("Afslut");
        btnAfslut.setOnAction(e -> afslutFlaskePåfyldning());
        GridPane.setHalignment(btnAfslut, HPos.RIGHT);
        pane.add(btnAfslut, 0, 6);
        return pane;
    }

    private void afslutFlaskePåfyldning() {
        Alert alert = new Alert(Alert.AlertType.WARNING, "Der er ikke nok væske tilgænglig");
        int standardAntal = (int) txtStandard.getIntValue();
        int smagsprøveAntal = (int) txtSmagsprøve.getIntValue();
        double mængde = (standardAntal * 0.7) + (smagsprøveAntal * 0.03);
        double mængdeTilbage = færdigProdukt.mængdeTilbage() - mængde;

        if (mængdeTilbage > 0) {
            færdigProduktController.opretFlaskePåfyldning(færdigProdukt,standardAntal, smagsprøveAntal);
            this.close();
        } else {
            alert.show();
        }
    }

    private void updateAmount() {
        int standardAntal = (int) txtStandard.getIntValue();
        int smagsprøveAntal = (int) txtSmagsprøve.getIntValue();
        double mængde = (standardAntal * 0.7) + (smagsprøveAntal * 0.03);
        double mængdeTilbage = færdigProdukt.mængdeTilbage() - mængde;

        if (mængdeTilbage > 0) {
            lblWarningLabel.setVisible(false);
            lblFlasker.setText("Antal Flasker: " + (standardAntal + smagsprøveAntal));
            DecimalFormat decimalFormat = new DecimalFormat("0.0");
            lblWhiskyTilbage.setText("Whisky Tilbage (l): " + decimalFormat.format(mængdeTilbage));
        } else {
            lblWarningLabel.setVisible(true);
        }
    }
}
