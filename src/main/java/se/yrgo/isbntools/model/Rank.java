package se.yrgo.isbntools.model;

/**
 * Represents the thirteen standard playing card ranks in Blackjack,
 * each associated with a display symbol and a point value.
 */
public enum Rank {

    /** Ace, represented by {@code "A"} with a default point value of 11. */
    ACE("A", 11),
    /** Two, represented by {@code "2"} with a point value of 2. */
    TWO("2", 2),
    /** Three, represented by {@code "3"} with a point value of 3. */
    THREE("3", 3),
    /** Four, represented by {@code "4"} with a point value of 4. */
    FOUR("4", 4),
    /** Five, represented by {@code "5"} with a point value of 5. */
    FIVE("5", 5),
    /** Six, represented by {@code "6"} with a point value of 6. */
    SIX("6", 6),
    /** Seven, represented by {@code "7"} with a point value of 7. */
    SEVEN("7", 7),
    /** Eight, represented by {@code "8"} with a point value of 8. */
    EIGHT("8", 8),
    /** Nine, represented by {@code "9"} with a point value of 9. */
    NINE("9", 9),
    /** Ten, represented by {@code "10"} with a point value of 10. */
    TEN("10", 10),
    /** Jack, represented by {@code "J"} with a point value of 10. */
    JACK("J", 10),
    /** Queen, represented by {@code "Q"} with a point value of 10. */
    QUEEN("Q", 10),
    /** King, represented by {@code "K"} with a point value of 10. */
    KING("K", 10);

    private final String symbol;
    private final int value; // Ace counts as 11 here; Hand lowers it to 1 when needed

    /**
     * Constructs a {@code Rank} constant with the specified display symbol and point value.
     *
     * @param symbol the short display symbol for the rank (e.g., {@code "A"}, {@code "10"}, {@code "K"})
     * @param value  the point value of the rank in Blackjack
     * @throws IllegalArgumentException if the symbol is null or blank, or the value is outside 1-11
     */
    Rank(String symbol, int value) {
        // These checks run when the enum is loaded, so a typo in a constant above is caught at once
        if (symbol == null || symbol.isBlank()) {
            throw new IllegalArgumentException("Rank symbol must not be null or blank");
        }
        if (value < 1 || value > 11) {
            throw new IllegalArgumentException("Rank value must be between 1 and 11, was " + value);
        }
        this.symbol = symbol;
        this.value = value;
    }

    /**
     * Returns the short display symbol of this rank.
     *
     * @return the rank symbol
     */
    public String getSymbol() {
        return symbol;
    }

    /**
     * Returns the default Blackjack point value of this rank.
     * Note that {@link #ACE} returns {@code 11} by default and may be adjusted to {@code 1} during hand evaluation.
     *
     * @return the point value of the rank
     */
    public int getValue() {
        return value;
    }

    /**
     * Finds the rank that has the given display symbol, ignoring case and surrounding spaces.
     *
     * @param symbol the symbol to look up (e.g., {@code "k"} or {@code "10"})
     * @return the matching {@code Rank}
     * @throws IllegalArgumentException if the symbol is {@code null} or matches no rank
     */
    public static Rank fromSymbol(String symbol) {
        if (symbol == null) {
            throw new IllegalArgumentException("Symbol must not be null");
        }
        String wanted = symbol.trim();
        for (Rank rank : values()) { // values() returns all 13 constants
            if (rank.symbol.equalsIgnoreCase(wanted)) {
                return rank;
            }
        }
        throw new IllegalArgumentException("No rank with symbol: " + symbol);
    }
}