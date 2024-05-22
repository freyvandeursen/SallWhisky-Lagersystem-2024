package gui;

import application.controller.Controller;
import application.controller.FærdigProduktController;
import application.model.Aftapning;
import application.model.FærdigProdukt;
import application.model.VæskePåFad;
import gui.util.controls.AftapningsTableView;
import gui.util.controls.CustomGridPane;
import gui.util.controls.NumericTextField;
import gui.util.controls.VæskeTableView;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.text.DecimalFormat;

public class VindueOpretProdukt extends Stage {
    private final VæskeTableView væskeTableView = new VæskeTableView();
    private final AftapningsTableView aftapningsView = new AftapningsTableView();
    private final NumericTextField txtAftapningsMængde = new NumericTextField();
    private final Label lblTotalMængde = new Label("Total Mængde: " + 0.0);
    private final Label lblAlkoholProcent = new Label("Alkohol Procent: " + 0.0 + "%");
    private final NumericTextField txtVandMængde = new NumericTextField();
    private final TextField txtSerie = new TextField();
    private final TextField txtNavn = new TextField();
    private final CheckBox flaskeFyldningCheckBox = new CheckBox("Opret Flaske Fyldning");
    private final FærdigProduktController færdigProduktController;
    private FærdigProdukt færdigProdukt;
    private TabProdukt tabProdukt;

    public VindueOpretProdukt(TabProdukt tabProdukt, FærdigProduktController færdigProduktController) {
        this.færdigProduktController = færdigProduktController;
        this.færdigProdukt = this.færdigProduktController.opretFærdigProdukt();
        this.tabProdukt = tabProdukt;
        initStage();
        BorderPane borderPane = createMainLayout();
        borderPane.setPadding(new Insets(20));
        Scene scene = new Scene(borderPane);
        this.setScene(scene);
        this.setOnCloseRequest(event -> {
            event.consume();
            this.færdigProduktController.anullerOpretelse(færdigProdukt.getAftapninger());
            this.close();
        });
    }

    private void initStage() {
//        this.initStyle(StageStyle.UTILITY);
//        this.initModality(Modality.APPLICATION_MODAL);
        this.initModality(Modality.NONE);
        this.setResizable(false);
        this.setTitle("Opret Færdig Produkt");
    }

    private BorderPane createMainLayout() {
        BorderPane borderPane = new BorderPane();
        borderPane.setTop(createToLayout());
        borderPane.setCenter(createCenterLayout());
        return borderPane;
    }

    private CustomGridPane createToLayout() {
        CustomGridPane pane = new CustomGridPane();
        Label lblTitle = new Label("Opret Færdig Produkt");
        lblTitle.setFont(Font.font(24));
        HBox top = new HBox(lblTitle);
        top.setAlignment(Pos.BASELINE_LEFT);
        top.setPadding(new Insets(0, 0, 20, 0));
        pane.add(top, 0, 0);
        return pane;
    }

    private CustomGridPane createCenterLayout() {
        CustomGridPane pane = new CustomGridPane();
        ColumnConstraints col1 = new ColumnConstraints(175);
        col1.setHalignment(HPos.LEFT);
        ColumnConstraints col2 = new ColumnConstraints(175);
        ColumnConstraints col3 = new ColumnConstraints(175);
        col3.setHalignment(HPos.RIGHT);
        pane.getColumnConstraints().addAll(col1, col2, col3);

        væskeTableView.getItems().setAll(Controller.getVæskerSomErWhisky());
        væskeTableView.setPrefHeight(100);
        VBox væskeTableViewVBox = new VBox(5, new Label("Bland din whisky:"), væskeTableView);
        pane.add(væskeTableViewVBox, 0, 0, 3, 1);

        Button btnOpretAftapning = new Button("⬇");
        btnOpretAftapning.setOnAction(e -> opretAftapning());
        txtAftapningsMængde.setPrefWidth(50);
        Button btnSletAftapning = new Button("⬆");
        btnSletAftapning.setOnAction(e -> sletAftapning());
        HBox aftapningsHBox = new HBox(5, btnOpretAftapning, txtAftapningsMængde, btnSletAftapning);
        aftapningsHBox.setAlignment(Pos.BASELINE_CENTER);
        pane.add(aftapningsHBox, 0, 1, 3, 1);

        aftapningsView.getItems().setAll(færdigProdukt.getAftapninger());
        aftapningsView.setPrefHeight(100);

        VBox aftapningsTableViewVBox = new VBox(5, new Label("Valgte Blandning:"), aftapningsView);
        pane.add(aftapningsTableViewVBox, 0, 2, 3, 1);

        pane.add(lblTotalMængde, 0, 3);
        pane.add(lblAlkoholProcent, 1, 3);

        VBox navnVBox = new VBox(5, new Label("Navn:"), txtNavn);
        pane.add(navnVBox, 0, 4);

        VBox serieVBox = new VBox(5, new Label("Serie:"), txtSerie);
        pane.add(serieVBox, 1, 4);

        txtVandMængde.textProperty().addListener((observable, ov, nv) -> {
            færdigProduktController.setVandMængde(færdigProdukt, txtVandMængde.getDoubleValue());
            updateLabels();
        });
        VBox vandMængdeVBox = new VBox(5, new Label("Vandmængde:"), txtVandMængde);
        pane.add(vandMængdeVBox, 2, 4);

        Button btnOpret = new Button("Opret Produkt");

        flaskeFyldningCheckBox.setOnAction(e -> {
            if (flaskeFyldningCheckBox.isSelected()) {
                btnOpret.setText("Videre Til Flaske fyldning");
            } else {
                btnOpret.setText("Opret Produkt");
            }
        });

        pane.add(flaskeFyldningCheckBox, 0, 5);

        Button btnAnuller = new Button("Anuller");
        btnAnuller.setOnAction(e -> {
            færdigProduktController.anullerOpretelse(færdigProdukt.getAftapninger());
            this.close();
        });
        pane.add(btnAnuller, 0, 6);

        btnOpret.setOnAction(e -> færdiggørProdukt());
        pane.add(btnOpret, 2, 6);

        return pane;
    }

    private void opretAftapning() {
        VæskePåFad væskePåFad = væskeTableView.getSelectionModel().getSelectedItem();
        Alert alert;
        Boolean errorOccured = false;
        double aftapningsMængde = txtAftapningsMængde.getDoubleValue();
        if (aftapningsMængde == 0.0) {
            alert = new Alert(Alert.AlertType.WARNING, "Du mangler at vælge mængde for overførsel");
            alert.showAndWait();
            errorOccured = true;
        }
        if (væskePåFad == null && !errorOccured) {
            alert = new Alert(Alert.AlertType.WARNING, "Du mangler at vælge en væske til overførsel");
            alert.showAndWait();
            errorOccured = true;
        }
        if (!errorOccured) {
            try {
                Aftapning aftapning = færdigProduktController.opretAftapning(væskePåFad, aftapningsMængde, færdigProdukt);
            } catch (IllegalArgumentException e) {
                alert = new Alert(Alert.AlertType.WARNING, "Angivet mængde overskrider fadmængde");
                alert.showAndWait();
            }
            updateTableViews();
        }
    }

    private void sletAftapning() {
        Aftapning aftapning = aftapningsView.getSelectionModel().getSelectedItem();
        if (aftapning != null) {
            færdigProduktController.fortrydAftapning(færdigProdukt, aftapning);
            this.updateTableViews();
        } else {
            Alert alert = new Alert(Alert.AlertType.WARNING, "Du mangler at vælge den væske du har fortrudt at overføre");
        }
    }

    private void updateTableViews() {
        væskeTableView.getItems().setAll(Controller.getVæskerSomErWhisky());
        aftapningsView.getItems().setAll(færdigProdukt.getAftapninger());
        updateLabels();
    }

    private void updateLabels() {
        lblTotalMængde.setText("Total Mængde: " + færdigProdukt.totalMængde());
        DecimalFormat decimalFormat = new DecimalFormat("0.0");
        double abv = færdigProduktController.abv(færdigProdukt) * 100;
        if (abv < 40) {
            lblAlkoholProcent.setStyle("-fx-text-fill: red;");
        } else {
            lblAlkoholProcent.setStyle("-fx-text-fill: black;");
        }
        lblAlkoholProcent.setText("Alkohol Procent: " + decimalFormat.format(abv) + "%");
    }

    private void færdiggørProdukt() {
        Alert alert;
        Boolean errorOccured = false;
        if (txtNavn.getText().isEmpty()) {
            alert = new Alert(Alert.AlertType.WARNING, "Du mangler at angive navn");
            alert.showAndWait();
            errorOccured = true;
        }
        if (!errorOccured && færdigProdukt.erTom()) {
            alert = new Alert(Alert.AlertType.WARNING, "Du mangler at tilføje væsker til produktet.");
            alert.showAndWait();
            errorOccured = true;
        }
        if (!errorOccured) {
            færdigProdukt = færdigProduktController.færdiggørFærdigProdukt(færdigProdukt, txtNavn.getText(), txtSerie.getText());
            Alert infoAlert = new Alert(Alert.AlertType.INFORMATION);
            infoAlert.setTitle("Færdig Produkt Oprettet");
            infoAlert.setContentText(færdigProdukt.toString());
            infoAlert.showAndWait();
            tabProdukt.updaterProdukter();

            if (flaskeFyldningCheckBox.isSelected()) {
                VindueOpretFlaskePåfyldning vindueOpretFlaskePåfyldning = new VindueOpretFlaskePåfyldning(tabProdukt, færdigProdukt, færdigProduktController);
                vindueOpretFlaskePåfyldning.showAndWait();
            }
            close();
        }
    }
}
