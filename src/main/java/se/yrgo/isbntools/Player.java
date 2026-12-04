package se.yrgo.isbntools;

public class Player {

    private String name;
    private Hand hand;
    private Bankroll bankroll;

    // Skapar en spelare
    public Player(String name, double startingBalance) {
        this.name = name;
        this.hand = new Hand();
        this.bankroll = new Bankroll(startingBalance);
    }

    // Hämtar spelarens namn
    public String getName() {
        return name;
    }

    // Hämtar spelarens hand
    public Hand getHand() {
        return hand;
    }

    // Hämtar spelarens saldo
    public Bankroll getBankroll() {
        return bankroll;
    }

    // Lägger till ett kort i spelarens hand
    public void addCard(Card card) {
        hand.addCard(card);
    }

    // Hämtar spelarens poäng
    public int getHandValue() {
        return hand.getValue();
    }

    // Kontrollerar Blackjack
    public boolean hasBlackjack() {
        return hand.isBlackjack();
    }

    // Kontrollerar om spelaren har över 21
    public boolean isBust() {
        return hand.isBust();
    }

    // Tömmer handen inför nästa runda
    public void resetHand() {
        hand.clear();
    }

    @Override
    public String toString() {
        return name + " - Poäng: " + getHandValue();
    }
}
