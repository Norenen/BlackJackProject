package se.yrgo.isbntools;

import org.junit.jupiter.api.Test;
import se.yrgo.isbntools.model.Bankroll;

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

    @Test
    public void testZeroStartingBalance() {
        Bankroll bankroll = new Bankroll(0);
        assertEquals(0, bankroll.getBalance(), 0.001);
    }

    @Test
    public void testNonFiniteStartingBalance() {
        assertThrows(IllegalArgumentException.class,
                () -> new Bankroll(Double.NaN));

        assertThrows(IllegalArgumentException.class,
                () -> new Bankroll(Double.POSITIVE_INFINITY));
    }

    @Test
    public void testInvalidBetAmounts() {
        Bankroll bankroll = new Bankroll(1000);

        assertThrows(IllegalArgumentException.class,
                () -> bankroll.placeBet(-100));

        assertThrows(IllegalArgumentException.class,
                () -> bankroll.placeBet(0));

        assertThrows(IllegalArgumentException.class,
                () -> bankroll.placeBet(Double.NaN));

        assertEquals(1000, bankroll.getBalance(), 0.001);
    }

    @Test
    public void testBetEntireBalance() {
        Bankroll bankroll = new Bankroll(1000);

        bankroll.placeBet(1000);

        assertEquals(0, bankroll.getBalance(), 0.001);
    }

    @Test
    public void testInvalidWinningAmounts() {
        Bankroll bankroll = new Bankroll(1000);

        assertThrows(IllegalArgumentException.class,
                () -> bankroll.addWinnings(0));

        assertThrows(IllegalArgumentException.class,
                () -> bankroll.addWinnings(Double.NaN));

        assertThrows(IllegalArgumentException.class,
                () -> bankroll.addWinnings(Double.POSITIVE_INFINITY));

        assertEquals(1000, bankroll.getBalance(), 0.001);
    }

    @Test
    public void testBalanceOverflow() {
        Bankroll bankroll = new Bankroll(Double.MAX_VALUE);

        assertThrows(IllegalArgumentException.class,
                () -> bankroll.addWinnings(Double.MAX_VALUE));

        assertEquals(Double.MAX_VALUE, bankroll.getBalance());
    }
}
