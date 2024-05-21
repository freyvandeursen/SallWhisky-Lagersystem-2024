package gui;

import gui.VindueOpretDestillat;
import gui.util.controls.CustomTabPane;
import javafx.application.Application;
import javafx.geometry.Side;
import javafx.scene.Scene;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class Startside extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        stage.setTitle("Sall Whiskydestilleri");
        BorderPane pane = new BorderPane();
        this.initContent(pane);

        Scene scene = new Scene(pane);
        stage.setScene(scene);
        stage.setHeight(500);
        stage.setWidth(800);
        stage.show();
    }

    private void initContent(BorderPane pane) {
        TabPane tabPane = initTabPane();
        pane.setCenter(tabPane);
    }

    private CustomTabPane initTabPane() {
        CustomTabPane tabPane = new CustomTabPane();
        tabPane.setSide(Side.LEFT);
        tabPane.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);

        //Lager pane
        Tab tabLager = new Tab("Lager");
        TabLager tabLagerPane = new TabLager();
        tabLager.setContent(tabLagerPane);
        tabPane.getTabs().add(tabLager);
        //Destillat pane
        Tab tabDestillat = new Tab("Destillat");
        TabDestillater tabDestillatpane = new TabDestillater();
        tabDestillat.setContent(tabDestillatpane);
        tabPane.getTabs().add(tabDestillat);
        //Produkt pane
        Tab tabProdukt = new Tab("Produkt");
        TabProdukt tabProduktPane = new TabProdukt();
        tabProdukt.setContent(tabProduktPane);
        tabPane.getTabs().add(tabProdukt);
        //Medarbejder pane
        Tab tabMedarbejder = new Tab("Medarbejder");
        TabMedarbejder tabmedarbejderPane = new TabMedarbejder();
        tabMedarbejder.setContent(tabmedarbejderPane);
        tabPane.getTabs().add(tabMedarbejder);
        return tabPane;
    }
}
