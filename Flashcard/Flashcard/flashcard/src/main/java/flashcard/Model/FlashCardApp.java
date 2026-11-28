package flashcard.Model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * FlashCardApp
 */
public class FlashCardApp {
    private Map<String, Deck> deckMap;
    private DeckRepository repository;

    public FlashCardApp(DeckRepository repository) {

        this.repository = repository;
        deckMap = loadDecks();

    }

    public boolean createDeck(String name, String desc) {
        if (deckMap.containsKey(name)) {
            return false; // name already used
        }
        deckMap.put(name, new Deck(name, desc));
        return true;
    }

    public Deck findDeck(String name) {
        return deckMap.get(name);
    }

    public boolean deleteDeck(String name) {
        return deckMap.remove(name) != null;
    }

    public List<String> getDeckNames() {
        return new ArrayList<>(deckMap.keySet());
    }

    public Map<String, Deck> loadDecks() {
        return this.repository.load() == null ? new HashMap<>() : this.repository.load();
    }

    public void saveDecks() {
        this.repository.save(deckMap);
    }
}