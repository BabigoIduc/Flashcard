package flashcard.Controller;

import flashcard.Model.Card;
import flashcard.Model.Deck;
import flashcard.Model.FlashCardApp;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;

public class EditCardController {
    @FXML
    private Label deckNameLabel;
    @FXML
    private TextArea frontArea, backArea;
    @FXML
    private Button deleteButton, cancelButton, saveButton;

    private Card currentCard;
    private Deck deck;
    private FlashCardApp app;
    private boolean deleted;

    public void setCard(Card currentCard, Deck deck, FlashCardApp app) {
        this.currentCard = currentCard;
        this.deck = deck;
        this.app = app;
    }

    public void loadCard() {
        deckNameLabel.setText(deck.getName());
        frontArea.setText(currentCard.getQuestion());
        backArea.setText(currentCard.getAnswer());
    }

    /** The study window checks this after the Edit window closes. */
    public boolean isDeleted() {
        return deleted;
    }

    @FXML
    private void onSave(ActionEvent event) {
        String question = frontArea.getText().trim();
        String answer = backArea.getText().trim();
        if (question.isEmpty() || answer.isEmpty()) {
            return;
        }
        currentCard.setQuestion(question);
        currentCard.setAnswer(answer);
        app.saveDecks();
        closeWindow();
    }

    @FXML
    private void onCancel(ActionEvent event) {
        closeWindow(); // nothing changed, nothing saved
    }

    @FXML
    private void onDelete(ActionEvent event) {
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                "Delete this card? This cannot be undone.",
                ButtonType.OK, ButtonType.CANCEL);
        confirm.initOwner(deleteButton.getScene().getWindow());

        if (confirm.showAndWait().orElse(ButtonType.CANCEL) != ButtonType.OK) {
            return; // the user changed their mind
        }

        deck.removeCard(currentCard); // remove it from the deck
        app.saveDecks(); // write Decks.json
        deleted = true;
        closeWindow();
    }

    private void closeWindow() {
        ((Stage) saveButton.getScene().getWindow()).close();
    }
}