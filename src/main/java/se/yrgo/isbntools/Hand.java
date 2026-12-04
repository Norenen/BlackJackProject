package se.yrgo.isbntools;

import java.util.ArrayList;
import java.util.List;

public class Hand {

    private final List<Card> cards;

    // Skapar en tom hand
    public Hand() {
        cards = new ArrayList<>();
    }

    // Lägger till ett kort
    public void addCard(Card card) {
        cards.add(card);
    }

    // Räknar ut handens totala poäng
    public int getValue() {
        int total = 0;
        int aces = 0;

        for (Card card : cards) {
            switch (card.getRank()) {
                case ACE:
                    total += 11;
                    aces++;
                    break;
                case TWO:
                    total += 2;
                    break;
                case THREE:
                    total += 3;
                    break;
                case FOUR:
                    total += 4;
                    break;
                case FIVE:
                    total += 5;
                    break;
                case SIX:
                    total += 6;
                    break;
                case SEVEN:
                    total += 7;
                    break;
                case EIGHT:
                    total += 8;
                    break;
                case NINE:
                    total += 9;
                    break;
                case TEN:
                case JACK:
                case QUEEN:
                case KING:
                    total += 10;
                    break;
            }
        }

        // Ändrar ess från 11 till 1 vid behov
        while (total > 21 && aces > 0) {
            total -= 10;
            aces--;
        }

        return total;
    }

    // Alternativt metodnamn för kompatibilitet
    public int getTotal() {
        return getValue();
    }

    // Kontrollerar Blackjack
    public boolean isBlackjack() {
        return cards.size() == 2 && getValue() == 21;
    }

    // Kontrollerar om handen har över 21
    public boolean isBust() {
        return getValue() > 21;
    }

    // Tömmer handen
    public void clear() {
        cards.clear();
    }

    // Returnerar antalet kort
    public int getCardCount() {
        return cards.size();
    }

    // Returnerar korten utan att tillåta ändringar
    public List<Card> getCards() {
        return List.copyOf(cards);
    }

    @Override
    public String toString() {
        return cards.toString();
    }
}
