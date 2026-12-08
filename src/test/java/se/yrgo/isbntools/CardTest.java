package se.yrgo.isbntools;

import org.junit.jupiter.api.Test;
import se.yrgo.isbntools.model.Card;
import se.yrgo.isbntools.model.Rank;
import se.yrgo.isbntools.model.Suit;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the {@link Card} class, verifying card creation,
 * string formatting, and validation of null constructor arguments.
 */
class CardTest {

    /**
     * Verifies that a {@link Card} is created with the expected {@link Rank} and {@link Suit}.
     */
    @Test
    void shouldCreateCard() {
        Card card = new Card(Rank.ACE, Suit.SPADES);

        assertEquals(Rank.ACE, card.getRank());
        assertEquals(Suit.SPADES, card.getSuit());
    }

    /**
     * Verifies that {@link Card#toString()} returns the rank symbol followed by " of " and the suit name.
     */
    @Test
    void toStringShouldShowSymbolAndSuit() {
        Card card = new Card(Rank.ACE, Suit.SPADES);

        assertEquals("A of SPADES", card.toString());
    }

    /**
     * Verifies that passing a {@code null} {@link Rank} to the {@link Card} constructor
     * throws an {@link IllegalArgumentException}.
     */
    @Test
    void nullRankShouldThrow() {
        assertThrows(IllegalArgumentException.class,
                () -> new Card(null, Suit.SPADES));
    }

    /**
     * Verifies that passing a {@code null} {@link Suit} to the {@link Card} constructor
     * throws an {@link IllegalArgumentException}.
     */
    @Test
    void nullSuitShouldThrow() {
        assertThrows(IllegalArgumentException.class,
                () -> new Card(Rank.ACE, null));
    }
}