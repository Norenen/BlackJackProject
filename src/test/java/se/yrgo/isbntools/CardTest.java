package se.yrgo.isbntools;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import se.yrgo.isbntools.model.Card;
import se.yrgo.isbntools.model.Rank;
import se.yrgo.isbntools.model.Suit;

class CardTest {

    @Test
    void shouldCreateCard() {
        Card card = new Card(Rank.ACE, Suit.SPADES);

        assertEquals(Rank.ACE, card.getRank());
        assertEquals(Suit.SPADES, card.getSuit());
    }
}