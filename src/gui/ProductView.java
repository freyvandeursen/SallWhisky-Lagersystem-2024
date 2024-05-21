package gui;

import application.controller.Controller;
import application.model.Aftapning;
import application.model.FærdigProdukt;
import application.model.VæskePåFad;
import gui.util.controls.CustomGridPane;
import gui.util.controls.NumericTextField;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

public class ProductView extends Stage {

    private final ListView<VæskePåFad> lswVæskerSomErWhisky = new ListView<>();
    private final ListView<Aftapning> lswAftapninger = new ListView<>();
    private final NumericTextField txtOvørførsel = new NumericTextField();
    private FærdigProdukt færdigProdukt;

    public ProductView(TabProdukt tabProdukt) {
        færdigProdukt = Controller.opretFærdigProdukt();
        initStage();
        BorderPane borderPane = createMainLayout();
        Scene scene = new Scene(borderPane);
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

    private BorderPane createMainLayout() {
        BorderPane borderPane = new BorderPane();
        borderPane.setTop(createToLayout());
        borderPane.setCenter(createCenterLayout());

        return borderPane;
    }

    private CustomGridPane createToLayout() {
        CustomGridPane pane = new CustomGridPane();
        Label lblTitle = new Label("Registrer Endeligt Produkt");
        HBox top = new HBox(lblTitle);
        top.setAlignment(Pos.BASELINE_CENTER);
        top.setPadding(new Insets(0, 0, 20, 0));
        pane.add(top, 0, 0);
        return pane;
    }

    private CustomGridPane createCenterLayout() {
        CustomGridPane pane = new CustomGridPane();
        lswVæskerSomErWhisky.getItems().setAll(Controller.getVæskerSomErWhisky());
        lswVæskerSomErWhisky.getSelectionModel().selectedItemProperty().addListener((observable, newVæske, oldVæske) -> {
            if (newVæske != null)
                System.out.println(newVæske.getFad().getVæskerPåFad());
        });
        lswVæskerSomErWhisky.setPrefHeight(200);
        pane.add(lswVæskerSomErWhisky, 0, 0, 2, 1);

        Button btnOpretAftapning = new Button("⬇");
        btnOpretAftapning.setOnAction(e -> opretAftapning());
        txtOvørførsel.setPrefWidth(50);
        Button btnSletAftapning = new Button("⬆");
        btnSletAftapning.setOnAction(e -> sletAftapning());
        HBox btnBox = new HBox(10, btnOpretAftapning, txtOvørførsel, btnSletAftapning);
        btnBox.setAlignment(Pos.BASELINE_CENTER);
        pane.add(btnBox, 0, 1,2,1);

        lswAftapninger.getItems().setAll(færdigProdukt.getAftapninger());
        lswAftapninger.setPrefHeight(200);
        pane.add(lswAftapninger, 0, 2, 2, 1);

        return pane;
    }

    private void opretAftapning() {
        try {
            Aftapning aftapning = Controller.opretAftapning(lswVæskerSomErWhisky.getSelectionModel().getSelectedItem(), Double.parseDouble(txtOvørførsel.getText()), færdigProdukt);
            this.updateFeilds();
        } catch (IllegalArgumentException e) {
            Alert alert = new Alert(Alert.AlertType.WARNING, "Angivet mængde overskrider fadmængde");
            alert.showAndWait();
        }
    }

    private void sletAftapning() {
        Aftapning aftapning = lswAftapninger.getSelectionModel().getSelectedItem();
        Controller.fortrydAftapning(færdigProdukt, aftapning);
        this.updateFeilds();
    }

    private void updateFeilds() {
        lswVæskerSomErWhisky.getItems().setAll(Controller.getVæskerSomErWhisky());
        lswAftapninger.getItems().setAll(færdigProdukt.getAftapninger());
    }

}
