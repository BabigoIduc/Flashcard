module flashcard {
    requires javafx.controls;
    requires javafx.fxml;

    exports flashcard;
    exports flashcard.Controller;

    requires com.fasterxml.jackson.databind;

    opens flashcard.Model to com.fasterxml.jackson.databind;
    opens view;
    opens flashcard.Controller to com.fasterxml.jackson.databind, javafx.fxml;
}
