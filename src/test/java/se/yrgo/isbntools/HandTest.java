
package se.yrgo.isbntools;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class HandTest {

    @Test
    public void testEmptyHand() {
        Hand hand = new Hand();

        assertEquals(0, hand.getValue());
    }

    @Test
    public void testAddCard() {
        Hand hand = new Hand();

        hand.addCard(new Card(Rank.TEN, Suit.HEARTS));

        assertEquals(1, hand.getCardCount());
        assertEquals(10, hand.getValue());
    }

    @Test
    public void testBlackjack() {
        Hand hand = new Hand();

        hand.addCard(new Card(Rank.ACE, Suit.HEARTS));
        hand.addCard(new Card(Rank.KING, Suit.SPADES));

        assertEquals(21, hand.getValue());
        assertTrue(hand.isBlackjack());
    }

    @Test
    public void testAceValue() {
        Hand hand = new Hand();

        hand.addCard(new Card(Rank.ACE, Suit.HEARTS));
        hand.addCard(new Card(Rank.KING, Suit.SPADES));
        hand.addCard(new Card(Rank.FIVE, Suit.CLUBS));

        assertEquals(16, hand.getValue());
        assertFalse(hand.isBust());
    }

    @Test
    public void testBust() {
        Hand hand = new Hand();

        hand.addCard(new Card(Rank.KING, Suit.HEARTS));
        hand.addCard(new Card(Rank.QUEEN, Suit.SPADES));
        hand.addCard(new Card(Rank.FIVE, Suit.CLUBS));

        assertTrue(hand.isBust());
    }

    @Test
    public void testClear() {
        Hand hand = new Hand();

        hand.addCard(new Card(Rank.TEN, Suit.HEARTS));
        hand.clear();

        assertEquals(0, hand.getCardCount());
        assertEquals(0, hand.getValue());
    }
}