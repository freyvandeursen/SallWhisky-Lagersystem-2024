package gui;

import application.model.Aftapning;
import application.model.DestillatAndel;
import application.model.Fad;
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

public class VindueOpretProdukt extends Stage {

    private ListView<Fad> lswFad = new ListView<>();
    private ListView<Aftapning> lswAftapninger = new ListView<>();
    private TextField txtLiter = new TextField();
    private TextField txtNavn = new TextField();
    private TextField txtVand = new TextField();
    private TextArea txaKommentar = new TextArea();

    public VindueOpretProdukt(String title) {
        // visuelle stil
        this.initStyle(StageStyle.UTILITY);
        this.initModality(Modality.APPLICATION_MODAL);
        this.setMinHeight(100);
        this.setMinWidth(500);
        boolean gridlines = false;
        //_________________________________________________________
        // Opbygning

        this.setTitle("Opret færdig produkt");
        GridPane pane = new GridPane();
        pane.setPadding(new Insets(20));
        Scene scene = new Scene(pane);
        this.setScene(scene);
        pane.setGridLinesVisible(true);

        //Center
        //pane.setGridLinesVisible(true);
        pane.setVgap(5);
        pane.setHgap(20);

        Label lblOverskrift = new Label("Opret Færdig produkt");
        lblOverskrift.setFont(new Font(24));
        HBox hbOverskrift = new HBox(lblOverskrift);
        hbOverskrift.setAlignment(Pos.CENTER);
        pane.add(hbOverskrift, 0, 0, 3, 1);

        Label lblFade = new Label("Fade:");
        pane.add(lblFade, 0, 1);

        Label lblFærdigProdukt = new Label("Færdig produkt");
        pane.add(lblFærdigProdukt, 2, 1);

        pane.add(lswFad, 0, 2, 1, 4);
        lswFad.setPrefHeight(200);
        lswFad.setPrefWidth(200);

        Label lblLiter = new Label("Liter:");

        pane.add(lblLiter, 1, 2);
        pane.add(txtLiter, 1, 3);
        txtLiter.setPrefWidth(40);
        txtLiter.setPadding(new Insets(0, 0, 10, 0));
        lblLiter.setPadding(new Insets(50, 10, 0, 10));

        Button btnTransferTo = new Button("»");
        btnTransferTo.setFont(new Font(18));
        btnTransferTo.setPadding(new Insets(5, 5, 5, 5));

        Button btnTransferFrom = new Button("«");
        btnTransferFrom.setFont(new Font(18));

        pane.add(btnTransferTo, 1, 4);
        btnTransferTo.setPrefWidth(50);
        btnTransferFrom.setPrefWidth(50);
        pane.add(btnTransferFrom, 1, 5);


        pane.add(lswAftapninger, 2, 2, 1, 4);
        lswAftapninger.setPrefHeight(200);
        lswAftapninger.setPrefWidth(200);

        //Obs tag string med værdier + opdater ved setOnAction
        Label lblMængde = new Label("Mængde");
        pane.add(lblMængde, 0, 6);

        Label lblWhiskyMængde = new Label("Produkt Mængde:");
        pane.add(lblWhiskyMængde, 2, 6);


        Label lblNavn = new Label("Navn");
        lblNavn.setPadding(new Insets(20, 0, 0, 0));
        pane.add(lblNavn, 0, 7);
        txtNavn.setPrefWidth(100);
        pane.add(txtNavn, 0, 8);

        Label lblKommentar = new Label("Kommentar");
        pane.add(lblKommentar, 2, 7);
        pane.add(txaKommentar, 2, 8, 1, 6);
        txaKommentar.setPrefWidth(100);
        txaKommentar.setPrefHeight(200);


        //Tager kun tal selvf
        Label lblVandmængde = new Label("Vandmængde");
        pane.add(lblVandmængde, 0, 9);
        pane.add(txtVand, 0, 10);
        txtVand.setPrefWidth(80);



        //Skal tage string - alle tre**
        Label lblTotalMængde = new Label("Total Mængde:");
        pane.add(lblTotalMængde, 0, 11);

        Label lblAlkoholProcent = new Label("Alkoholprocent:");
        pane.add(lblAlkoholProcent, 0, 12);

        Label lblFlasker = new Label("Flasker:");
        pane.add(lblFlasker, 0, 13);

        Button btnAnnuller = new Button("Annuller");
        pane.add(btnAnnuller, 0, 14);

        Button btnOpret = new Button("Opret");
        pane.add(btnOpret, 2, 14);



    }


}
