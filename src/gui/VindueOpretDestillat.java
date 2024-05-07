package gui;

import application.controller.Controller;
import application.model.Destillat;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.time.LocalDate;
import java.util.ArrayList;

import static application.controller.Controller.opretFad;

public class VindueOpretDestillat extends Stage {
    private DatePicker dpStartDato = new DatePicker();
    private DatePicker dpSlutDato = new DatePicker();
    private TextField txtMaltbatch = new TextField();
    private TextField txtKornsort = new TextField();
    private TextField txtMængde = new TextField();
    private TextField txtProcent = new TextField();
    private TextField txtRøget = new TextField();
    private TextField txtInitialer = new TextField();
    private TextArea txaKommentar = new TextArea();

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
        Label lblKornsort = new Label("Korn sort:");
        Label lblMængde = new Label("Mængde:");
        Label lblProcent = new Label("Procent:");
        Label lblRøget = new Label("Røget:");
        Label lblinitialer = new Label("Initialer:");
        labelListe.add(lblMaltBatch);
        labelListe.add(lblKornsort);
        labelListe.add(lblMængde);
        labelListe.add(lblProcent);
        labelListe.add(lblRøget);
        labelListe.add(lblinitialer);

        for (int i = 0; i < labelListe.size(); i++) {
            gridPaneCenter.add(labelListe.get(i), 0, i + 2);
        }
        gridPaneCenter.add(txtMaltbatch, 1, 2);
        gridPaneCenter.add(txtKornsort, 1, 3);
        gridPaneCenter.add(txtMængde, 1, 4);
        gridPaneCenter.add(txtProcent, 1, 5);
        gridPaneCenter.add(txtRøget, 1, 6);
        gridPaneCenter.add(txtInitialer, 1, 7);

        //__________________________________________________________
        // Textarea + label
        Label lblKommentar = new Label("Kommentar:");
        gridPaneRight.add(lblKommentar, 0, 0);
        gridPaneRight.add(txaKommentar, 0, 1);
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
        Destillat destillat = Controller.opretDestillat(dpStartDato.getValue(), dpSlutDato.getValue(), Double.parseDouble(txtMængde.getText()), Double.parseDouble(txtProcent.getText()), txtInitialer.getText());
        Alert infoAlert = new Alert(Alert.AlertType.INFORMATION);
        infoAlert.setTitle("Destillat oprettet");
        //obs hent fra storage?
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

    private void initContent(BorderPane gridpane) {

    }
}
