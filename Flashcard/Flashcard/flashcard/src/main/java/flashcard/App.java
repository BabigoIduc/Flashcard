package flashcard;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import flashcard.Controller.DeckListController;
import flashcard.Model.DeckRepository;
import flashcard.Model.FlashCardApp;
import flashcard.Model.TextFileDeckRepository;

import java.io.IOException;

/**
 * JavaFX App
 */
public class App extends Application {

    private static Scene scene;
    private FlashCardApp app;
    private DeckRepository repository;

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/view/AuthView.fxml")); // <-- Match your login FXML filename
        Parent root = loader.load();

        stage.setTitle("Flashcard Login");
        stage.setScene(new Scene(root));
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}