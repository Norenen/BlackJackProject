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
        // Check each argument separately so the message says exactly what is wrong
        if (rank == null) {
            throw new IllegalArgumentException("Invalid card: rank must not be null");
        }
        if (suit == null) {
            throw new IllegalArgumentException("Invalid card: suit must not be null");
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
        return rank; // safe to return: Rank is an enum, so it cannot be changed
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

    /**
     * Two cards are equal if they have the same rank and suit.
     * Useful for JUnit's {@code assertEquals} and for collections.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true; // same object, no need to compare fields
        }
        if (!(o instanceof Card)) {
            return false; // also covers o == null
        }
        Card other = (Card) o;
        return rank == other.rank && suit == other.suit;
    }

    @Override
    public int hashCode() {
        return 31 * rank.hashCode() + suit.hashCode(); // must match equals()
    }
}