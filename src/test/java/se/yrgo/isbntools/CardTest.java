package se.yrgo.isbntools;

import org.junit.jupiter.api.Test;
import se.yrgo.isbntools.model.Card;
import se.yrgo.isbntools.model.Rank;
import se.yrgo.isbntools.model.Suit;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the {@link Card} class, verifying card creation,
 * string formatting, validation of null constructor arguments,
 * and equality.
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
     * Verifies that every rank and suit combination can be created and formatted.
     */
    @Test
    void shouldCreateAllCombinations() {
        for (Suit suit : Suit.values()) {
            for (Rank rank : Rank.values()) {
                Card card = new Card(rank, suit);

                assertEquals(rank, card.getRank());
                assertEquals(suit, card.getSuit());
                // The expected text is built in the test, not copied from Card's code
                assertEquals(rank.getSymbol() + " of " + suit, card.toString());
            }
        }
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

    /**
     * Verifies that passing {@code null} for both arguments also throws.
     */
    @Test
    void nullRankAndSuitShouldThrow() {
        assertThrows(IllegalArgumentException.class,
                () -> new Card(null, null));
    }

    /**
     * Verifies that the exception message tells which argument was wrong.
     */
    @Test
    void exceptionMessageShouldNameTheNullArgument() {
        // assertThrows returns the exception, so we can inspect its message
        IllegalArgumentException rankEx = assertThrows(IllegalArgumentException.class,
                () -> new Card(null, Suit.SPADES));
        IllegalArgumentException suitEx = assertThrows(IllegalArgumentException.class,
                () -> new Card(Rank.ACE, null));

        assertTrue(rankEx.getMessage().contains("rank"));
        assertTrue(suitEx.getMessage().contains("suit"));
    }

    /**
     * Verifies that two cards with the same rank and suit are equal and have the same hash code.
     */
    @Test
    void cardsWithSameRankAndSuitShouldBeEqual() {
        Card a = new Card(Rank.KING, Suit.HEARTS);
        Card b = new Card(Rank.KING, Suit.HEARTS);

        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode()); // equal objects must have equal hash codes
    }

    /**
     * Verifies that cards differing in rank or suit are not equal.
     */
    @Test
    void cardsWithDifferentRankOrSuitShouldNotBeEqual() {
        Card card = new Card(Rank.KING, Suit.HEARTS);

        assertNotEquals(card, new Card(Rank.QUEEN, Suit.HEARTS)); // different rank
        assertNotEquals(card, new Card(Rank.KING, Suit.CLUBS));   // different suit
    }

    /**
     * Verifies that a card is never equal to {@code null} or to an object of another type.
     */
    @Test
    void cardShouldNotEqualNullOrOtherTypes() {
        Card card = new Card(Rank.ACE, Suit.SPADES);

        assertNotEquals(null, card);
        assertNotEquals("A of SPADES", card); // same text, but a String is not a Card
    }
}