package gui.util.controls;

import application.model.Aftapning;
import application.model.VæskePåFad;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class AftapningsTableView extends TableView<Aftapning> {
    public AftapningsTableView() {
        TableColumn<Aftapning, Integer> fadnrCol = new TableColumn<>("Fadnr");
        fadnrCol.setCellValueFactory(cellData ->
                new SimpleObjectProperty<>(cellData.getValue().getVæskePåFad().getFad().getFadnr()));
        fadnrCol.setResizable(false);
        fadnrCol.setEditable(false);
        fadnrCol.setPrefWidth(50);

        TableColumn<Aftapning, String> fadtypeCol = new TableColumn<>("Fadtype");
        fadtypeCol.setCellValueFactory(cellData ->
                new SimpleStringProperty(cellData.getValue().getVæskePåFad().getFad().getFadtype()));
        fadtypeCol.setResizable(false);
        fadtypeCol.setResizable(false);
        fadtypeCol.setPrefWidth(85);

        TableColumn<Aftapning, Double> lagringstidCol = new TableColumn<>("Lagringstid (år)");
        lagringstidCol.setCellValueFactory(cellData ->
                new SimpleObjectProperty<>(cellData.getValue().getVæskePåFad().alder()));
        lagringstidCol.setResizable(false);
        lagringstidCol.setEditable(false);
        lagringstidCol.setPrefWidth(120);

        TableColumn<Aftapning, Double> abvCol = new TableColumn<>("ABV (%)");
        abvCol.setCellValueFactory(cellData ->
                new SimpleObjectProperty<>(cellData.getValue().abv() * 100));
        abvCol.setResizable(false);
        abvCol.setEditable(false);
        abvCol.setPrefWidth(55);

        TableColumn<Aftapning, String> destillatBlandingCol = new TableColumn<>("Destillat/Blanding");
        destillatBlandingCol.setCellValueFactory(cellData ->
                new SimpleStringProperty(cellData.getValue().getVæskePåFad().getDestillatBlandning().toString()));
        destillatBlandingCol.setResizable(false);
        destillatBlandingCol.setEditable(false);
        destillatBlandingCol.setPrefWidth(143);

        TableColumn<Aftapning, Double> mængdeCol = new TableColumn<>("Mængde (l)");
        mængdeCol.setCellValueFactory(cellData ->
                new SimpleObjectProperty<>(cellData.getValue().getMængde()));
        mængdeCol.setResizable(false);
        mængdeCol.setEditable(false);
        mængdeCol.setPrefWidth(80);

        this.getColumns().addAll(fadnrCol, fadtypeCol, lagringstidCol, abvCol, destillatBlandingCol, mængdeCol);
    }
}
