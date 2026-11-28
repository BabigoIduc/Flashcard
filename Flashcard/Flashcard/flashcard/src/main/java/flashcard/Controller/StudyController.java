package flashcard.Controller;

import java.io.IOException;

import flashcard.Model.Card;
import flashcard.Model.Deck;
import flashcard.Model.FlashCardApp;
import flashcard.Model.StudySession;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.beans.binding.Bindings;

public class StudyController {

    // names must match fx:id in StudyView.fxml
    @FXML
    private Label deckNameLabel, progressLabel, questionLabel, answerLabel, finishedSummaryLabel;
    @FXML
    private VBox answerBox, finishedBox, cardBox;
    @FXML
    private HBox ratingBox;
    @FXML
    private GridPane buttonRow;
    @FXML
    private Button editButton, showAnswerButton, hardButton, mediumButton, easyButton, doneButton, studyAgainButton;
    @FXML
    private ScrollPane cardScroll;

    private Card currentCard;
    private FlashCardApp app;
    private String deckName;
    private StudySession session;
    private Deck deck;
    private int index;

    @FXML
    private void initialize() {
        cardScroll.prefHeightProperty().bind(
                Bindings.min(330, cardBox.heightProperty().add(2)));
    }

    public void setModel(FlashCardApp app) {
        this.app = app;
    }

    public void setDeckName(String deckName) {
        this.deckName = deckName;
    }

    public void loadDeck() {
        this.deck = app.findDeck(deckName);
        session = new StudySession(deck);
        this.currentCard = session.currentCard();
        cardInformation(this.currentCard);
    }

    private void setAnswerVisible(boolean visible) {
        answerBox.setVisible(visible);
        answerBox.setManaged(visible);
        ratingBox.setVisible(visible);
        ratingBox.setManaged(visible);
        showAnswerButton.setVisible(!visible);
        showAnswerButton.setManaged(!visible);
    }

    private void nextCard() {
        if (session.hasNext()) {
            this.currentCard = session.nextCard();
            cardInformation(this.currentCard);
        } else {
            showFinished();
        }

    }

    private void showFinished() {
        finishedSummaryLabel.setText("You studied " + deck.getSize() + " cards.");
        progressLabel.setText("Done");
        show(cardScroll, false);
        show(buttonRow, false);
        show(finishedBox, true);
    }

    private void show(Node node, boolean visible) {
        node.setVisible(visible);
        node.setManaged(visible);
    }

    @FXML
    private void cardInformation(Card currentCard) {
        this.index = session.getIndex() + 1;
        progressLabel.setText(this.index + " of " + deck.getSize());
        deckNameLabel.setText(deckName);
        String question = currentCard.getQuestion();
        questionLabel.setText(question);
        String answer = currentCard.getAnswer();
        answerLabel.setText(answer);
    }

    @FXML
    private void onShowAnswer() {
        setAnswerVisible(true);
    }

    @FXML
    private void onHard() {
        setAnswerVisible(false);
        nextCard();
    }

    @FXML
    private void onMedium() {
        setAnswerVisible(false);
        nextCard();
    }

    @FXML
    private void onEasy() {
        setAnswerVisible(false);
        nextCard();
    }

    @FXML
    private void onStudyAgain() {
        loadDeck();
        show(finishedBox, false);
        show(cardScroll, true);
        show(buttonRow, true);
    }

    @FXML
    private void onDone() {
        ((Stage) doneButton.getScene().getWindow()).close();
    }

    @FXML
    private void onEdit(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/view/EditCardView.fxml"));

        Parent root = loader.load();

        EditCardController controller = loader.getController();
        controller.setCard(currentCard, deck, app); // This must be called
        controller.loadCard();

        Stage window = new Stage();
        window.setTitle("Edit Card");
        window.setScene(new Scene(root));
        window.showAndWait();

        if (controller.isDeleted()) {
            session.removeCard(); // remove from this study round
            setAnswerVisible(false);
            nextCard(); // show the next card, or the finished box if none left
        } else {
            cardInformation(currentCard); // show the edited text
        }

        cardInformation(currentCard);

    }
}