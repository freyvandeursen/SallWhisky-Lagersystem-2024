package gui;

import application.controller.Controller;
import application.model.Fad;
import gui.util.GuiUtil;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.stage.Stage;
import javafx.scene.layout.GridPane;
import jdk.jfr.Event;
import storage.Storage;

public class Forside extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        stage.setTitle("DRS");
        GridPane pane = new GridPane();
        initContent(pane);
        Scene scene = new Scene(pane);
        stage.setScene(scene);
        stage.show();
    }

    private final ListView<Fad> fadListView = new ListView<>();

    private void initContent(GridPane gridpane) {
        gridpane.setGridLinesVisible(true);
        gridpane.setPadding(new Insets(20));
        gridpane.setHgap(10);
        gridpane.setVgap(10);



        Button btnOpretdestilat = new Button("Registrer destilat");
        gridpane.add(btnOpretdestilat,0,0);
        btnOpretdestilat.setOnAction(event -> openVindueOpretDestillat());

        Button btnOpretFad = new Button("Registrer fad");
        gridpane.add(btnOpretFad,1,0);
        btnOpretFad.setOnAction(event -> openVindueOpretFad());

        fadListView.getItems().setAll(Controller.ikkeFyldteFade());
        gridpane.add(fadListView, 0, 1, 2, 4);

        Button btnOpretPåfyldning = new Button("Registrer påfyldning");
        btnOpretPåfyldning.setOnAction(event -> openVindueOpretPåfyldning());
        gridpane.add(btnOpretPåfyldning,0, 6);

        //Færdig produkt; edit
        Button btnOpretProdukt = new Button("Registrer færdigt produkt");
        btnOpretProdukt.setOnAction(e -> openVindueOpretProdukt());
        gridpane.add(btnOpretProdukt, 0, 7);
        //________________________________________________
    }

    private void openVindueOpretProdukt() {
        gui.VindueOpretProdukt vindueOpretProdukt = new gui.VindueOpretProdukt("Opret produkt");
        vindueOpretProdukt.showAndWait();
    }

    private void openVindueOpretPåfyldning() {
        Fad fad = GuiUtil.getSelectedItem(fadListView);

        if (fad != null) {
            gui.VindueOpretPåfyldning vindueOpretPåfyldning = new gui.VindueOpretPåfyldning(fad);
            vindueOpretPåfyldning.showAndWait();
        } else {
            Alert alert = new Alert(Alert.AlertType.WARNING, "Du mangler at vælge et fad");
            alert.showAndWait();
        }
    }

    private void openVindueOpretFad() {
        VindueOpretFad vindueOpretFad = new VindueOpretFad();
        vindueOpretFad.showAndWait();
    }

    private void openVindueOpretDestillat() {
        VindueOpretDestillat åbenOpretDestillat = new VindueOpretDestillat("Registrer destilat");
        åbenOpretDestillat.showAndWait();
    }
}
