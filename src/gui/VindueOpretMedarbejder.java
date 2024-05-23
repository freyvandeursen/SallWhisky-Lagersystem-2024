package gui;

import application.controller.Controller;
import application.model.Medarbejder;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

public class VindueOpretMedarbejder extends Stage {
    TextField txtMedarbejderNavn = new TextField();

    public VindueOpretMedarbejder() {
        this.initStyle(StageStyle.UTILITY);
        this.initModality(Modality.APPLICATION_MODAL);
        this.setResizable(false);
        this.setTitle("Ny medarbejder");
        GridPane pane = new GridPane();
        pane.setPadding(new Insets(20));
        this.initContent(pane);
        Scene scene = new Scene(pane);
        this.setScene(scene);
    }

    private void initContent(GridPane pane) {
        pane.setVgap(10);

        Label lbIndtastNavn = new Label("Indtast navn på den nye medarbejder: ");
        pane.add(lbIndtastNavn, 0, 0);
        pane.add(txtMedarbejderNavn, 0, 1);
        txtMedarbejderNavn.setPrefWidth(100);

        HBox hBox = new HBox();
        Button btnOpretMedarbejder = new Button("Opret medarbejder");
        Button btnAnnuller = new Button("Annuller");
        btnAnnuller.setOnAction(e -> close());
        hBox.getChildren().addAll(btnAnnuller , btnOpretMedarbejder);
        hBox.setSpacing(50);
        pane.add(hBox, 0, 2);

        btnOpretMedarbejder.setOnAction(e -> opretMedarbejder());


    }

    private void opretMedarbejder() {
        boolean errorOccured = false;
        if (txtMedarbejderNavn.getText().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setContentText("Du mangler at indtaste et navn");
            alert.showAndWait();
            errorOccured = true;
        }
        if (!errorOccured) {
            Medarbejder medarbejder = Controller.opretMedarbejder(txtMedarbejderNavn.getText());
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setContentText("Medarbejder oprettet!" + "\nNavn: " + medarbejder.getNavn() + "\nID: " + medarbejder.getId());
            alert.showAndWait();
            close();
        }

    }


}
