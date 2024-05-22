package gui;

import application.model.FærdigProdukt;
import gui.util.controls.CustomGridPane;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.layout.BorderPane;
import storage.Storage;

public class TabProdukt extends BorderPane {

    private final ListView<FærdigProdukt> lswFærdigProdukt = new ListView<>();

    public TabProdukt() {
        CustomGridPane pane = new CustomGridPane();
        pane.add(lswFærdigProdukt, 0, 0);
        lswFærdigProdukt.getItems().setAll(Storage.getFærdigeProdukter());
        Button btnOpretProdukt = new Button("Opret Produkt");
        btnOpretProdukt.setOnAction(e -> openOpretProdukt());
        pane.add(btnOpretProdukt, 3, 0);


        this.setCenter(pane);
    }

    private void openOpretProdukt() {
        VindueOpretProdukt vindueOpretProdukt = new VindueOpretProdukt(this);
        vindueOpretProdukt.showAndWait();
    }


    public void updateFields() {
        lswFærdigProdukt.getItems().setAll(Storage.getFærdigeProdukter());
    }
}
