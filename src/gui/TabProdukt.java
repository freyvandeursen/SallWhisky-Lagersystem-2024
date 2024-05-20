package gui;

import application.model.FærdigProdukt;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.layout.GridPane;
import storage.Storage;

public class TabProdukt extends GridPane {

    ListView<FærdigProdukt> lswFærdigProdukt = new ListView<>();
    Button btnUpdate = new Button("Opdater");
    public TabProdukt() {
        add(lswFærdigProdukt, 0, 0);
        lswFærdigProdukt.getItems().setAll(Storage.getFærdigeProdukter());
        Button btnOpretProdukt = new Button("Opret Produkt");
        add(btnOpretProdukt, 3, 0);
        btnOpretProdukt.setOnAction(e -> openOpretProdukt());
        add(btnUpdate, 2, 0);
        btnUpdate.setOnAction(e -> updateFields());

    }


    private void openOpretProdukt() {
        VindueOpretProdukt vindueOpretProdukt = new VindueOpretProdukt("Opret produkt");
        vindueOpretProdukt.showAndWait();
    }

    public void updateFields() {
        lswFærdigProdukt.getItems().setAll(Storage.getFærdigeProdukter());
    }
}
