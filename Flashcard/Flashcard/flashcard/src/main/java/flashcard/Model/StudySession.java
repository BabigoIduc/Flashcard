package flashcard.Model;

import java.util.ArrayList;
import java.util.List;

public class StudySession {
    private List<Card> cardList;
    private int index = 0;

    public StudySession(Deck deck) {
        this.cardList = new ArrayList<>(deck.getCards());
    }

    public boolean hasNext() {
        return !(this.index + 1 >= cardList.size());
    }

    public Card nextCard() {
        this.index++;
        return cardList.get(this.index);
    }

    public Card currentCard() {
        return cardList.get(this.index);
    }

    public void removeCard() {
        cardList.remove(this.index);
        index--;
    }

    public int getIndex() {
        return this.index;
    }

    public void rateCard(Difficulty difficulty) {
        Card currentCard = currentCard();
        if (difficulty == Difficulty.MEDIUM) {
            cardList.add(currentCard);
        } else if (difficulty == Difficulty.HARD) {
            cardList.add((index + cardList.size()) / 2, currentCard);
        }
    }
}
