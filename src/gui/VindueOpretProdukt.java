package gui;

import application.controller.Controller;
import application.model.*;
import gui.util.controls.NumericTextField;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

public class VindueOpretProdukt extends Stage {

    private ListView<VæskePåFad> lswVæskerSomErWhisky = new ListView<>();
    private ListView<Aftapning> lswAftapninger = new ListView<>();
    private NumericTextField txtLiter = new NumericTextField();
    private NumericTextField txtVand = new NumericTextField();
    private TextArea txaKommentar = new TextArea();
    private Label lblMængde = new Label("Mængde: ");
    private Label lblTotalFlasker = new Label("Flasker: ");
    private Label lblAlkoholProcent = new Label("ABV: ");
    private NumericTextField txtAlkoholProcentVæske = new NumericTextField();
    private TextField txtNavn = new TextField();
    private FærdigProdukt færdigProdukt = Controller.opretFærdigProdukt();
    private TabProdukt tabProdukt;

    public VindueOpretProdukt(TabProdukt tabProdukt) {
        initStage();
        this.tabProdukt = tabProdukt;
        int prefWidth = 480, prefHeight = 540;
        BorderPane borderPane = createMainLayout(prefWidth, prefHeight);
        borderPane.setPrefSize(prefWidth, prefHeight);
        Scene scene = new Scene(borderPane, prefWidth, prefHeight);
        this.setScene(scene);
        this.setOnCloseRequest(event -> {
            event.consume();
            tabProdukt.updateFields();
            this.close();
        });
    }

    private void initStage() {
        this.initStyle(StageStyle.UTILITY);
        this.initModality(Modality.APPLICATION_MODAL);
        this.setResizable(false);
        this.setTitle("Opret Færdig Produkt");
    }

    private BorderPane createMainLayout(int prefWidth, int prefHeight) {
        BorderPane borderPane = new BorderPane();
        borderPane.setPadding(new Insets(20));
        borderPane.setTop(createTopLayout());
        borderPane.setCenter(createCenterLayout());
        borderPane.setBottom(createBottomLayout());
        return borderPane;
    }

    private GridPane createTopLayout() {
        GridPane topPane = new GridPane();
        ColumnConstraints columnConstraints = new ColumnConstraints();
        columnConstraints.setHgrow(Priority.ALWAYS);
        topPane.getColumnConstraints().addAll(columnConstraints);

        Label lblTitel = new Label("Opret Færdig Produkt");
        lblTitel.setFont(new Font(24));

        topPane.add(lblTitel, 0, 0);
        return topPane;
    }

    private GridPane createCenterLayout() {
        GridPane centerPane = new GridPane();
        centerPane.setVgap(5);
        centerPane.setHgap(20);
        centerPane.setVgap(5);
        centerPane.setHgap(20);
        centerPane.setPadding(new Insets(15, 0, 0, 0));
        int widthSide = 170;
        int widthCenter = 60;
        int height = 200;
        GridPane transferContainer = new GridPane();
        transferContainer.setPrefSize(60, 200);

        RowConstraints row1 = new RowConstraints();
        row1.setVgrow(Priority.ALWAYS);
        transferContainer.getRowConstraints().addAll(row1);

        //Textfield i midten
        txtLiter.setPrefWidth(50);
        HBox mængdeBox = new HBox(5, txtLiter, new Label("l."));
        mængdeBox.setAlignment(Pos.BOTTOM_LEFT);

        //Centerknapper
        Button btnTransfer = new Button("Aftap");
        btnTransfer.setPrefWidth(60);
        btnTransfer.setOnAction(e -> addAftapning());

        VBox transferButtons = new VBox(10, mængdeBox, btnTransfer);

        transferContainer.add(transferButtons, 0, 1);

        lswVæskerSomErWhisky.setPrefSize(widthSide, 200);
        lswAftapninger.setPrefSize(widthSide, 200);

        // Tilføjelse af diverse til pane

        //Venstre side
        centerPane.add(new Label("Fade: "), 0, 0);
        centerPane.add(lswVæskerSomErWhisky, 0, 1);
        lswVæskerSomErWhisky.getItems().setAll(Controller.getVæskerSomErWhisky());

        //Midten
        centerPane.add(transferContainer, 1, 1);

        //Højre side
        centerPane.add(new Label("Færdig produkt: "), 2, 0);
        centerPane.add(lswAftapninger, 2, 1);


        //Return
        return centerPane;
    }

    private void removeAftapning() {

    }

    private void addAftapning() {
        Alert alert;
        Boolean errorOccured = false;
        if (txtLiter.getText().isEmpty()) {
            alert = new Alert(Alert.AlertType.WARNING, "Du mangler at vælge mængde for overførsel");
            alert.showAndWait();
            errorOccured = true;
        }
        if (lswVæskerSomErWhisky.getSelectionModel().getSelectedItem() == null && !errorOccured) {
            alert = new Alert(Alert.AlertType.WARNING, "Du mangler at vælge en væske til overførsel");
            alert.showAndWait();
            errorOccured = true;
        }
        if (!errorOccured) {
            try {
                Aftapning aftapning = Controller.opretAftapning(lswVæskerSomErWhisky.getSelectionModel().getSelectedItem(), Double.parseDouble(txtLiter.getText()), færdigProdukt);
            } catch (IllegalArgumentException e) {
                alert = new Alert(Alert.AlertType.WARNING, "Angivet mængde overskrider fadmængde");
                alert.showAndWait();
            }
            updateFields();
        }
    }

    private void updateFields() {
        lswAftapninger.getItems().setAll(færdigProdukt.getAftapninger());
        lblMængde.setText("Mængde: " + færdigProdukt.totalMængde());
        lswVæskerSomErWhisky.getItems().setAll(Controller.getVæskerSomErWhisky());

        if (!txtAlkoholProcentVæske.getText().isEmpty() && !txtVand.getText().isEmpty()) {
            lblAlkoholProcent.setText("ABV: " + Controller.beregnAlkoholProcentPåFærdigtProdukt(færdigProdukt.whiskyMængdeUVand(), Double.parseDouble(txtVand.getText()), Double.parseDouble(txtAlkoholProcentVæske.getText())));
        } else lblAlkoholProcent.setText("ABV: ");

        lblTotalFlasker.setText("Antal flasker: " + færdigProdukt.muligeFlaskeFyldninger(0.70));
    }


    private GridPane createBottomLayout() {
        GridPane bottomPane = new GridPane();
        bottomPane.setVgap(5);
        bottomPane.setHgap(20);
        int height = 90;
        bottomPane.setPrefHeight(height);

        //Opsætning af kommentar felt / højre side
        txaKommentar.setMaxWidth(170);
        txaKommentar.setWrapText(true);
        Button btnOpret = new Button("Færdiggør");
        //btnOpret.setAlignment(Pos.CENTER_LEFT);
        btnOpret.setOnAction(e -> opretFærdigtProdukt());

        //Opsætning af venstre side af bottom
        GridPane leftContainer = new GridPane();
        leftContainer.setPrefHeight(height);
        txtAlkoholProcentVæske.setPrefWidth(170);
        VBox vBoxNavn = new VBox(new Label("Navn: "), txtNavn);
        VBox vBoxAlkohol = new VBox(5, new Label("Målt ABV U/vand:"), txtAlkoholProcentVæske);
        VBox vBoxVandmængde = new VBox(new Label("Vandmængde: "), txtVand);
        VBox vBoxlabels = new VBox(lblMængde,lblAlkoholProcent,lblTotalFlasker);
        int spacing = 8;
        vBoxlabels.setPadding(new Insets(spacing, spacing,spacing,0));
        vBoxNavn.setPadding(new Insets(spacing, spacing, spacing,0));
        vBoxAlkohol.setPadding(new Insets(spacing, spacing,spacing,0));
        vBoxVandmængde.setPadding(new Insets(spacing, spacing,spacing,0));
        txtAlkoholProcentVæske.textProperty().addListener((observable, ov, nv) -> {
            updateFields();
        });
        vBoxAlkohol.setPrefHeight(height);

        //Labels + button under medarbejder combobox

        //LeftContainer add
        leftContainer.add(vBoxNavn,0,1);
        leftContainer.add(vBoxAlkohol, 0, 2);
        leftContainer.add(vBoxVandmængde,0,3);
        leftContainer.add(vBoxlabels,0,4);
        txtVand.textProperty().addListener((observable, ov, nv) -> {
            updateFields();
        });



        //Diverse tilføjelse til pane
        bottomPane.add(leftContainer, 0, 0);
        bottomPane.add(btnOpret, 1, 4);
        return bottomPane;
    }

    private void opretFærdigtProdukt() {
        Alert alert;
        Boolean errorOccured = false;
        if (txtNavn.getText().isEmpty()) {
            alert = new Alert(Alert.AlertType.WARNING, "Du mangler at angive navn");
            alert.showAndWait();
            errorOccured = true;
        }
        if (!errorOccured && lswAftapninger.getItems().isEmpty()) {
            alert = new Alert(Alert.AlertType.WARNING, "Ingen aftapninger tilføjet. \nProduktet blev ikke oprettet.");
            alert.showAndWait();
            errorOccured = true;

            close();
        }
        if (!errorOccured) {
            færdigProdukt = Controller.færdiggørFærdigProdukt(Double.parseDouble(txtVand.getText()), txtNavn.getText(), Controller.beregnAlkoholProcentPåFærdigtProdukt(færdigProdukt.whiskyMængdeUVand(), Double.parseDouble(txtVand.getText()), Double.parseDouble(txtAlkoholProcentVæske.getText())), færdigProdukt);
            Alert infoAlert = new Alert(Alert.AlertType.INFORMATION);
            infoAlert.setTitle("Færdig produkt oprettet");
            String infoString = færdigProdukt.toString();
            infoAlert.setContentText(infoString);
            infoAlert.setResizable(true);
            infoAlert.showAndWait();
            tabProdukt.updateFields();
            close();
        }
    }
}
