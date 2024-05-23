package gui;
import application.controller.Controller;
import application.controller.DestillatController;
import application.model.Destillat;
import application.model.Maltbatch;
import application.model.Medarbejder;
import application.model.RygeMatriale;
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
import storage.Storage;

public class VindueOpretDestillat extends Stage {
    private DatePicker dpStartDato = new DatePicker();
    private DatePicker dpSlutDato = new DatePicker();
    private ComboBox<Maltbatch> cmbMaltbatch = new ComboBox();
    private NumericTextField txtMængde = new NumericTextField();
    private NumericTextField txtProcent = new NumericTextField();
    private ComboBox<RygeMatriale> rygeMatrialeComboBox = new ComboBox<>();
    private TextArea txaKommentar = new TextArea();
    private ComboBox<Medarbejder> cmbMedarbejder = new ComboBox();
    private DestillatController destillatController;

    public VindueOpretDestillat(DestillatController destillatController) {
        this.destillatController = destillatController;
        this.initStyle(StageStyle.UTILITY);
        this.initModality(Modality.APPLICATION_MODAL);
        this.setResizable(false);
        this.setTitle("Opret Destillat");

        BorderPane pane = createMainLayout();
        pane.setPadding(new Insets(20));
        Scene scene = new Scene(pane);
        this.setScene(scene);
    }


    private BorderPane createMainLayout() {
        BorderPane borderPane = new BorderPane();
        borderPane.setTop(createTopLayout());
        borderPane.setCenter(createCenterLayout());
        return borderPane;
    }

    private GridPane createTopLayout() {
        GridPane gridPane = new GridPane();
        Label lblOverskrift = new Label("Opret Destillat");
        lblOverskrift.setFont(new Font(24));
        HBox hbOverskrift = new HBox(lblOverskrift);
        hbOverskrift.setAlignment(Pos.BASELINE_LEFT);
        hbOverskrift.setPadding(new Insets(0, 0, 20, 0));
        gridPane.add(hbOverskrift, 0, 0);
        return gridPane;
    }

    private GridPane createCenterLayout() {
        GridPane pane = new GridPane();
        pane.setHgap(20);
        pane.setVgap(20);
        ColumnConstraints col1 = new ColumnConstraints(170);
        ColumnConstraints col2 = new ColumnConstraints(170);
        pane.getColumnConstraints().addAll(col1, col2);

        VBox startdatoVbox = new VBox(5, new Label("Start dato"), dpStartDato);
        pane.add(startdatoVbox, 0, 0);
        VBox slutdatoVbox = new VBox(5, new Label("Slut dato"), dpSlutDato);
        pane.add(slutdatoVbox, 1, 0);

        cmbMaltbatch.getItems().setAll(destillatController.getMaltbatches());
        cmbMaltbatch.getSelectionModel().selectFirst();
        VBox maltbatchVbox = new VBox(5, new Label("Malt batch:"), cmbMaltbatch);
        pane.add(maltbatchVbox, 0, 1);

        VBox mængdeVbox = new VBox(5, new Label("Mængde:"), txtMængde);
        pane.add(mængdeVbox, 0, 2);

        VBox procentVBox = new VBox(5, new Label("Procent:"), txtProcent);
        pane.add(procentVBox, 0, 3);

        cmbMedarbejder.getItems().setAll(Controller.getMedarbejdere());
        cmbMedarbejder.getSelectionModel().selectFirst();
        VBox medArbejderVBox = new VBox(5, new Label("Medarbejder:"), cmbMedarbejder);
        pane.add(medArbejderVBox, 0, 4);

        rygeMatrialeComboBox.getItems().setAll(destillatController.getRygematrialer());
        rygeMatrialeComboBox.getItems().addFirst(null);
        VBox rygeMatrialeVbox = new VBox(5, new Label("RygeMatriale:"), rygeMatrialeComboBox);
        pane.add(rygeMatrialeVbox, 0, 5);

        VBox txaVBox = new VBox(5, new Label("Kommentar:"), txaKommentar);
        pane.add(txaVBox, 1, 3, 1, 3);

        Button btnAnnuller = new Button("Annuller");
        btnAnnuller.setMinWidth(90);
        btnAnnuller.setOnAction(e -> close());
        pane.add(btnAnnuller, 0, 6);
        pane.setHalignment(btnAnnuller, HPos.LEFT);

        Button btnOpret = new Button("Opret");
        btnOpret.setMinWidth(90);
        btnOpret.setOnAction(e -> opretEtDestillat());
        pane.add(btnOpret, 1, 6);
        pane.setHalignment(btnOpret, HPos.RIGHT);
        return pane;
    }

    private void opretEtDestillat() {
        Alert alert;
        Boolean errorOccured = false;

        if (dpStartDato.getValue() != null && dpSlutDato.getValue() != null) {
            if (dpStartDato.getValue().isAfter(dpSlutDato.getValue())) {
                alert = new Alert(Alert.AlertType.WARNING, "Startdato er efter slutdato");
                alert.showAndWait();
                errorOccured = true;
            }
        } else {
            alert = new Alert(Alert.AlertType.WARNING, "Du mangler at vælge dato");
            alert.showAndWait();
            errorOccured = true;
        }

        if (txtMængde.getText().isEmpty() || txtMængde.getDoubleValue() == 0.0 && !errorOccured) {
            alert = new Alert(Alert.AlertType.WARNING, "Du mangler at indtaste mængde");
            alert.showAndWait();
            errorOccured = true;
        }

        if (txtProcent.getText().isEmpty() || txtProcent.getDoubleValue() == 0.0 && !errorOccured) {
            alert = new Alert(Alert.AlertType.WARNING, "Du mangler at indtaste procent");
            alert.showAndWait();
            errorOccured = true;
        }

        if (!errorOccured) {
            Destillat destillat = destillatController.opretDestillat(dpStartDato.getValue(), dpSlutDato.getValue(), Double.parseDouble(txtMængde.getText()), Double.parseDouble(txtProcent.getText()), cmbMedarbejder.getSelectionModel().getSelectedItem(), cmbMaltbatch.getSelectionModel().getSelectedItem());
            Alert infoAlert = new Alert(Alert.AlertType.INFORMATION);
            infoAlert.setTitle("Destillat oprettet");

            if (rygeMatrialeComboBox.getValue() != null) {
                destillatController.setRygemateriale(destillat, rygeMatrialeComboBox.getValue());
            }
            if (!txaKommentar.getText().isEmpty()) {
                destillatController.setKommentar(destillat, txaKommentar.getText());
            }
            String infoString = destillat.toString();
            infoAlert.setContentText(infoString);
            infoAlert.showAndWait();
            this.close();
        }
    }
}

