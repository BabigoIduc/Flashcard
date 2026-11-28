package flashcard.Model;

import java.util.Map;

public interface DeckRepository {

    public void save(Map<String, Deck> decks);

    public Map<String, Deck> load();
}
