package gui.util;

import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.util.converter.DoubleStringConverter;

public class NumericTextField extends TextField {
    public NumericTextField() {
        super();
        TextFormatter<Double> formatter = new TextFormatter<>(new DoubleStringConverter(), 0.0,
                change -> {
                    String newText = change.getControlNewText();
                    if (newText.matches("-?\\d*\\.?\\d*")) { // Regex to match double values
                        return change;
                    }
                    return null;
                });

        this.setTextFormatter(formatter);

        this.setOnMouseClicked(event -> {
            if (!this.getText().isEmpty()) {
                this.clear();
            }
        });
    }
}

