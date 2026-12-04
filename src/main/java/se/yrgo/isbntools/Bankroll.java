package se.yrgo.isbntools;

public class Bankroll {

    private double balance;

    // Skapar ett saldo
    public Bankroll(double startingBalance) {
        if (startingBalance < 0 || !Double.isFinite(startingBalance)) {
            throw new IllegalArgumentException("Ogiltigt startsaldo");
        }
        this.balance = startingBalance;
    }

    // Hämtar nuvarande saldo
    public double getBalance() {
        return balance;
    }

    // Kontrollerar om spelaren har råd
    public boolean canBet(double amount) {
        return Double.isFinite(amount)
                && amount > 0
                && amount <= balance;
    }

    // Drar insatsen från saldot
    public void placeBet(double amount) {
        if (!canBet(amount)) {
            throw new IllegalArgumentException("Ogiltig insats");
        }

        balance -= amount;
    }

    // Betalar ut pengar vid vinst
    public void addWinnings(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException("Ogiltig vinst");
        }

        balance += amount;
    }
}
