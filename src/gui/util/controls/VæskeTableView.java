package gui.util.controls;

import application.model.VæskePåFad;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.ObservableList;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class VæskeTableView extends TableView<VæskePåFad> {
    public VæskeTableView() {

        TableColumn<VæskePåFad, Integer> fadnrCol = new TableColumn<>("Fadnr");
        fadnrCol.setCellValueFactory(cellData ->
                new SimpleObjectProperty<>(cellData.getValue().getFad().getFadnr()));
        fadnrCol.setResizable(false);
        fadnrCol.setEditable(false);
        fadnrCol.setPrefWidth(50);

        TableColumn<VæskePåFad, String> fadtypeCol = new TableColumn<>("Fadtype");
        fadtypeCol.setCellValueFactory(cellData ->
                new SimpleStringProperty(cellData.getValue().getFad().getFadtype()));
        fadtypeCol.setResizable(false);
        fadtypeCol.setResizable(false);
        fadtypeCol.setPrefWidth(85);

        TableColumn<VæskePåFad, Double> lagringstidCol = new TableColumn<>("Lagringstid (år)");
        lagringstidCol.setCellValueFactory(cellData ->
                new SimpleObjectProperty<>(cellData.getValue().alder()));
        lagringstidCol.setResizable(false);
        lagringstidCol.setEditable(false);
        lagringstidCol.setPrefWidth(120);

        TableColumn<VæskePåFad, Double> abvCol = new TableColumn<>("ABV (%)");
        abvCol.setCellValueFactory(cellData ->
                new SimpleObjectProperty<>(cellData.getValue().abv() * 100));
        abvCol.setResizable(false);
        abvCol.setEditable(false);
        abvCol.setPrefWidth(55);

        TableColumn<VæskePåFad, String> destillatBlandingCol = new TableColumn<>("Væske blanding");
        destillatBlandingCol.setCellValueFactory(cellData ->
                new SimpleStringProperty(cellData.getValue().getDestillatBlandning().toString()));
        destillatBlandingCol.setResizable(false);
        destillatBlandingCol.setEditable(false);
        destillatBlandingCol.setPrefWidth(143);

        TableColumn<VæskePåFad, Double> mængdeCol = new TableColumn<>("Mængde (l)");
        mængdeCol.setCellValueFactory(cellData ->
                new SimpleObjectProperty<>(cellData.getValue().getMængde()));
        mængdeCol.setResizable(false);
        mængdeCol.setEditable(false);
        mængdeCol.setPrefWidth(80);

        this.getColumns().addAll(fadnrCol, fadtypeCol, lagringstidCol, abvCol, destillatBlandingCol, mængdeCol);
    }
}
