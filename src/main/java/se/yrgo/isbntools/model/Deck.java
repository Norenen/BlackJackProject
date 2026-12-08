package se.yrgo.isbntools.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents a standard deck of playing cards containing all combinations of {@link Suit} and {@link Rank}.
 * Supports shuffling, drawing cards, and checking the remaining deck size.
 */
public class Deck {

    private final List<Card> cards;

    /**
     * Constructs a new, unshuffled {@code Deck} populated with one {@link Card}
     * for every combination of {@link Suit} and {@link Rank}.
     */
    public Deck() {
        cards = new ArrayList<>();

        for (Suit suit : Suit.values()) {
            for (Rank rank : Rank.values()) {
                cards.add(new Card(rank, suit));
            }
        }
    }

    /**
     * Randomly shuffles the remaining cards in this deck.
     */
    public void shuffle() {
        Collections.shuffle(cards);
    }

    /**
     * Draws and removes the top (last) card from this deck.
     *
     * @return the drawn {@link Card}
     * @throws IllegalStateException if the deck is empty and no cards remain to be drawn
     */
    public Card drawCard() {
        if (cards.isEmpty()) {
            throw new IllegalStateException("The deck is empty!");
        }

        return cards.removeLast();
    }

    /**
     * Returns the number of cards currently remaining in this deck.
     *
     * @return the remaining card count
     */
    public int size() {
        return cards.size();
    }
}