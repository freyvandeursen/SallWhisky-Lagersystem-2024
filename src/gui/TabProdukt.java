package gui;

import application.controller.FærdigProduktController;
import application.controller.WhiskyHistorikGenerator;
import application.model.FærdigProdukt;
import gui.util.controls.CustomGridPane;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;

import java.text.DecimalFormat;

public class TabProdukt extends BorderPane {

    private final ListView<FærdigProdukt> færdigProduktListView = new ListView<>();
    private final TextArea whiskyHistorikTextArea = new TextArea();
    private final TextArea flaskeInformationTextArea = new TextArea();
    private FærdigProduktController færdigProduktController = new FærdigProduktController();
    private WhiskyHistorikGenerator whiskyHistorikGenerator;

    public TabProdukt() {
        this.setPadding(new Insets(30));
        CustomGridPane pane = new CustomGridPane();
        pane.setVgap(20);
        ColumnConstraints col1 = new ColumnConstraints(240);
        ColumnConstraints col2 = new ColumnConstraints(160);
        ColumnConstraints col3 = new ColumnConstraints(80);
        ColumnConstraints col4 = new ColumnConstraints();
        col4.setHgrow(Priority.ALWAYS);
        pane.getColumnConstraints().addAll(col1, col2, col3, col4);

        RowConstraints row1 = new RowConstraints(180);
        RowConstraints row2 = new RowConstraints();
        row2.setVgrow(Priority.ALWAYS);
        pane.getRowConstraints().addAll(row1, row2);

        færdigProduktListView.getItems().setAll(færdigProduktController.getFærdigeProdukter());
        færdigProduktListView.getSelectionModel().selectedItemProperty().addListener((observable, ov, nv) -> updateFlaskeInfo());
        VBox færdigProduktListeVBox = new VBox(5, new Label("Whisky Produkter:"), færdigProduktListView);
        pane.add(færdigProduktListeVBox, 0, 0, 1, 2);

        whiskyHistorikTextArea.setWrapText(true);
        VBox whiskyHistorikVBox = new VBox(5, new Label("Whisky Historik:"), whiskyHistorikTextArea);
        VBox.setVgrow(whiskyHistorikTextArea, Priority.ALWAYS);
        pane.add(whiskyHistorikVBox, 1, 0, 2, 2);

        flaskeInformationTextArea.setWrapText(true);
        VBox flaskeInformationVBox = new VBox(5, new Label("Flaske Info:"), flaskeInformationTextArea);
        pane.add(flaskeInformationVBox, 3, 0);

        CustomGridPane btnContainer = createButtonContainer();
        pane.add(btnContainer, 3, 1);

        this.setCenter(pane);
    }

    private CustomGridPane createButtonContainer() {
        CustomGridPane pane = new CustomGridPane();
        int prefWidth = 185;

        Button btnOpretFlasker = new Button("Opret Flaske Fyldning");
        btnOpretFlasker.setPrefWidth(prefWidth);
        btnOpretFlasker.setOnAction(e -> openOpretFlaskeVindue(færdigProduktListView.getSelectionModel().getSelectedItem()));
        pane.add(btnOpretFlasker, 0, 0);

        Button btnOpretProdukt = new Button("Opret Færdig Produkt");
        btnOpretProdukt.setPrefWidth(prefWidth);
        btnOpretProdukt.setOnAction(e -> openOpretProduktVindue());
        pane.add(btnOpretProdukt, 0, 1);

        Button btnGenererWhiskyHistorik = new Button("Generer Whisky Historik");
        btnGenererWhiskyHistorik.setOnAction(e -> genererWhiskyHistorik());
        btnGenererWhiskyHistorik.setPrefWidth(prefWidth);
        pane.add(btnGenererWhiskyHistorik, 0, 2);
        return pane;
    }

    private void genererWhiskyHistorik() {
        FærdigProdukt færdigProdukt = færdigProduktListView.getSelectionModel().getSelectedItem();
        Alert alert = new Alert(Alert.AlertType.WARNING, "Du mangler at vælge et produkt");

        if (færdigProdukt != null) {
            whiskyHistorikGenerator = new WhiskyHistorikGenerator(færdigProdukt);
            whiskyHistorikTextArea.setText(whiskyHistorikGenerator.genererWhiskyHistorik());
        } else {
            alert.showAndWait();
        }
    }

    private void updateFlaskeInfo() {
        DecimalFormat decimalFormat = new DecimalFormat("0.0");
        FærdigProdukt færdigProdukt = færdigProduktListView.getSelectionModel().getSelectedItem();
        int antalFlasker = færdigProdukt.fyldteFlasker();
        double mængdeTilbage = færdigProdukt.mængdeTilbage();
        int muligeStandardFlaskeFyldninger = færdigProdukt.muligeFlaskeFyldninger(0.7);

        StringBuilder builder = new StringBuilder();

        builder.append("Antal Flasker: " + antalFlasker).append("\n\n");
        builder.append("Whisky Tilbage: " + decimalFormat.format(mængdeTilbage)).append("\n\n");
        builder.append("Mulige Standard Flasker: " + muligeStandardFlaskeFyldninger).append("\n\n");

        flaskeInformationTextArea.setText(builder.toString());
    }

    public void openOpretFlaskeVindue(FærdigProdukt færdigProdukt) {
        Alert alert = new Alert(Alert.AlertType.WARNING, "Du mangler at vælge produktet, som du ønsker at oprette en flaske fyldning til.");

        if (færdigProdukt != null) {
            VindueOpretFlaskePåfyldning vindueOpretFlaskePåfyldning = new VindueOpretFlaskePåfyldning( færdigProdukt, færdigProduktController);
            vindueOpretFlaskePåfyldning.showAndWait();
            updateFlaskeInfo();
        } else {
            alert.showAndWait();
        }
    }

    private void openOpretProduktVindue() {
        VindueOpretProdukt vindueOpretProdukt = new VindueOpretProdukt(færdigProduktController);
        vindueOpretProdukt.showAndWait();
        updaterProdukter();
    }

    public void updaterProdukter() {
        færdigProduktListView.getItems().setAll(færdigProduktController.getFærdigeProdukter());
    }


}
