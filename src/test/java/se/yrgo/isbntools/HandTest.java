package se.yrgo.isbntools;

import org.junit.jupiter.api.Test;
import se.yrgo.isbntools.model.Card;
import se.yrgo.isbntools.model.Hand;
import se.yrgo.isbntools.model.Rank;
import se.yrgo.isbntools.model.Suit;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Hand class.
 * Tests card values, Blackjack, bust and error handling.
 */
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

    @Test
    public void testNullCard() {
        Hand hand = new Hand();

        assertThrows(IllegalArgumentException.class,
                () -> hand.addCard(null));

        assertEquals(0, hand.getCardCount());
    }

    @Test
    public void testMultipleAces() {
        Hand hand = new Hand();

        hand.addCard(new Card(Rank.ACE, Suit.HEARTS));
        hand.addCard(new Card(Rank.ACE, Suit.SPADES));
        hand.addCard(new Card(Rank.NINE, Suit.CLUBS));

        assertEquals(21, hand.getValue());
        assertFalse(hand.isBust());
        assertFalse(hand.isBlackjack());
    }

    @Test
    public void testSingleAce() {
        Hand hand = new Hand();

        hand.addCard(new Card(Rank.ACE, Suit.HEARTS));

        assertEquals(11, hand.getValue());
    }

    @Test
    public void testTwentyOneIsNotBlackjack() {
        Hand hand = new Hand();

        hand.addCard(new Card(Rank.SEVEN, Suit.HEARTS));
        hand.addCard(new Card(Rank.SEVEN, Suit.SPADES));
        hand.addCard(new Card(Rank.SEVEN, Suit.CLUBS));

        assertEquals(21, hand.getValue());
        assertFalse(hand.isBlackjack());
        assertFalse(hand.isBust());
    }

    @Test
    public void testGetTotal() {
        Hand hand = new Hand();

        hand.addCard(new Card(Rank.TEN, Suit.HEARTS));

        assertEquals(hand.getValue(), hand.getTotal());
    }

    @Test
    public void testGetCards() {
        Hand hand = new Hand();
        Card card = new Card(Rank.TEN, Suit.HEARTS);

        hand.addCard(card);

        assertEquals(1, hand.getCards().size());
        assertEquals(card, hand.getCards().get(0));
    }

    @Test
    public void testCardsCannotBeModified() {
        Hand hand = new Hand();

        hand.addCard(new Card(Rank.TEN, Suit.HEARTS));

        assertThrows(UnsupportedOperationException.class,
                () -> hand.getCards().clear());

        assertEquals(1, hand.getCardCount());
    }

    @Test
    public void testFaceCards() {
        Hand hand = new Hand();

        hand.addCard(new Card(Rank.JACK, Suit.HEARTS));
        hand.addCard(new Card(Rank.QUEEN, Suit.SPADES));
        hand.addCard(new Card(Rank.KING, Suit.CLUBS));

        assertEquals(30, hand.getValue());
        assertTrue(hand.isBust());
    }
}
