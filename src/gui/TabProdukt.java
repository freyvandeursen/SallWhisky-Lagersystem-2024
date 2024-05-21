package gui;

import application.model.FærdigProdukt;
import gui.util.controls.CustomGridPane;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;
import storage.Storage;

public class TabProdukt extends BorderPane {

    ListView<FærdigProdukt> lswFærdigProdukt = new ListView<>();
    Button btnUpdate = new Button("Opdater");

    public TabProdukt() {
        CustomGridPane pane = new CustomGridPane();
        pane.add(lswFærdigProdukt, 0, 0);
        lswFærdigProdukt.getItems().setAll(Storage.getFærdigeProdukter());
        Button btnOpretProdukt = new Button("Opret Produkt");
        pane.add(btnOpretProdukt, 3, 0);
        btnOpretProdukt.setOnAction(e -> openOpretProdukt());
        pane.add(btnUpdate, 2, 0);
        btnUpdate.setOnAction(e -> updateFields());

        Button btnCreateProduktView = new Button("Opret Produkt 2");
        btnCreateProduktView.setOnAction(e -> openCreateProductView());
        pane.add(btnCreateProduktView, 4, 0);

        this.setCenter(pane);
    }

    private void openCreateProductView() {

        ProductView productView = new ProductView(this);
        productView.showAndWait();
    }



    private void openOpretProdukt() {
        VindueOpretProdukt vindueOpretProdukt = new VindueOpretProdukt(this);
        vindueOpretProdukt.showAndWait();
    }

    public void updateFields() {
        lswFærdigProdukt.getItems().setAll(Storage.getFærdigeProdukter());
    }
}
