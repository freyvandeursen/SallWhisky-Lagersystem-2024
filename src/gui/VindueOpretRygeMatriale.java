package gui;

import application.controller.DestillatController;
import gui.util.controls.CustomGridPane;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

public class VindueOpretRygeMatriale extends Stage {

    private final TextField txtType = new TextField();
    private final TextField txtOprindelse = new TextField();
    private DestillatController destillatController;
    public VindueOpretRygeMatriale(DestillatController destillatController) {
        this.destillatController = destillatController;
        this.initStyle(StageStyle.UTILITY);
        this.initModality(Modality.APPLICATION_MODAL);
        this.setResizable(false);
        this.setTitle("Opret Rygematriale");
        CustomGridPane pane = createMainLayout();
        pane.setPadding(new Insets(20));
        Scene scene = new Scene(pane);
        this.setScene(scene);
    }

    private CustomGridPane createMainLayout() {
        CustomGridPane pane = new CustomGridPane();

        VBox typeVBox = new VBox(5, new Label("Type:"), txtType);
        pane.add(typeVBox, 0, 0, 2, 1);

        VBox oprindelseVBox = new VBox(5, new Label("Oprindelse:"), txtOprindelse);
        pane.add(oprindelseVBox, 0, 1, 2, 1);

        Button btnAnuller = new Button("Anuller");
        btnAnuller.setOnAction(e -> close());
        pane.add(btnAnuller, 0, 2);
        CustomGridPane.setHalignment(btnAnuller, HPos.LEFT);

        Button btnOpretRygeMatriale = new Button("Opret");
        btnOpretRygeMatriale.setOnAction(e -> opretRygematriale());
        pane.add(btnOpretRygeMatriale, 1, 2);
        CustomGridPane.setHalignment(btnOpretRygeMatriale, HPos.RIGHT);
        return pane;
    }

    private void opretRygematriale() {
        Boolean errorOccured = false;
        String type = txtType.getText();
        if (type.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING, "Du mangler at indtaste en type");
            alert.showAndWait();
            errorOccured = true;
        }

        String oprindelse = txtOprindelse.getText();
        if (oprindelse.isEmpty() && !errorOccured) {
            Alert alert = new Alert(Alert.AlertType.WARNING, "Du mangler at indtaste rygematrialets oprindelse");
            alert.showAndWait();
            errorOccured = true;
        }

        if (!errorOccured) {
            destillatController.opretRygematriale(type, oprindelse);
            close();
        }

    }
}
