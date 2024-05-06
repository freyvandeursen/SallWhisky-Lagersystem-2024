package gui;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import javafx.scene.layout.GridPane;

public class Forside extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        stage.setTitle("DRS");
        GridPane pane = new GridPane();
        this.initContent(pane);
        Scene scene = new Scene(pane);
        stage.setScene(scene);
        stage.show();
    }

    private void initContent(GridPane gridpane) {
        gridpane.setGridLinesVisible(true);
        gridpane.setPadding(new Insets(20));
        gridpane.setHgap(10);
        gridpane.setVgap(10);
        //______________________________________________
        // Knapper
        Button btnOpretdestilat = new Button("Opret destilat");
        gridpane.add(btnOpretdestilat,0,0);
        btnOpretdestilat.setOnAction(event -> this.openVindueOpretDestillat());

        //________________________________________________
    }
    private void openVindueOpretDestillat() {
        VindueOpretDestillat åbenOpretDestillat = new VindueOpretDestillat("Opret destilat");
        åbenOpretDestillat.showAndWait();
    }
}
