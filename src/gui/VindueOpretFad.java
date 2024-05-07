package gui;

import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

public class VindueOpretFad extends Stage {

    public VindueOpretFad() {
        this.initStyle(StageStyle.UTILITY);
        this.initModality(Modality.APPLICATION_MODAL);
        this.setMinHeight(100);
        this.setMinWidth(100);
        this.setResizable(false);
        boolean gridlines = false;

        this.setTitle("Opret Fad");
        BorderPane borderPane = new BorderPane();
        borderPane.setPadding(new Insets(20));
        this.initContent(borderPane);
        Scene scene = new Scene(borderPane);
        this.setScene(scene);
    }

    private final TextField txtLevenrandør = new TextField();
    private final TextField txtOprindelsesLand = new TextField();
    private final TextField txtFadtype = new TextField();
    private final ComboBox<Double> størrelser = new ComboBox<>();

    private void initContent(BorderPane borderPane) {
        Label lblTitel = new Label("Registrer Fad");
        lblTitel.setFont(new Font(24));
        HBox top = new HBox(lblTitel);
        top.setPadding(new Insets(0,0,10,0));
        top.setAlignment(Pos.CENTER);
        borderPane.setTop(top);

        GridPane middle = new GridPane();
        middle.setVgap(10);
        middle.add(new Label("Levenrandør:"), 0, 0);
        middle.add(txtLevenrandør,0,1);

        middle.add(new Label("Oprindelsesland:"), 0,2);
        middle.add(txtOprindelsesLand,0,3);

        middle.add(new Label("Fadtype:"), 0, 4);
        middle.add(txtFadtype,0,5);

        middle.add(størrelser, 0,6);
        borderPane.setCenter(middle);

        Button btnOpretFad = new Button("Registrer fad");
        btnOpretFad.setOnAction(event -> opretFad());
        Button btnAnuller = new Button("Anuller");

        GridPane bottom = new GridPane();
        borderPane.setBottom(bottom);
        bottom.setPadding(new Insets(10, 0, 5, 0));
        bottom.add(btnAnuller,0,0);
        bottom.add(btnOpretFad,1,0);
        bottom.setHalignment(btnAnuller, HPos.LEFT);
        bottom.setHalignment(btnOpretFad, HPos.RIGHT);
    }

    private void opretFad() {

    }
}
