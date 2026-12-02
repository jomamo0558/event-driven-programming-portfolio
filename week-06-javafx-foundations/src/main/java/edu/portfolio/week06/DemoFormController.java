package edu.portfolio.week06;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

/** Controller for the FXML view; sample fields are not credentials and no data is stored. */
public final class DemoFormController {
    @FXML private TextField nameField;
    @FXML private TextField noteField;
    @FXML private Label feedbackLabel;

    private final DemoFormValidator validator = new DemoFormValidator();

    @FXML
    private void handleSubmit() {
        DemoFormValidator.Result result = validator.validate(nameField.getText(), noteField.getText());
        feedbackLabel.setText(switch (result) {
            case COMPLETE -> "Form complete. Nothing was sent or saved.";
            case MISSING_NAME -> "Please enter a display name.";
            case MISSING_NOTE -> "Please enter a short note.";
        });
    }
}
