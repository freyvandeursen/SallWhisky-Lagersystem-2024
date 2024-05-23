package gui;

import application.controller.DestillatController;
import application.model.Korn;
import application.model.Mark;
import gui.util.controls.CustomGridPane;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

public class VindueOpretMaltBatch extends Stage {

    private final ComboBox<Korn> kornComboBox = new ComboBox<>();
    private final ComboBox<Mark> markComboBox = new ComboBox<>();
    private DestillatController destillatController;

    public VindueOpretMaltBatch(DestillatController destillatController) {
        this.destillatController = destillatController;
        this.initStyle(StageStyle.UTILITY);
        this.initModality(Modality.APPLICATION_MODAL);
        this.setResizable(false);
        this.setTitle("Opret Maltbatch");
        CustomGridPane pane = createMainLayout();
        pane.setPadding(new Insets(20));
        Scene scene = new Scene(pane);
        this.setScene(scene);
    }

    private CustomGridPane createMainLayout() {
        CustomGridPane pane = new CustomGridPane();

        kornComboBox.setPrefWidth(160);
        kornComboBox.getItems().setAll(destillatController.getKorntyper());
        VBox typeVBox = new VBox(5, new Label("Korn Type:"), kornComboBox);
        pane.add(typeVBox, 0, 0, 2, 1);

        markComboBox.setPrefWidth(160);
        markComboBox.getItems().setAll(destillatController.getMarker());
        VBox oprindelseVBox = new VBox(5, new Label("Mark:"), markComboBox);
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
        Korn korn = kornComboBox.getValue();
        if (korn == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING, "Du mangler at vælge en korn type");
            alert.showAndWait();
            errorOccured = true;
        }

        Mark mark = markComboBox.getValue();
        if (mark == null && !errorOccured) {
            Alert alert = new Alert(Alert.AlertType.WARNING, "Du mangler at vælge en mark");
            alert.showAndWait();
            errorOccured = true;
        }

        if (!errorOccured) {
            destillatController.opretMaltbatch(korn, mark);
            close();
        }
    }
}
