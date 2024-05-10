package gui;

import application.model.Destillat;
import application.model.DestillatAndel;
import application.model.Fad;
import application.model.Medarbejder;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.VPos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

public class VindueOpretPåfyldning extends Stage {
    private Fad fad;
    private final Label lblFadnr = new Label();
    private final TextField txtDestillatTilbage = new TextField();
    private final TextField txtFadPladsTilbage = new TextField();
    private final TextField txtMængde = new TextField();
    private final TextArea txaKommentar = new TextArea();

    private final ListView<Destillat> destillatListView = new ListView<>();
    private final ListView<DestillatAndel> destillatAndelListView = new ListView<>();
    private final ComboBox<Medarbejder> medarbejderComboBox = new ComboBox<>();

    public VindueOpretPåfyldning(Fad fad) {
        this.fad = fad;
        initStage();
        int prefWidth = 470, prefHeight = 500;
        BorderPane borderPane = createMainLayout(470, 500);
        borderPane.setPrefSize(prefWidth, prefHeight);
        Scene scene = new Scene(borderPane, prefWidth, prefHeight);
        this.setScene(scene);
    }

    private void initStage() {
        this.initStyle(StageStyle.UTILITY);
        this.initModality(Modality.APPLICATION_MODAL);
        this.setResizable(false);
        this.setTitle("Registrer påfyldning");
    }

    private BorderPane createMainLayout(int prefWidth, int prefHeight) {
        BorderPane borderPane = new BorderPane();
        borderPane.setPadding(new Insets(20));
        borderPane.setTop(createTopLayout(prefWidth));
        borderPane.setCenter(createCenterLayout(prefWidth));
        return borderPane;
    }

    private GridPane createTopLayout(int prefWidth) {
        GridPane topPane = new GridPane();
        topPane.setPrefWidth(prefWidth);
        ColumnConstraints columnConstraints = new ColumnConstraints();
        columnConstraints.setHgrow(Priority.ALWAYS);
        topPane.getColumnConstraints().addAll(columnConstraints);

        Label lblTitel = new Label("Registrer Påfyldning");
        lblFadnr.setText("Fadnr " + fad.getFadnr() + "#");
        lblTitel.setFont(new Font(24));

        topPane.setHalignment(lblFadnr, HPos.RIGHT);
        topPane.add(lblTitel, 0, 0);
        topPane.setHalignment(lblTitel, HPos.LEFT);
        topPane.add(lblFadnr, 1, 0);
        return topPane;
    }

    private GridPane createCenterLayout(int prefWidth) {
        GridPane centerPane = new GridPane();
        centerPane.setPrefWidth(prefWidth);
        centerPane.setVgap(5);
        centerPane.setHgap(20);
        centerPane.setPadding(new Insets(15, 0, 0, 0));
        centerPane.setGridLinesVisible(true);
        int width = 170;

        GridPane transferContainer = new GridPane();
        transferContainer.setGridLinesVisible(true);
        transferContainer.setPrefSize(60, 200);

        RowConstraints row1 = new RowConstraints();
        row1.setValignment(VPos.TOP);
        RowConstraints row2 = new RowConstraints();
        row2.setVgrow(Priority.ALWAYS);
        transferContainer.getRowConstraints().addAll(row1, row2);

        Button btnTransfer = new Button("->>");
        btnTransfer.setPrefWidth(60);

        Button btnRemove = new Button("<<-");
        btnRemove.setPrefWidth(60);

        VBox transferButtons = new VBox();
        transferButtons.setSpacing(10);
        transferButtons.setAlignment(Pos.BOTTOM_CENTER);
        transferButtons.getChildren().addAll(btnTransfer, btnRemove);

        txtMængde.setPrefWidth(50);
        Label lbltransferAmount = new Label("l.");
        lbltransferAmount.setPadding(new Insets(10, 0, 0, 0));
        lbltransferAmount.setAlignment(Pos.BOTTOM_RIGHT);

        HBox mængdeBox = new HBox(5, txtMængde, lbltransferAmount);

        transferContainer.add(mængdeBox,0,0);
        transferContainer.add(transferButtons, 0, 1);

        destillatListView.setPrefSize(width, 200);
        destillatAndelListView.setPrefSize(width, 200);

        centerPane.add(new Label("Destillater"), 0, 0);
        centerPane.add(destillatListView, 0, 1);

        centerPane.add(transferContainer, 1, 1);

        centerPane.add(new Label("Påfyldninger"), 2, 0);
        centerPane.add(destillatAndelListView, 2, 1);

        txtDestillatTilbage.setPrefWidth(50);
        Label lbldestillatTilbage = new Label("l. tilbage");
        lbldestillatTilbage.setPadding(new Insets(10, 0, 0, 0));
        lbldestillatTilbage.setAlignment(Pos.BOTTOM_RIGHT);
        HBox box1 = new HBox(5, txtDestillatTilbage, lbldestillatTilbage);

        centerPane.add(box1,0,2);

        txtFadPladsTilbage.setPrefWidth(50);
        Label lblPladsTilbage = new Label("l. tilbage på fad");
        lblPladsTilbage.setPadding(new Insets(10, 0, 0, 0));
        lblPladsTilbage.setAlignment(Pos.BOTTOM_RIGHT);
        HBox box2 = new HBox(5, txtFadPladsTilbage, lblPladsTilbage);
        centerPane.add(box2,2,2);
        return centerPane;
    }
}
