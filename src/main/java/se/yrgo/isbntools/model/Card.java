package se.yrgo.isbntools.model;

/**
 * Represents an immutable playing card with a specific {@link Rank} and {@link Suit}.
 */
public class Card {

    private final Rank rank;
    private final Suit suit;

    /**
     * Constructs a new {@code Card} with the specified rank and suit.
     *
     * @param rank the rank of the card (e.g., Ace, King, Ten); must not be {@code null}
     * @param suit the suit of the card (e.g., Hearts, Spades); must not be {@code null}
     * @throws IllegalArgumentException if either {@code rank} or {@code suit} is {@code null}
     */
    public Card(Rank rank, Suit suit) {
        if (rank == null || suit == null) {
            throw new IllegalArgumentException("Ogiltigt kort");
        }
        this.rank = rank;
        this.suit = suit;
    }

    /**
     * Returns the rank of this card.
     *
     * @return the {@link Rank} of the card
     */
    public Rank getRank() {
        return rank;
    }

    /**
     * Returns the suit of this card.
     *
     * @return the {@link Suit} of the card
     */
    public Suit getSuit() {
        return suit;
    }

    /**
     * Returns a string representation of this card in the format "{@code <rank symbol> of <suit>}".
     *
     * @return a formatted string describing the card
     */
    @Override
    public String toString() {
        return rank.getSymbol() + " of " + suit;
    }
}