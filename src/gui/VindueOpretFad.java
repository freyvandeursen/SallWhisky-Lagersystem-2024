package gui;

import application.controller.Controller;
import application.model.Fad;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

public class VindueOpretFad extends Stage {
    private final TextField txtLevenrandør = new TextField();
    private final TextField txtOprindelsesLand = new TextField();
    private final TextField txtFadtype = new TextField();
    private final ComboBox<Double> cbSizes = new ComboBox<>();

    public VindueOpretFad() {
        this.initStyle(StageStyle.UTILITY);
        this.initModality(Modality.APPLICATION_MODAL);
        this.setResizable(false);

        this.setTitle("Opret Fad");
        BorderPane borderPane = new BorderPane();
        borderPane.setPadding(new Insets(20));
        this.initContent(borderPane);
        Scene scene = new Scene(borderPane);
        this.setScene(scene);
    }

    private void initContent(BorderPane borderPane) {
        Label lblTitel = new Label("Registrer Fad");
        lblTitel.setFont(new Font(24));
        HBox top = new HBox(lblTitel);
        top.setPadding(new Insets(0, 0, 10, 0));
        top.setAlignment(Pos.CENTER);
        borderPane.setTop(top);

        GridPane middle = new GridPane();
        middle.setVgap(10);
        middle.add(new Label("Levenrandør:"), 0, 0);
        middle.add(txtLevenrandør, 0, 1);

        middle.add(new Label("Oprindelsesland:"), 0, 2);
        middle.add(txtOprindelsesLand, 0, 3);

        middle.add(new Label("Fadtype:"), 0, 4);
        middle.add(txtFadtype, 0, 5);

        cbSizes.getItems().addAll(30.0, 60.0, 100.0, 120.0, 200.0, 250.0);
        cbSizes.getSelectionModel().selectFirst();
        middle.add(cbSizes, 0, 6);
        borderPane.setCenter(middle);

        Button btnOpretFad = new Button("Registrer fad");
        btnOpretFad.setOnAction(event -> opretFad());
        Button btnAnuller = new Button("Anuller");
        btnAnuller.setOnAction(event -> close());

        GridPane bottom = new GridPane();
        ColumnConstraints columnConstraints = new ColumnConstraints();
        columnConstraints.setHgrow(Priority.ALWAYS);
        bottom.getColumnConstraints().add(columnConstraints);
        borderPane.setBottom(bottom);
        bottom.setPadding(new Insets(10, 0, 5, 0));
        bottom.add(btnAnuller, 0, 0);
        bottom.add(btnOpretFad, 1, 0);
        bottom.setHalignment(btnAnuller, HPos.LEFT);
        bottom.setHalignment(btnOpretFad, HPos.RIGHT);
    }

    private void opretFad() {
        double fadStørrelse = cbSizes.getSelectionModel().getSelectedItem();
        Alert alert;
        boolean errorOccured = false;

        String levenrandørText = txtLevenrandør.getText();
        if (levenrandørText.isEmpty()) {
            alert = new Alert(Alert.AlertType.WARNING, "Du mangler at vælge en levenrandør");
            alert.showAndWait();
            errorOccured = true;
        }

        String oprindelsesLandText = txtOprindelsesLand.getText();
        if (oprindelsesLandText.isEmpty() && !errorOccured) {
            alert = new Alert(Alert.AlertType.WARNING, "Du mangler at vælge et oprindelsesland");
            alert.showAndWait();
            errorOccured = true;
        }

        String fadtypeText = txtFadtype.getText();
        if (fadtypeText.isEmpty() && !errorOccured) {
            alert = new Alert(Alert.AlertType.WARNING, "Du mangler at vælge en fadtype");
            alert.showAndWait();
            errorOccured = true;
        }

        if (!errorOccured) {
            Fad fad = Controller.opretFad(levenrandørText, oprindelsesLandText, fadtypeText, fadStørrelse);
            alert = new Alert(Alert.AlertType.INFORMATION,"Fad oprettet med fadnr #" + fad.getFadnr());
            alert.showAndWait();
            close();
        }
    }
}
