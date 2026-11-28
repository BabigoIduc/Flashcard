package flashcard.Controller;

import java.io.IOException;
import flashcard.Model.Deck;
import flashcard.Model.Card;
import flashcard.Model.FlashCardApp;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.ComboBox;
import javafx.stage.Stage;

public class AddCardController {
    @FXML
    private ComboBox<String> deckCombo;
    @FXML
    private TextArea frontArea, backArea;
    @FXML
    private Button closeButton, addButton;

    private FlashCardApp app;

    @FXML
    private void onClose(ActionEvent event) throws IOException {
        closeWindow(closeButton);
    }

    @FXML
    private void onAdd(ActionEvent event) throws IOException {
        String question = frontArea.getText().trim();
        String answer = backArea.getText().trim();
        String deckName = deckCombo.getValue();
        Deck deck = app.findDeck(deckName);
        deck.addCard(new Card(question, answer));
        app.saveDecks();
        closeWindow(addButton);
    }

    public void setModel(FlashCardApp app) {
        this.app = app;
        refresh();
    }

    private void refresh() {
        deckCombo.getItems().setAll(app.getDeckNames());
    }

    private void closeWindow(Button btn) {
        ((Stage) btn.getScene().getWindow()).close();
    }
}
