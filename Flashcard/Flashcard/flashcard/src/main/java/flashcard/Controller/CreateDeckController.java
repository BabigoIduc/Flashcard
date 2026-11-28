package flashcard.Controller;

import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.scene.control.TextArea;
import javafx.scene.control.Label;
import javafx.scene.control.Button;

import flashcard.Model.FlashCardApp;

public class CreateDeckController {
    @FXML
    private TextField nameField;
    @FXML
    private TextArea descriptionArea;
    @FXML
    private Label errorLabel;
    @FXML
    private Button cancelButton, createButton;
    private FlashCardApp app;

    /** Called by DeckListController right after the FXML is loaded. */
    public void setModel(FlashCardApp app) {
        this.app = app;
    }

    @FXML
    private void initialize() {
        // hide the red message as soon as the user starts typing again
        nameField.textProperty().addListener((obs, oldText, newText) -> hideError());
    }

    @FXML
    private void onCreate(ActionEvent event) throws IOException {
        String name = nameField.getText().trim();
        String desc = descriptionArea.getText().trim();
        if (name.isEmpty()) {
            showError("Please enter a deck name.");
            return;
        }
        if (!app.createDeck(name, desc)) {
            showError("A deck with this name already exists.");
            return;
        }
        app.saveDecks();

        closeWindow();
    }

    @FXML
    private void onCancel(ActionEvent event) throws IOException {
        closeWindow();
    }

    private void showError(String message) {
        errorLabel.setText(message);
        errorLabel.setVisible(true);
        errorLabel.setManaged(true);
    }

    private void hideError() {
        errorLabel.setVisible(false);
        errorLabel.setManaged(false);
    }

    private void closeWindow() {
        ((Stage) createButton.getScene().getWindow()).close();
    }

}
