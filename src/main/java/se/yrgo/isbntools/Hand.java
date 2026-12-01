package se.yrgo.isbntools;

import java.util.ArrayList;
import java.util.List;

/**
 * A hand of cards (used for both the player and the dealer).
 */
public class Hand {

    private final List<Card> cards = new ArrayList<>();

    public void addCard(Card card) {
        cards.add(card);
    }

    public List<Card> getCards() {
        return cards;
    }

    // Counts every Ace as 11, then turns Aces into 1 while the hand is over 21.
    public int getTotal() {
        int total = 0;
        int aces = 0;
        for (Card card : cards) {
            total += card.getRank().getValue();
            if (card.getRank() == Rank.ACE) {
                aces++;
            }
        }
        while (total > 21 && aces > 0) {
            total -= 10;
            aces--;
        }
        return total;
    }

    // Blackjack = exactly two cards worth 21.
    public boolean isBlackjack() {
        return cards.size() == 2 && getTotal() == 21;
    }

    public boolean isBust() {
        return getTotal() > 21;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < cards.size(); i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(cards.get(i));
        }
        return sb.toString();
    }
}