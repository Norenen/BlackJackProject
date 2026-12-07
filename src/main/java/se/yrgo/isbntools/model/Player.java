
package se.yrgo.isbntools.model;

/**
 * Represents a player in the Blackjack game.
 * Manages the player's name, hand and bankroll.
 */
public class Player {

    /**
     * The player's name.
     */
    private final String name;

    /**
     * The player's current hand.
     */
    private final Hand hand;

    /**
     * The player's bankroll.
     */
    private final Bankroll bankroll;

    /**
     * Creates a player with a name and starting balance.
     *
     * @param name the player's name
     * @param startingBalance the initial balance
     * @throws IllegalArgumentException if the name is
     *         invalid or the starting balance is invalid
     */
    public Player(String name, double startingBalance) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Ogiltigt namn");
        }

        this.name = name;
        this.hand = new Hand();
        this.bankroll = new Bankroll(startingBalance);
    }

    /**
     * Returns the player's name.
     *
     * @return the player's name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the player's hand.
     *
     * @return the current hand
     */
    public Hand getHand() {
        return hand;
    }

    /**
     * Returns the player's bankroll.
     *
     * @return the player's bankroll
     */
    public Bankroll getBankroll() {
        return bankroll;
    }

    /**
     * Adds a card to the player's hand.
     *
     * @param card the card to add
     * @throws IllegalArgumentException if the card is invalid
     */
    public void addCard(Card card) {
        hand.addCard(card);
    }

    /**
     * Returns the total value of the player's hand.
     *
     * @return the current hand value
     */
    public int getHandValue() {
        return hand.getValue();
    }

    /**
     * Checks whether the player has Blackjack.
     *
     * @return true if the player has Blackjack
     */
    public boolean hasBlackjack() {
        return hand.isBlackjack();
    }

    /**
     * Checks whether the player has exceeded 21.
     *
     * @return true if the player is bust
     */
    public boolean isBust() {
        return hand.isBust();
    }

    /**
     * Clears the player's hand before a new round.
     */
    public void resetHand() {
        hand.clear();
    }

    /**
     * Returns the player's name and hand value.
     *
     * @return a string representation of the player
     */
    @Override
    public String toString() {
        return name + " - Poäng: " + getHandValue();
    }
}
