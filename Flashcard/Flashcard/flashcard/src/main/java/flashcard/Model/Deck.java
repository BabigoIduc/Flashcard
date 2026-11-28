package flashcard.Model;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

public class Deck implements Serializable {
    private String name;
    private String description;
    private List<Card> cards;

    public Deck(String name, String description) {
        this.cards = new ArrayList<>();
        this.name = name;
        this.description = description;

    }

    public Deck() {
        this.cards = new ArrayList<>();
    }

    public List<Card> getCards() {
        return cards;
    }

    public String getName() {
        return this.name;
    }

    public String getDescription() {
        return this.description;
    }

    public void addCard(Card card) {
        this.cards.add(card);
    }

    public Card getCard(int index) {
        return cards.get(index);
    }

    @JsonIgnore
    public int getSize() {
        return cards.size();
    }

    public void editDeckName(String name) {
        this.name = name;
    }

    public void editDeckDesc(String description) {
        this.description = description;
    }

    public void removeCard(Card card) {
        cards.remove(card);
    }

}
