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
        HBox header = new HBox(lblTitel);
        header.setPadding(new Insets(0, 0, 10, 0));
        header.setAlignment(Pos.CENTER);
        borderPane.setTop(header);

        GridPane container = new GridPane();
        container.setVgap(20);
        container.add(new VBox(3, new Label("Levenrandør"), txtLevenrandør), 0, 0);

        container.add(new VBox(3, new Label("OprindelsesLand"), txtOprindelsesLand), 0, 1);

        container.add(new VBox(3, new Label("Fadtype"), txtFadtype), 0, 2);

        cbSizes.getItems().addAll(30.0, 60.0, 100.0, 120.0, 200.0, 250.0);
        cbSizes.getSelectionModel().selectFirst();

        container.add(new VBox(3, new Label("Størrelser"), cbSizes), 0, 3);
        borderPane.setCenter(container);

        Button btnOpretFad = new Button("Registrer fad");
        btnOpretFad.setOnAction(event -> opretFad());
        Button btnAnuller = new Button("Anuller");
        btnAnuller.setOnAction(event -> close());

        GridPane btnContainer = new GridPane();
        ColumnConstraints columnConstraints = new ColumnConstraints();
        columnConstraints.setHgrow(Priority.ALWAYS);
        btnContainer.getColumnConstraints().add(columnConstraints);
        btnContainer.add(btnAnuller, 0, 0);
        btnContainer.add(btnOpretFad, 1, 0);
        container.add(btnContainer, 0, 4);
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
