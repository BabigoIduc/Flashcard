package flashcard.Model;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;
import java.io.File;
import java.util.HashMap;
import java.io.IOException;
import java.util.Map;

public class TextFileDeckRepository implements DeckRepository {
    private String filePath = "Decks.json";
    private final ObjectMapper mapper = new ObjectMapper();

    public TextFileDeckRepository() {

    }

    public void save(Map<String, Deck> decks) {
        try {
            mapper.writerWithDefaultPrettyPrinter()
                    .writeValue(new File(filePath), decks);

            System.out.println("Decks saved successfully!");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public Map<String, Deck> load() {
        File file = new File(filePath);
        try {
            if (!file.exists()) {
                return new HashMap<>();
            }
            return mapper.readValue(file, new TypeReference<Map<String, Deck>>() {
            });

        } catch (IOException e) {
            e.printStackTrace();
            return new HashMap<>();
        }
    }

}
