package se.yrgo.isbntools;

import java.util.ArrayList;
import java.util.List;

public class Hand {

    private final List<Card> cards;

    // Skapar en tom hand
    public Hand() {
        cards = new ArrayList<>();
    }

    // Lägger till ett kort i handen
    public void addCard(Card card) {
        cards.add(card);
    }

    // Räknar ut handens totala poäng
    public int getValue() {
        int total = 0;
        int aces = 0;

        for (Card card : cards) {
            total += card.getValue();

            if (card.isAce()) {
                aces++;
            }
        }

        // Ändra ess från 11 till 1 om totalen är över 21
        while (total > 21 && aces > 0) {
            total -= 10;
            aces--;
        }

        return total;
    }

    // Kontrollerar om handen har Blackjack
    public boolean isBlackjack() {
        return cards.size() == 2 && getValue() == 21;
    }

    // Kontrollerar om spelaren har över 21
    public boolean isBust() {
        return getValue() > 21;
    }

    // Tar bort alla kort inför en ny omgång
    public void clear() {
        cards.clear();
    }

    // Returnerar antalet kort i handen
    public int getCardCount() {
        return cards.size();
    }

    // Returnerar korten utan att tillåta ändringar
    public List<Card> getCards() {
        return List.copyOf(cards);
    }

    // Visar korten i handen
    @Override
    public String toString() {
        return cards.toString();
    }
}
