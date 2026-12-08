package se.yrgo.isbntools;

import org.junit.jupiter.api.Test;
import se.yrgo.isbntools.model.Card;
import se.yrgo.isbntools.model.Rank;
import se.yrgo.isbntools.model.Suit;

import static org.junit.jupiter.api.Assertions.*;

class CardTest {

    @Test
    void shouldCreateCard() {
        Card card = new Card(Rank.ACE, Suit.SPADES);

        assertEquals(Rank.ACE, card.getRank());
        assertEquals(Suit.SPADES, card.getSuit());
    }

    @Test
    void toStringShouldShowSymbolAndSuit() {
        Card card = new Card(Rank.ACE, Suit.SPADES);

        assertEquals("A of SPADES", card.toString());
    }

    @Test
    void nullRankShouldThrow() {
        assertThrows(IllegalArgumentException.class,
                () -> new Card(null, Suit.SPADES));
    }

    @Test
    void nullSuitShouldThrow() {
        assertThrows(IllegalArgumentException.class,
                () -> new Card(Rank.ACE, null));
    }
}