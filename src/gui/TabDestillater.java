package gui;

import application.controller.DestillatController;
import application.model.Destillat;
import application.model.Maltbatch;
import application.model.Medarbejder;
import application.model.RygeMatriale;
import gui.util.controls.CustomGridPane;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.text.DecimalFormat;
import java.time.LocalDate;


public class TabDestillater extends BorderPane {

    private final ListView<Destillat> destillatListView = new ListView<>();
    private final ListView<Maltbatch> maltbatchListView = new ListView<>();
    private final ListView<RygeMatriale> rygeMatrialeListView = new ListView<>();
    private final TextArea destillatInfoTextArea = new TextArea();
    private DestillatController destillatController;

    public TabDestillater() {
        this.destillatController = new DestillatController();
        this.setPadding(new Insets(30));
        CustomGridPane pane = new CustomGridPane();
        pane.setVgap(20);
        ColumnConstraints col1 = new ColumnConstraints(220);
        ColumnConstraints col2 = new ColumnConstraints(160);
        ColumnConstraints col3 = new ColumnConstraints(80);
        ColumnConstraints col4 = new ColumnConstraints();
        col4.setHgrow(Priority.ALWAYS);
        pane.getColumnConstraints().addAll(col1, col2, col3, col4);

        RowConstraints row1 = new RowConstraints(180);
        RowConstraints row2 = new RowConstraints();
        row2.setVgrow(Priority.ALWAYS);
        pane.getRowConstraints().addAll(row1, row2);

        updateDestillatListView();
        destillatListView.getSelectionModel().selectedItemProperty().addListener((observable, ov, nv) -> uddateDestillatInfo());
        VBox destillatVbox = new VBox(5, new Label("Destillater:"), destillatListView);
        pane.add(destillatVbox, 0, 0, 1, 2);

        maltbatchListView.getItems().setAll(destillatController.getMaltbatches());
        VBox maltbatchVBox = new VBox(5, new Label("Maltbatches:"), maltbatchListView);
        pane.add(maltbatchVBox, 1, 0, 2, 1);

        rygeMatrialeListView.getItems().setAll(destillatController.getRygematrialer());
        VBox rygeMatrialeVBox = new VBox(5, new Label("Rygematrialer:"), rygeMatrialeListView);
        pane.add(rygeMatrialeVBox, 1, 1, 2, 1);

        destillatInfoTextArea.setWrapText(true);
        VBox destillatInfoVBox = new VBox(5, new Label("Destillat Info:"), destillatInfoTextArea);
        pane.add(destillatInfoVBox, 3, 0);

        CustomGridPane btnContainer = createButtonContainer();
        pane.add(btnContainer, 3, 1);

        this.setCenter(pane);
    }

    private CustomGridPane createButtonContainer() {
        CustomGridPane pane = new CustomGridPane();
        pane.setPadding(new Insets(23, 0, 0, 0));
        int prefWidth = 205;

        Button btnOpretdestilat = new Button("Opret Nyt Destilat");
        btnOpretdestilat.setPrefWidth(prefWidth);
        btnOpretdestilat.setOnAction(event -> openVindueOpretDestillat());
        pane.add(btnOpretdestilat, 0, 0);

        Button btnOpretMaltbach = new Button("Opret Nyt Maltbach");
        btnOpretMaltbach.setPrefWidth(prefWidth);
        btnOpretMaltbach.setOnAction(event -> openVindueOpretMaltbach());
        pane.add(btnOpretMaltbach, 0, 1);

        Button btnOpretRygematriale = new Button("Opret Nyt Rygematriale");
        btnOpretRygematriale.setPrefWidth(prefWidth);
        pane.add(btnOpretRygematriale, 0, 2);
        btnOpretRygematriale.setOnAction(event -> openVindueOpretRygeMatriale());

        return pane;
    }

    private void openVindueOpretDestillat() {
        VindueOpretDestillat vindueOpretDestillat = new VindueOpretDestillat(destillatController);
        vindueOpretDestillat.showAndWait();
        updateDestillatListView();
    }

    private void updateDestillatListView() {
        destillatListView.getItems().setAll(destillatController.getDestillater());
    }

    private void uddateDestillatInfo() {
        Destillat destillat = getSelectedDestillat();
        StringBuilder builder = new StringBuilder();
        if (destillat != null) {
            builder.append("New Make: " + destillat.getNewMake()).append("\n\n");
            builder.append("Start dato: " + destillat.getStartDato()).append("\n\n");
            builder.append("Slut dato: " + destillat.getSlutDato()).append("\n\n");
            builder.append("Maltbatch: #" + destillat.getMaltbatch().getBatchNummer()).append("\n\n");
            builder.append("Destilleret af: " + destillat.getMedarbejder()).append("\n\n");
            builder.append("Mængde ved oprettelse: " + destillat.getMængde()).append("\n\n");
            DecimalFormat decimalFormat = new DecimalFormat("0.0");
            builder.append("Mængde tilbage: " + decimalFormat.format(destillat.mængdeTilbage())).append("\n\n");
            RygeMatriale rygemateriale = destillat.getRygemateriale();
            String type = rygemateriale == null ? "Ingen" : rygemateriale.type();
            builder.append("Ryge matriale: " + (type == null ? "Ingen" : type)).append("\n\n");
            builder.append("Kommentar: \n" + destillat.getKommentar()).append("\n\n");
        }
        destillatInfoTextArea.setText(builder.toString());
    }

    private Destillat getSelectedDestillat() {
        return destillatListView.getSelectionModel().getSelectedItem();
    }

    private void openVindueOpretMaltbach() {
        VindueOpretMaltBatch vindueOpretMaltBatch = new VindueOpretMaltBatch(destillatController);
        vindueOpretMaltBatch.showAndWait();
        maltbatchListView.getItems().setAll(destillatController.getMaltbatches());
    }

    private void openVindueOpretRygeMatriale() {
        VindueOpretRygeMatriale vindueOpretRygeMatriale = new VindueOpretRygeMatriale(destillatController);
        vindueOpretRygeMatriale.showAndWait();
        rygeMatrialeListView.getItems().setAll(destillatController.getRygematrialer());
    }
}