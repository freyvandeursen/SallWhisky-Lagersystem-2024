package gui;

import application.model.Destillat;
import application.model.Medarbejder;
import application.model.Påfyldning;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import storage.Storage;


public class TabMedarbejder extends GridPane {

    ListView<Medarbejder> lswMedarbejdere = new ListView();
    ListView<Påfyldning> lswPåfyldningerAfMedarbejder = new ListView<>();
    ListView<Destillat> lswDestillaterAfMedarbejder = new ListView<>();

    public TabMedarbejder() {
        setPadding(new Insets(20, 20, 20, 20));
        setHgap(10);
        setVgap(10);

        Label lbMedarbejdere = new Label("Medarbejdere: ");
        add(lbMedarbejdere, 0, 0);
        lswMedarbejdere.getItems().setAll(Storage.getMedarbejdere());
        lswMedarbejdere.setOnMouseClicked(e -> updateFields());
        add(lswMedarbejdere, 0, 1, 1, 3);

        Label lbPåfyldninger = new Label("Medarbejderens påfyldninger: ");
        add(lbPåfyldninger, 1, 0);
        add(lswPåfyldningerAfMedarbejder, 1, 1);

        Label lbDestilater = new Label("Medarbejderens destillater: ");
        add(lbDestilater, 1, 2);
        add(lswDestillaterAfMedarbejder, 1, 3);

        Button btnOpretMedarbejder = new Button("Opret medarbejder");
        add(btnOpretMedarbejder, 2, 3);


    }

    private void updateFields() {
        if (lswMedarbejdere.getSelectionModel().getSelectedItem() != null) {
            if (lswMedarbejdere.getSelectionModel().getSelectedItem().getPåfyldninger() != null)
                lswPåfyldningerAfMedarbejder.getItems().setAll(lswMedarbejdere.getSelectionModel().getSelectedItem().getPåfyldninger());
            if (lswMedarbejdere.getSelectionModel().getSelectedItem().getDestillater() != null)
                lswDestillaterAfMedarbejder.getItems().setAll(lswMedarbejdere.getSelectionModel().getSelectedItem().getDestillater());
        }
    }


}
