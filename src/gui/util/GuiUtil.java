package gui.util;

import javafx.scene.control.ListView;

public class GuiUtil {
    public static <E> E getSelectedItem(ListView<E> listView) {
        return listView.getSelectionModel().getSelectedItem();
    }
}