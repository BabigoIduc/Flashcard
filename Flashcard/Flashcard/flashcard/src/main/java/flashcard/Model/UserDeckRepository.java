package flashcard.Model;

import java.util.LinkedHashMap;
import java.util.Map;

public class UserDeckRepository implements DeckRepository {
    private final User currentUser;
    private final UserManager userManager;

    public UserDeckRepository(User currentUser, UserManager userManager) {
        this.currentUser = currentUser;
        this.userManager = userManager;
    }

    @Override
    public Map<String, Deck> load() {
        Map<String, Deck> deckMap = new LinkedHashMap<>();
        if (currentUser.getDeckList() != null) {
            for (Deck deck : currentUser.getDeckList()) {
                deckMap.put(deck.getName(), deck);
            }
        }
        return deckMap;
    }

    @Override
    public void save(Map<String, Deck> decks) {
        currentUser.getDeckList().clear();
        currentUser.getDeckList().addAll(decks.values());
        userManager.saveUsersToFile(); // Matches your exact UserManager method
    }
}