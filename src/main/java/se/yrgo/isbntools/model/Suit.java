package se.yrgo.isbntools.model;

/**
 * Represents the four standard playing card suits.
 */
public enum Suit {
    /** The Hearts suit. */
    HEARTS,
    /** The Diamonds suit. */
    DIAMONDS,
    /** The Clubs suit. */
    CLUBS,
    /** The Spades suit. */
    SPADES;

    /**
     * Finds the suit with the given name, ignoring case and surrounding spaces.
     * Safer than {@link #valueOf(String)}, which is case-sensitive and gives a less helpful message.
     *
     * @param name the suit name to look up (e.g., {@code "hearts"} or {@code " Spades "})
     * @return the matching {@code Suit}
     * @throws IllegalArgumentException if the name is {@code null} or matches no suit
     */
    public static Suit fromName(String name) {
        if (name == null) {
            throw new IllegalArgumentException("Suit name must not be null");
        }
        String wanted = name.trim();
        for (Suit suit : values()) { // values() returns all four constants
            if (suit.name().equalsIgnoreCase(wanted)) {
                return suit;
            }
        }
        throw new IllegalArgumentException("No suit named: " + name);
    }
}