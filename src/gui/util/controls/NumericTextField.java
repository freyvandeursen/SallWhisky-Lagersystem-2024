package gui.util.controls;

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

    public double getDoubleValue() {
        double doublevalue = 0.0;
        try {
            doublevalue = Double.parseDouble(this.getText());
        } catch (NumberFormatException e) {

        }
        return doublevalue;
    }
}

