package gui;

import application.controller.Controller;
import application.model.Destillat;
import application.model.Maltbatch;
import application.model.Medarbejder;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.util.converter.DoubleStringConverter;
import storage.Storage;

import java.util.ArrayList;
import java.util.function.UnaryOperator;

public class VindueOpretDestillat extends Stage {
    private DatePicker dpStartDato = new DatePicker();
    private DatePicker dpSlutDato = new DatePicker();
    private ComboBox<Maltbatch> cmbMaltbatch = new ComboBox();
    private TextField txtMængde = new TextField();
    private TextField txtProcent = new TextField();
    private CheckBox cbRøget = new CheckBox("Røget");
    private TextField txtRøget = new TextField();
    private TextField txtInitialer = new TextField();
    private TextArea txaKommentar = new TextArea();
    private ComboBox<Medarbejder> cmbMedarbejder = new ComboBox();
    private ObjectProperty<Double> valuePropertyMængde = new SimpleObjectProperty<Double>();
    private ObjectProperty<Double> valuePropertyProcent = new SimpleObjectProperty<Double>();

    public VindueOpretDestillat(String title) {
        // visuelle stil
        this.initStyle(StageStyle.UTILITY);
        this.initModality(Modality.APPLICATION_MODAL);
        this.setMinHeight(100);
        this.setMinWidth(100);
        this.setResizable(false);
        boolean gridlines = false;
        //_________________________________________________________
        // Opbygning
        this.setTitle("Opret destillat");
        GridPane pane = new GridPane();
        pane.setPadding(new Insets(20));
        Scene scene = new Scene(pane);
        this.setScene(scene);

        //Center
        //pane.setGridLinesVisible(true);
        pane.setVgap(5);
        pane.setHgap(20);
        //Right

        //__________________________________________________________
        // Overskrift
        Label lblOverskrift = new Label("Opret Destillat");
        lblOverskrift.setFont(new Font(24));
        HBox hbOverskrift = new HBox(lblOverskrift);
        hbOverskrift.setAlignment(Pos.CENTER);
        pane.add(hbOverskrift, 0, 0, 2, 1);

        //__________________________________________________________
        // Datepickers + label
        Label lblStartDato = new Label("Start dato");
        Label lblSlutDato = new Label("Slut dato");
        pane.add(lblStartDato, 0, 1);
        pane.add(lblSlutDato, 1, 1);
        pane.add(dpStartDato, 0, 2);
        pane.add(dpSlutDato, 1, 2);
        //__________________________________________________________
        // Textfields + labels

        Label lblMaltBatch = new Label("Malt batch:");
        pane.add(lblMaltBatch, 0, 3);
        lblMaltBatch.setAlignment(Pos.BOTTOM_LEFT);
        lblMaltBatch.setPadding(new Insets(20, 0, 0, 0));

        pane.add(cmbMaltbatch, 0, 4);
        cmbMaltbatch.setMaxWidth(170);
        cmbMaltbatch.getItems().setAll(Storage.getMaltbatches());


        //TextFormatter


        //@Todo: Skal kun tage tal s. 149
        Label lblMængde = new Label("Mængde:");
        pane.add(lblMængde, 0, 5);
        lblMængde.setPadding(new Insets(20, 0, 0, 0));

        pane.add(txtMængde, 0, 6);
        TextFormatter<Double> textFormatterMængde = new TextFormatter(new PositiveDoubleStringConverter(), 0, new PositiveDoubleFilter());
        textFormatterMængde.valueProperty().bindBidirectional(valuePropertyMængde);
        txtMængde.setTextFormatter(textFormatterMængde);

        //@Todo: Skal kun tage tal, ASCII < 48 & 57 <
        Label lblProcent = new Label("Procent:");
        pane.add(lblProcent, 0, 7);
        lblProcent.setPadding(new Insets(20, 0, 0, 0));

        pane.add(txtProcent, 0, 8);
        TextFormatter<Double> textFormatterProcent = new TextFormatter(new PositiveDoubleStringConverter(), 0, new PositiveDoubleFilter());
        textFormatterProcent.valueProperty().bindBidirectional(valuePropertyProcent);
        txtProcent.setTextFormatter(textFormatterProcent);


        Label lblMedarbejder = new Label("Medarbejder:");
        pane.add(lblMedarbejder, 0, 9);
        lblMedarbejder.setPadding(new Insets(20, 0, 0, 0));

        pane.add(cmbMedarbejder, 0, 10);
        cmbMedarbejder.setMaxWidth(170);
        cmbMedarbejder.getItems().setAll(Storage.getMedarbejdere());



        pane.add(cbRøget, 0, 11);
        cbRøget.setPadding(new Insets(20, 0, 0, 0));
        cbRøget.setOnAction(e -> unlockRøget());

        pane.add(txtRøget, 0, 12);
        txtRøget.setStyle("-fx-control-inner-background: #D3D3D3");
        txtRøget.setEditable(false);
        txtRøget.setDisable(true);
        txtRøget.setVisible(true);
        //__________________________________________________________

        // Textarea + label
        Label lblKommentar = new Label("Kommentar:");
        lblKommentar.setPadding(new Insets(20, 0, 0, 0));
        pane.add(lblKommentar, 1, 7);
        lblKommentar.setAlignment(Pos.BOTTOM_LEFT);
        pane.add(txaKommentar, 1, 8, 1, 5);
        txaKommentar.setMaxWidth(170);




        //__________________________________________________________
        // Buttons

        HBox hBox = new HBox();
        hBox.setSpacing(20);
        hBox.setPadding(new Insets(20, 0, 0, 0));
        pane.add(hBox, 0, 14, 2, 1);


        Button btnAnnuller = new Button("Annuller");
        Button btnOpret = new Button("Opret");

        hBox.setSpacing(180);
        hBox.getChildren().setAll(btnAnnuller, btnOpret);

        btnAnnuller.setMinWidth(90);
        btnAnnuller.setOnAction(e -> close());

        btnOpret.setMinWidth(90);
        btnOpret.setOnAction(e -> opretEtDestillat());

    }

    private void unlockRøget() {
        if (cbRøget.isSelected()) {
            txtRøget.setEditable(true);
            txtRøget.setDisable(false);
            txtRøget.setStyle("-fx-control-inner-background: #FFFFFF");

        } else {
            txtRøget.setEditable(false);
            txtRøget.setDisable(true);
            txtRøget.setStyle("-fx-control-inner-background: #D3D3D3");
            txtRøget.clear();
        }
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


        if (cmbMaltbatch.getValue() == null && !errorOccured) {
            alert = new Alert(Alert.AlertType.WARNING, "Du mangler at vælge maltbatch");
            alert.showAndWait();
            errorOccured = true;
        }

        if (txtMængde.getText().isEmpty() || Double.parseDouble(txtMængde.getText()) == 0 && !errorOccured) {
            alert = new Alert(Alert.AlertType.WARNING, "Du mangler at indtaste mængde");
            alert.showAndWait();
            errorOccured = true;
        }

        //Færdiggør fejlmeddelelser
        if (txtProcent.getText().isEmpty() || Double.parseDouble(txtProcent.getText()) == 0 && !errorOccured) {
            alert = new Alert(Alert.AlertType.WARNING, "Du mangler at indtaste procent");
            alert.showAndWait();
            errorOccured = true;
        }

        if (cmbMedarbejder.getValue() == null && !errorOccured) {
            alert = new Alert(Alert.AlertType.WARNING, "Du mangler at vælge medarbejder");
            alert.showAndWait();
            errorOccured = true;
        }

        if (!cmbMaltbatch.hasProperties() && !errorOccured) {
            alert = new Alert(Alert.AlertType.WARNING, "Du mangler at vælge maltbatch");
            alert.showAndWait();
            errorOccured = true;
        }

        if (!errorOccured) {
            Destillat destillat = Controller.opretDestillat(dpStartDato.getValue(), dpSlutDato.getValue(), Double.parseDouble(txtMængde.getText()), Double.parseDouble(txtProcent.getText()), cmbMedarbejder.getSelectionModel().getSelectedItem());
            Alert infoAlert = new Alert(Alert.AlertType.INFORMATION);
            infoAlert.setTitle("Destillat oprettet");
            //obs hent fra storage?
            Maltbatch maltbatch = cmbMaltbatch.getSelectionModel().getSelectedItem();
            Controller.setMaltbatchPaaDestillat(destillat, maltbatch);
            if (txtRøget != null) {
                Controller.setRygemateriale(destillat, txtRøget.getText());
            }
            if (txaKommentar != null) {
                Controller.setKommentar(destillat, txaKommentar.getText());
            }
            String infoString = destillat.toString();
            infoAlert.setContentText(infoString);
            infoAlert.showAndWait();
            close();
        }


    }

    private void initContent(BorderPane gridpane) {

    }

    public class PositiveDoubleStringConverter extends DoubleStringConverter {
        @Override
        public Double fromString(String value) {
            if (value == null || value.isEmpty()) {
                return 0.0;
            }
            try {
                double result = super.fromString(value);
                if (result < 0) {
                    throw new NumberFormatException("Negative number");
                }
                return result;
            } catch (NumberFormatException e) {
                return 0.0;
            }
        }

        @Override
        public String toString(Double value) {
            if (value == null || value < 0) {
                return "0";
            }
            return super.toString(value);
        }
    }

    public class PositiveDoubleFilter implements UnaryOperator<TextFormatter.Change> {
        @Override
        public TextFormatter.Change apply(TextFormatter.Change change) {
            if (change.isContentChange()) {
                String newText = change.getControlNewText();
                if (newText.isEmpty()) {
                    return change; // Allow empty text
                }
                if (newText.matches("[0-9]*([,.][0-9]*)?")) {
                    return change; // Allow valid input
                }
                return null; // Disallow invalid input
            }
            return change; // Allow non-content changes
        }
    }


}

