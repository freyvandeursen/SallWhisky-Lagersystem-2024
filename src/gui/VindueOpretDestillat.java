package gui;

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

import java.util.ArrayList;

public class VindueOpretDestillat extends Stage {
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
        DatePicker dpStartDato = new DatePicker();
        gridPaneCenter.add(dpStartDato, 0, 1);
        Label lblSlutDato = new Label("Slut dato");
        gridPaneCenter.add(lblSlutDato, 1, 0);
        DatePicker dpSlutDato = new DatePicker();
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
            TextField txtFieldReg = new TextField();
            gridPaneCenter.add(txtFieldReg, 1, i + 2);
            gridPaneCenter.add(labelListe.get(i), 0, i + 2);
        }

        //__________________________________________________________
        // Textarea + label
        Label lblKommentar = new Label("Kommentar:");
        gridPaneRight.add(lblKommentar, 0, 0);
        TextArea txaKommentar = new TextArea();
        gridPaneRight.add(txaKommentar,0,1);
        txaKommentar.setMaxHeight(40);
        txaKommentar.setMaxWidth(120);


        //__________________________________________________________
        // Buttons
        Button btnAnnuler = new Button("Annuler");
        Button btnOpret = new Button("Opret");
        gridPaneCenter.add(btnAnnuler, 0, labelListe.size() + 2);
        gridPaneCenter.add(btnOpret, 1, labelListe.size() + 2);
    }

    private void initContent(BorderPane gridpane) {

    }
}
