package gui;

import application.controller.Controller;
import application.model.Fad;
import application.model.FadStørrelser;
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

import java.util.ArrayList;
import java.util.List;

public class VindueOpretFad extends Stage {
    private final TextField txtLevenrandør = new TextField();
    private final TextField txtOprindelsesLand = new TextField();
    private final TextField txtFadtype = new TextField();
    private final ComboBox<String> fadStørrelserComboBox = new ComboBox<>();
    private final ArrayList<FadStørrelser> sizes = new ArrayList<>(List.of(FadStørrelser.values()));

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
        header.setPadding(new Insets(0, 0, 20, 0));
        header.setAlignment(Pos.BASELINE_LEFT);
        borderPane.setTop(header);

        GridPane container = new GridPane();
        ColumnConstraints col1 = new ColumnConstraints(85);
        col1.setHalignment(HPos.LEFT);
        ColumnConstraints col2 = new ColumnConstraints(85);
        col2.setHalignment(HPos.RIGHT);
        container.setVgap(20);
        container.setHgap(5);
        container.getColumnConstraints().setAll(col1, col2);

        container.add(new VBox(5, new Label("Levenrandør"), txtLevenrandør), 0, 0, 2, 1);

        container.add(new VBox(5, new Label("OprindelsesLand"), txtOprindelsesLand), 0, 1, 2, 1);

        Label lblfadType = new Label("Fadtype");
        container.add(new VBox(3,lblfadType, txtFadtype), 0, 2, 2, 1);

        sizes.forEach(fadStørrelse -> fadStørrelserComboBox.getItems().add(fadStørrelse.getType()));
        fadStørrelserComboBox.getSelectionModel().selectFirst();

        container.add(new VBox(5, new Label("Størrelser"), fadStørrelserComboBox), 0, 3, 2, 1);


        Button btnAnuller = new Button("Anuller");
        btnAnuller.setOnAction(event -> close());
        container.add(btnAnuller, 0, 4);

        Button btnOpretFad = new Button("Registrer fad");
        btnOpretFad.setOnAction(event -> opretFad());
        container.add(btnOpretFad,1,4);

        borderPane.setCenter(container);
    }

    private void opretFad() {
        int index = fadStørrelserComboBox.getSelectionModel().getSelectedIndex();
        double fadStørrelse = sizes.get(index).getSize();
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
            alert = new Alert(Alert.AlertType.INFORMATION, "Fad oprettet med fadnr #" + fad.getFadnr());
            alert.showAndWait();
            close();
        }
    }
}
