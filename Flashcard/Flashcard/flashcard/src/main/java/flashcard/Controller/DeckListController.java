package flashcard.Controller;

import java.io.IOException;

import flashcard.Model.FlashCardApp;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ListView;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

public class DeckListController {

    @FXML
    private ListView<String> deckList;

    private FlashCardApp app;

    public void setModel(FlashCardApp app) {
        this.app = app;
        refresh();
    }

    private void refresh() {
        deckList.getItems().setAll(app.getDeckNames());
    }

    private String getSelectedDeck(ListView<String> deckList) {
        return deckList.getSelectionModel().getSelectedItem();
    }

    @FXML
    private void onAddCard(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/view/AddCardView.fxml"));

        Parent root = loader.load();

        AddCardController controller = loader.getController();
        controller.setModel(app); // This must be called

        Stage window = new Stage();
        window.setTitle("Add Card");
        window.setScene(new Scene(root));
        window.show();
    }

    @FXML
    private void onCreateDeck(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/view/CreateDeckView.fxml"));

        Parent root = loader.load();

        CreateDeckController controller = loader.getController();
        controller.setModel(app); // This must be called

        Stage window = new Stage();
        window.setTitle("Create Deck");
        window.setScene(new Scene(root));
        window.showAndWait(); // waits here until the window closes

        refresh();
    }

    @FXML
    private void onDeleteDeck(ActionEvent event) throws IOException {
        String deckName = getSelectedDeck(deckList);
        app.deleteDeck(deckName);
        app.saveDecks();
        refresh();

    }

    @FXML
    private void onDeckClicked(MouseEvent event) {
        if (event.getClickCount() == 2) {
            String selectedDeck = deckList.getSelectionModel().getSelectedItem();
            if (selectedDeck == null) {
                return;
            }
            try {
                FXMLLoader loader = new FXMLLoader(
                        getClass().getResource("/view/StudyView.fxml"));

                Parent root = loader.load();

                StudyController controller = loader.getController();
                controller.setModel(app);
                controller.setDeckName(selectedDeck);
                controller.loadDeck();

                Stage window = new Stage();
                window.setTitle("Study Deck");
                window.setScene(new Scene(root));
                window.show();

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

}
