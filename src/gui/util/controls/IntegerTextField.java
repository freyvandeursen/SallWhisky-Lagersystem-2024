package gui.util.controls;

import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;

import java.util.function.UnaryOperator;
import java.util.regex.Pattern;

public class IntegerTextField extends TextField {
    public IntegerTextField() {
        Pattern pattern = Pattern.compile("-?\\d*");

        TextFormatter<String> textFormatter = new TextFormatter<>((UnaryOperator<TextFormatter.Change>) change -> {
            if (pattern.matcher(change.getControlNewText()).matches()) {
                return change;
            }
            return null;
        });

        this.setTextFormatter(textFormatter);
    }

    public int getIntValue() {
        int intvalue = 0;
        try {
            intvalue = Integer.parseInt(this.getText());
        } catch (NumberFormatException e) {

        }
        return intvalue;
    }
}


