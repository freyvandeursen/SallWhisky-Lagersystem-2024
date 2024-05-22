package gui.util.controls;

import javafx.scene.control.TabPane;

public class CustomTabPane extends TabPane {
    public CustomTabPane() {
        this.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);
    }
}
