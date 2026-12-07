package se.yrgo.isbntools.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a hand of cards in the Blackjack game.
 * Calculates hand values and checks for Blackjack and bust.
 */
public class Hand {

    /**
     * The cards currently held in the hand.
     */
    private final List<Card> cards;

    /**
     * Creates an empty hand.
     */
    public Hand() {
        cards = new ArrayList<>();
    }

    /**
     * Adds a card to the hand.
     *
     * @param card the card to add
     * @throws IllegalArgumentException if the card or its
     *         rank or suit is null
     */
    public void addCard(Card card) {
        if (card == null || card.getRank() == null
                || card.getSuit() == null) {
            throw new IllegalArgumentException("Ogiltigt kort");
        }

        cards.add(card);
    }

    /**
     * Calculates the total value of the hand.
     * Aces are counted as 11 or 1 to avoid busting
     * whenever possible.
     *
     * @return the total value of the hand
     */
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

        // Reduce the value of Aces when necessary.
        while (total > 21 && aces > 0) {
            total -= 10;
            aces--;
        }

        return total;
    }

    /**
     * Returns the total value of the hand.
     * Maintained for compatibility with the game logic.
     *
     * @return the total value
     */
    public int getTotal() {
        return getValue();
    }

    /**
     * Checks whether the hand contains a natural Blackjack.
     *
     * @return true if two cards have a total value of 21
     */
    public boolean isBlackjack() {
        return cards.size() == 2 && getValue() == 21;
    }

    /**
     * Checks whether the hand exceeds 21.
     *
     * @return true if the hand is bust
     */
    public boolean isBust() {
        return getValue() > 21;
    }

    /**
     * Removes all cards from the hand.
     */
    public void clear() {
        cards.clear();
    }

    /**
     * Returns the number of cards in the hand.
     *
     * @return the number of cards
     */
    public int getCardCount() {
        return cards.size();
    }

    /**
     * Returns an unmodifiable copy of the cards.
     *
     * @return an unmodifiable list of cards
     */
    public List<Card> getCards() {
        return List.copyOf(cards);
    }

    /**
     * Returns a string representation of the hand.
     *
     * @return the cards as a string
     */
    @Override
    public String toString() {
        return cards.toString();
    }
}
