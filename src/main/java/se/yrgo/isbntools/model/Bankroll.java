
package se.yrgo.isbntools.model;

/**
 * Manages the player's balance, bets and winnings
 * in the Blackjack game.
 */
public class Bankroll {

    /**
     * The player's current balance.
     */
    private double balance;

    /**
     * Creates a bankroll with a starting balance.
     *
     * @param startingBalance the initial balance
     * @throws IllegalArgumentException if the balance
     *         is negative or not finite
     */
    public Bankroll(double startingBalance) {
        if (startingBalance < 0 || !Double.isFinite(startingBalance)) {
            throw new IllegalArgumentException("Ogiltigt startsaldo");
        }
        this.balance = startingBalance;
    }

    /**
     * Returns the current balance.
     *
     * @return the player's balance
     */
    public double getBalance() {
        return balance;
    }

    /**
     * Checks whether the player can afford a bet.
     *
     * @param amount the amount to bet
     * @return true if the bet is valid, otherwise false
     */
    public boolean canBet(double amount) {
        return Double.isFinite(amount)
                && amount > 0
                && amount <= balance;
    }

    /**
     * Deducts the bet from the player's balance.
     *
     * @param amount the amount to bet
     * @throws IllegalArgumentException if the bet is invalid
     */
    public void placeBet(double amount) {
        if (!canBet(amount)) {
            throw new IllegalArgumentException("Ogiltig insats");
        }

        balance -= amount;
    }

    /**
     * Adds winnings to the player's balance.
     *
     * @param amount the amount won
     * @throws IllegalArgumentException if the amount is
     *         invalid or causes the balance to overflow
     */
    public void addWinnings(double amount) {
        if (!Double.isFinite(amount) || amount <= 0
                || !Double.isFinite(balance + amount)) {
            throw new IllegalArgumentException("Ogiltig vinst");
        }

        balance += amount;
    }
}
