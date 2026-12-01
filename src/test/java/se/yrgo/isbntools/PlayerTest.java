
package se.yrgo.isbntools;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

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
}
