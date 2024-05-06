package gui;

import javafx.scene.Scene;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

public class VindueOpretDestillat extends Stage {
    public VindueOpretDestillat(String title) {
        this.initStyle(StageStyle.UTILITY);
        this.initModality(Modality.APPLICATION_MODAL);
        this.setMinHeight(100);
        this.setMinWidth(100);
        this.setResizable(false);
        //_________________________________________________________
        // Opbygning
        this.setTitle("Opret destillat");
        GridPane gridpane = new GridPane();
        this.initContent(gridpane);
        Scene scene = new Scene(gridpane);
        this.setScene(scene);
        //__________________________________________________________
        // Overskrift
        Label lblOverskrift = new Label("Opret Destillat");
        gridpane.add(lblOverskrift,1,0,2,1);

        //__________________________________________________________
        // Datepickers
        DatePicker dpStartDato = new DatePicker();
        gridpane.add(dpStartDato,0,3);
        DatePicker dpSlutDato = new DatePicker();
        gridpane.add(dpSlutDato,1,3);
        //__________________________________________________________
        // Textfields
    }
    private void initContent(GridPane gridpane) {

    }
}
