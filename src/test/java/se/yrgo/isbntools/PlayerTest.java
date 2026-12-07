
package se.yrgo.isbntools;

import org.junit.jupiter.api.Test;
import se.yrgo.isbntools.model.Card;
import se.yrgo.isbntools.model.Player;
import se.yrgo.isbntools.model.Rank;
import se.yrgo.isbntools.model.Suit;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Player class.
 * Tests player information, hand management,
 * bankroll and error handling.
 */
public class PlayerTest {

    @Test
    public void testPlayerName() {
        Player player = new Player("Anna", 1000);

        assertEquals("Anna", player.getName());
    }

    @Test
    public void testStartingBalance() {
        Player player = new Player("Anna", 1000);

        assertEquals(1000,
                player.getBankroll().getBalance(), 0.001);
    }

    @Test
    public void testAddCard() {
        Player player = new Player("Anna", 1000);

        player.addCard(new Card(Rank.TEN, Suit.HEARTS));

        assertEquals(10, player.getHandValue());
    }

    @Test
    public void testBlackjack() {
        Player player = new Player("Anna", 1000);

        player.addCard(new Card(Rank.ACE, Suit.HEARTS));
        player.addCard(new Card(Rank.KING, Suit.SPADES));

        assertTrue(player.hasBlackjack());
    }

    @Test
    public void testBust() {
        Player player = new Player("Anna", 1000);

        player.addCard(new Card(Rank.KING, Suit.HEARTS));
        player.addCard(new Card(Rank.QUEEN, Suit.SPADES));
        player.addCard(new Card(Rank.FIVE, Suit.CLUBS));

        assertTrue(player.isBust());
    }

    @Test
    public void testResetHand() {
        Player player = new Player("Anna", 1000);

        player.addCard(new Card(Rank.TEN, Suit.HEARTS));
        player.resetHand();

        assertEquals(0, player.getHandValue());
        assertEquals(0, player.getHand().getCardCount());
    }

    @Test
    public void testNullName() {
        assertThrows(IllegalArgumentException.class,
                () -> new Player(null, 1000));
    }

    @Test
    public void testEmptyName() {
        assertThrows(IllegalArgumentException.class,
                () -> new Player("", 1000));
    }

    @Test
    public void testBlankName() {
        assertThrows(IllegalArgumentException.class,
                () -> new Player("   ", 1000));
    }

    @Test
    public void testInvalidStartingBalance() {
        assertThrows(IllegalArgumentException.class,
                () -> new Player("Anna", -100));
    }

    @Test
    public void testNullCard() {
        Player player = new Player("Anna", 1000);

        assertThrows(IllegalArgumentException.class,
                () -> player.addCard(null));

        assertEquals(0, player.getHand().getCardCount());
    }

    @Test
    public void testEmptyHand() {
        Player player = new Player("Anna", 1000);

        assertEquals(0, player.getHandValue());
        assertFalse(player.hasBlackjack());
        assertFalse(player.isBust());
    }

    @Test
    public void testResetHandKeepsBalance() {
        Player player = new Player("Anna", 1000);

        player.getBankroll().placeBet(200);
        player.addCard(new Card(Rank.TEN, Suit.HEARTS));
        player.resetHand();

        assertEquals(0, player.getHandValue());
        assertEquals(800,
                player.getBankroll().getBalance(), 0.001);
    }

    @Test
    public void testToString() {
        Player player = new Player("Anna", 1000);

        assertEquals("Anna - Poäng: 0", player.toString());
    }
}
