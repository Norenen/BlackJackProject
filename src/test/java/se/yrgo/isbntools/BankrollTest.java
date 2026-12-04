package se.yrgo.isbntools;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BankrollTest {

    @Test
    public void testStartingBalance() {
        Bankroll bankroll = new Bankroll(1000);
        assertEquals(1000, bankroll.getBalance(), 0.001);
    }

    @Test
    public void testCanBet() {
        Bankroll bankroll = new Bankroll(1000);
        assertTrue(bankroll.canBet(200));
        assertFalse(bankroll.canBet(1500));
    }

    @Test
    public void testPlaceBet() {
        Bankroll bankroll = new Bankroll(1000);
        bankroll.placeBet(200);
        assertEquals(800, bankroll.getBalance(), 0.001);
    }

    @Test
    public void testAddWinnings() {
        Bankroll bankroll = new Bankroll(1000);
        bankroll.addWinnings(200);
        assertEquals(1200, bankroll.getBalance(), 0.001);
    }

    @Test
    public void testInvalidBet() {
        Bankroll bankroll = new Bankroll(1000);
        assertThrows(IllegalArgumentException.class,
                () -> bankroll.placeBet(1500));
    }

    @Test
    public void testInvalidStartingBalance() {
        assertThrows(IllegalArgumentException.class,
                () -> new Bankroll(-100));
    }

    @Test
    public void testInvalidWinnings() {
        Bankroll bankroll = new Bankroll(1000);
        assertThrows(IllegalArgumentException.class,
                () -> bankroll.addWinnings(-100));
    }
}
