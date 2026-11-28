package flashcard.Controller;

import flashcard.Model.*;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.layout.StackPane;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class AuthController {

    @FXML private VBox loginPane;
    @FXML private VBox signUpPane;
    @FXML private VBox dashboardPane;

    @FXML private TextField loginUserField;
    @FXML private PasswordField loginPassField;
    @FXML private Label loginMessageLabel;

    @FXML private TextField signUpUserField;
    @FXML private PasswordField signUpPassField;
    @FXML private PasswordField signUpConfirmField;
    @FXML private Label signUpMessageLabel;

    @FXML private Label welcomeLabel;

    @FXML private StackPane rootPane;

    @FXML
    public void initialize() {
        Image bgImage = new Image(getClass().getResourceAsStream("/view/flashcard.jpg"));

        BackgroundSize bgSize = new BackgroundSize(
                100, 100, true, true, false, true // Auto-covers the entire window at any size
        );

        BackgroundImage background = new BackgroundImage(
                bgImage,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER,
                bgSize
        );

        rootPane.setBackground(new Background(background));
    }
    // Delegate all data & logic to UserManager
    private final UserManager userManager = new UserManager();

    @FXML
    private void handleLogin() {
        String user = loginUserField.getText().trim();
        String pass = loginPassField.getText();

        if (user.isEmpty() || pass.isEmpty()) {
            setMessage(loginMessageLabel, "Please fill in all fields.", true);
            return;
        }

        if (userManager.authenticate(user, pass)) {
            User loggedInUser = userManager.getCurrentUser();

            try {
                DeckRepository userRepo = new UserDeckRepository(loggedInUser, userManager);
                FlashCardApp app = new FlashCardApp(userRepo);

                FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/DeckListView.fxml"));
                Parent root = loader.load();

                DeckListController controller = loader.getController();
                controller.setModel(app);

                Stage stage = (Stage) rootPane.getScene().getWindow();
                stage.setTitle("Flashcards - " + loggedInUser.getUsername());
                stage.setScene(new Scene(root));
            } catch (Exception e) {
                e.printStackTrace();
                setMessage(loginMessageLabel, "Failed to load flashcards.", true);
            }
        } else {
            setMessage(loginMessageLabel, "Invalid username or password.", true);
        }
    }

    //Sign up is abstract, only call methods without knowing implementation
    @FXML
    private void handleSignUp() {
        String user = signUpUserField.getText().trim();
        String pass = signUpPassField.getText();
        String confirm = signUpConfirmField.getText();

        if (user.isEmpty() || pass.isEmpty() || confirm.isEmpty()) {
            setMessage(signUpMessageLabel, "All fields are required.", true);
        } else if (!pass.equals(confirm)) {
            setMessage(signUpMessageLabel, "Passwords do not match.", true);
        } else if (!userManager.registerUser(user, pass)) { //Encapsulation + Abstraction
            setMessage(signUpMessageLabel, "Username already exists.", true);
        } else {
            setMessage(signUpMessageLabel, "Account created! You can now log in.", false);
            signUpUserField.clear();
            signUpPassField.clear();
            signUpConfirmField.clear();
        }
    }

    @FXML
    private void handleLogout() {
        userManager.logout();
        switchPane(loginPane);
    }

    // ==================== NAVIGATION ====================

    @FXML
    private void showSignUp() {
        loginMessageLabel.setText("");
        switchPane(signUpPane);
    }

    @FXML
    private void showLogin() {
        signUpMessageLabel.setText("");
        switchPane(loginPane);
    }

    private void switchPane(VBox paneToShow) {
        loginPane.setVisible(paneToShow == loginPane);
        signUpPane.setVisible(paneToShow == signUpPane);
        dashboardPane.setVisible(paneToShow == dashboardPane);
    }

    private void setMessage(Label label, String text, boolean isError) {
        label.setText(text);
        label.setTextFill(isError ? Color.CRIMSON : Color.GREEN);
    }
}