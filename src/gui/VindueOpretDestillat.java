package gui;

import application.controller.Controller;
import application.model.Destillat;
import application.model.Fad;
import application.model.Maltbatch;
import javafx.collections.ObservableList;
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
import storage.Storage;

import java.util.ArrayList;
import java.util.List;

public class VindueOpretDestillat extends Stage {
    DatePicker dpStartDato = new DatePicker();
    DatePicker dpSlutDato = new DatePicker();
    ComboBox cmbMaltbatch = new ComboBox();
    TextField txtMængde = new TextField();
    TextField txtProcent = new TextField();
    TextField txtRøget = new TextField();
    TextField txtInitialer = new TextField();
    TextArea txaKommentar = new TextArea();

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
        BorderPane borderPane = new BorderPane();
        borderPane.setPadding(new Insets(20));
        this.initContent(borderPane);
        Scene scene = new Scene(borderPane);
        this.setScene(scene);

        //Center
        GridPane gridPaneCenter = new GridPane();
        borderPane.setCenter(gridPaneCenter);
        gridPaneCenter.setGridLinesVisible(gridlines);

        //Right
        GridPane gridPaneRight = new GridPane();
        borderPane.setRight(gridPaneRight);
        gridPaneRight.setGridLinesVisible(gridlines);
        gridPaneRight.setAlignment(Pos.CENTER_LEFT);

        //__________________________________________________________
        // Overskrift
        Label lblOverskrift = new Label("Opret Destillat");
        lblOverskrift.setFont(new Font(24));
        HBox hbOverskrift = new HBox(lblOverskrift);
        hbOverskrift.setAlignment(Pos.CENTER);
        borderPane.setTop(hbOverskrift);

        //__________________________________________________________
        // Datepickers + label
        Label lblStartDato = new Label("Start dato");
        gridPaneCenter.add(lblStartDato, 0, 0);
        gridPaneCenter.add(dpStartDato, 0, 1);
        Label lblSlutDato = new Label("Slut dato");
        gridPaneCenter.add(lblSlutDato, 1, 0);
        gridPaneCenter.add(dpSlutDato, 1, 1);
        //__________________________________________________________
        // Textfields + labels
        ArrayList<Label> labelListe = new ArrayList<>();
        Label lblMaltBatch = new Label("Malt batch:");
        Label lblMængde = new Label("Mængde:");
        Label lblProcent = new Label("Procent:");
        Label lblRøget = new Label("Røget:");
        Label lblinitialer = new Label("Initialer:");
        labelListe.add(lblMaltBatch);
        labelListe.add(lblMængde);
        labelListe.add(lblProcent);
        labelListe.add(lblRøget);
        labelListe.add(lblinitialer);

        for (int i = 0; i < labelListe.size(); i++) {
            gridPaneCenter.add(labelListe.get(i), 0, i + 2);
        }

        gridPaneCenter.add(cmbMaltbatch, 1, 2);
        cmbMaltbatch.getItems().setAll(Storage.getMaltbatches());

        //@Todo: Skal kun tage tal s. 149
        gridPaneCenter.add(txtMængde, 1, 3);
        //@Todo: Skal kun tage tal, ASCII < 48 & 57 <
        gridPaneCenter.add(txtProcent, 1, 4);
        //@Todo: Skal have en checkbox før den åbner
        gridPaneCenter.add(txtRøget, 1, 5);
        gridPaneCenter.add(txtInitialer, 1, 6);

        //__________________________________________________________
        // Textarea + label
        Label lblKommentar = new Label("Kommentar:");
        gridPaneRight.add(lblKommentar, 0, 0);
        gridPaneRight.add(txaKommentar,0,1);
        txaKommentar.setMaxHeight(40);
        txaKommentar.setMaxWidth(120);


        //__________________________________________________________
        // Buttons
        Button btnAnnuler = new Button("Annuler");
        Button btnOpret = new Button("Opret");
        btnOpret.setOnAction(e -> opretEtDestillat());
        gridPaneCenter.add(btnAnnuler, 0, labelListe.size() + 2);
        gridPaneCenter.add(btnOpret, 1, labelListe.size() + 2);
    }

    private void opretEtDestillat() {
        Alert alert;
        Boolean errorOccured = false;

        if (txtMængde.getText().isEmpty()) {
            alert = new Alert(Alert.AlertType.WARNING, "Du mangler at indtaste mængde");
            alert.showAndWait();
            errorOccured = true;
        }

        //Færdiggør fejlmeddelelser
        String oprindelsesLandText = txtOprindelsesLand.getText();
        if (oprindelsesLandText.isEmpty() && !errorOccured) {
            alert = new Alert(Alert.AlertType.WARNING, "Du mangler at vælge et oprindelsesland");
            alert.showAndWait();
            errorOccured = true;
        }

        String fadtypeText = txtFadtype.getText();
        if (fadtypeText.isEmpty() && !errorOccured) {
            alert = new Alert(Alert.AlertType.WARNING, "Du mangler at vælge en fadtype");
            alert.showAndWait();
            errorOccured = true;
        }

        if (!errorOccured) {
            Destillat destillat = Controller.opretDestillat(dpStartDato.getValue(), dpSlutDato.getValue(), Double.parseDouble(txtMængde.getText()), Double.parseDouble(txtProcent.getText()), txtInitialer.getText());
            Alert infoAlert = new Alert(Alert.AlertType.INFORMATION);
            infoAlert.setTitle("Destillat oprettet");
            //obs hent fra storage?
            if(cmbMaltbatch != null) {
                Maltbatch maltbatch = (Maltbatch) cmbMaltbatch.getSelectionModel().getSelectedItem();
                Controller.setMaltbatchPaaDestillat(destillat, maltbatch);
            }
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
}
