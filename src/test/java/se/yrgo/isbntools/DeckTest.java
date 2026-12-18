package se.yrgo.isbntools;

import org.junit.jupiter.api.Test;
import se.yrgo.isbntools.model.Card;
import se.yrgo.isbntools.model.Deck;
import se.yrgo.isbntools.model.Suit;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the {@link Deck} class, verifying deck initialization,
 * card uniqueness, drawing behavior, shuffling, and empty-deck exception handling.
 */
public class DeckTest {

    /**
     * Helper that draws every card from the deck, in the order they come out.
     */
    private List<Card> drawAll(Deck deck) {
        List<Card> drawn = new ArrayList<>();
        while (!deck.isEmpty()) { // isEmpty() stops us before drawCard() would throw
            drawn.add(deck.drawCard());
        }
        return drawn;
    }

    /**
     * Verifies that a newly created {@link Deck} contains 52 cards.
     */
    @Test
    void newDeckShouldHave52Cards() {
        Deck deck = new Deck();

        assertEquals(52, deck.size());
    }

    /**
     * Verifies that a new deck is not empty.
     */
    @Test
    void newDeckShouldNotBeEmpty() {
        assertFalse(new Deck().isEmpty());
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
        // Set<Card> works because Card now has equals() and hashCode()
        Set<Card> drawn = new HashSet<>(drawAll(deck));

        assertEquals(52, drawn.size());
    }

    /**
     * Verifies that the deck holds 13 cards of each suit.
     */
    @Test
    void deckShouldHave13CardsPerSuit() {
        List<Card> all = drawAll(new Deck());

        for (Suit suit : Suit.values()) {
            long count = all.stream().filter(c -> c.getSuit() == suit).count();
            assertEquals(13, count, "Wrong number of cards for " + suit);
        }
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
     * Verifies that shuffling keeps exactly the same set of cards, only in another order.
     */
    @Test
    void shuffleShouldNotLoseOrDuplicateCards() {
        Set<Card> before = new HashSet<>(drawAll(new Deck()));

        Deck shuffled = new Deck();
        shuffled.shuffle();
        Set<Card> after = new HashSet<>(drawAll(shuffled));

        assertEquals(before, after);
    }

    /**
     * Verifies that shuffling actually changes the order of the cards.
     * (The chance of a shuffle keeping the original order is about 1 in 10^67, so this will not fail by luck.)
     */
    @Test
    void shuffleShouldChangeOrder() {
        List<Card> unshuffled = drawAll(new Deck());

        Deck deck = new Deck();
        deck.shuffle();
        List<Card> shuffled = drawAll(deck);

        assertNotEquals(unshuffled, shuffled); // List equality also compares the order
    }

    /**
     * Verifies that a deck becomes empty after all 52 cards are drawn.
     */
    @Test
    void deckShouldBeEmptyAfterDrawingAllCards() {
        Deck deck = new Deck();

        drawAll(deck);

        assertTrue(deck.isEmpty());
        assertEquals(0, deck.size());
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

    /**
     * Verifies that a failed draw leaves the deck empty and still throws on a second attempt.
     */
    @Test
    void failedDrawShouldNotChangeEmptyDeck() {
        Deck deck = new Deck();
        drawAll(deck);

        assertThrows(IllegalStateException.class, deck::drawCard);
        assertThrows(IllegalStateException.class, deck::drawCard); // still throws the second time
        assertEquals(0, deck.size()); // size must not go negative
    }

    /**
     * Verifies that shuffling an empty deck does not throw.
     */
    @Test
    void shuffleOnEmptyDeckShouldNotThrow() {
        Deck deck = new Deck();
        drawAll(deck);

        assertDoesNotThrow(deck::shuffle);
        assertTrue(deck.isEmpty());
    }
}