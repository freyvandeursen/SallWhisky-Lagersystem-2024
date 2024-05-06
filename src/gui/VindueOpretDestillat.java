package gui;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

public class VindueOpretDestillat extends Stage {
    public VindueOpretDestillat(String title) {
        this.initStyle(StageStyle.UTILITY);
        this.initModality(Modality.APPLICATION_MODAL);
        this.setMinHeight(100);
        this.setMinWidth(100);
        this.setResizable(true);
        //_________________________________________________________
        // Opbygning
        this.setTitle("Opret destillat");
        BorderPane borderPane = new BorderPane();
        this.initContent(borderPane);
        Scene scene = new Scene(borderPane);
        this.setScene(scene);
        GridPane gridPane = new GridPane();
        borderPane.setCenter(gridPane);
        //__________________________________________________________
        // Overskrift
        Label lblOverskrift = new Label("Opret Destillat");
        lblOverskrift.setFont(new Font(24));
        HBox hbOverskrift = new HBox(lblOverskrift);
        hbOverskrift.setAlignment(Pos.CENTER);
        borderPane.setTop(hbOverskrift);

        //__________________________________________________________
        // Datepickers
        DatePicker dpStartDato = new DatePicker();
        gridPane.add(dpStartDato,0,0);
        DatePicker dpSlutDato = new DatePicker();
        gridPane.add(dpSlutDato,1,0);
        //__________________________________________________________
        // Textfields
    }
    private void initContent(BorderPane gridpane) {

    }
}
