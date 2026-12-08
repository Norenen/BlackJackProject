package se.yrgo.isbntools;

import org.junit.jupiter.api.Test;
import se.yrgo.isbntools.model.Deck;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the {@link Deck} class, verifying deck initialization,
 * card uniqueness, drawing behavior, shuffling, and empty-deck exception handling.
 */
public class DeckTest {

    /**
     * Verifies that a newly created {@link Deck} contains 52 cards.
     */
    @Test
    void newDeckShouldHave52Cards() {
        Deck deck = new Deck();

        assertEquals(52, deck.size());
    }

    /**
     * Verifies that {@link Deck#drawCard()} returns a non-null card and reduces the deck size by one.
     */
    @Test
    void drawCardShouldRemoveOneCard() {
        Deck deck = new Deck();

        assertNotNull(deck.drawCard());
        assertEquals(51, deck.size());
    }

    /**
     * Verifies that drawing all 52 cards from a new {@link Deck} produces 52 unique cards.
     */
    @Test
    void allCardsShouldBeUnique() {
        Deck deck = new Deck();
        Set<String> drawn = new HashSet<>();

        for (int i = 0; i < 52; i++) {
            drawn.add(deck.drawCard().toString());
        }

        assertEquals(52, drawn.size());
    }

    /**
     * Verifies that {@link Deck#shuffle()} preserves the total number of cards in the deck.
     */
    @Test
    void shuffleShouldKeepAllCards() {
        Deck deck = new Deck();

        deck.shuffle();

        assertEquals(52, deck.size());
    }

    /**
     * Verifies that calling {@link Deck#drawCard()} on an empty {@link Deck}
     * throws an {@link IllegalStateException}.
     */
    @Test
    void drawFromEmptyDeckShouldThrow() {
        Deck deck = new Deck();

        for (int i = 0; i < 52; i++) {
            deck.drawCard();
        }

        assertThrows(IllegalStateException.class, deck::drawCard);
    }
}