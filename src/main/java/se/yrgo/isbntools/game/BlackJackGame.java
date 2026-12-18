package se.yrgo.isbntools.game;

import se.yrgo.isbntools.model.Card;
import se.yrgo.isbntools.model.Deck;
import se.yrgo.isbntools.model.Hand;
import se.yrgo.isbntools.model.Outcome;

import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Scanner;

/**
 * Manages the flow and rules of a single round of Blackjack via a console interface.
 * Handles dealing cards, natural Blackjack checks, player hit/stand decisions,
 * dealer actions, and determining the final {@link Outcome}.
 * <p>
 * Failures that the game cannot recover from (closed input, empty deck, broken
 * model objects) are reported as a {@link GameException}.
 */
public class BlackJackGame {

    private final Scanner scanner;

    /**
     * Unchecked exception thrown when a round cannot continue,
     * for example if input is closed or the deck runs out of cards.
     */
    public static class GameException extends RuntimeException {
        public GameException(String message, Throwable cause) {
            super(message, cause); // keep the original exception as the cause
        }

        public GameException(String message) {
            super(message);
        }
    }

    /**
     * Constructs a new {@code BlackJackGame} using the specified {@link Scanner}
     * to read player input from the console.
     *
     * @param scanner the {@link Scanner} instance used for user input
     * @throws IllegalArgumentException if {@code scanner} is {@code null}
     */
    public BlackJackGame(Scanner scanner) {
        if (scanner == null) { // fail early instead of a NullPointerException later
            throw new IllegalArgumentException("Scanner must not be null");
        }
        this.scanner = scanner;
    }

    /**
     * Plays one complete round of Blackjack and returns the resulting {@link Outcome} for the player.
     * <p>
     * The round follows standard Blackjack rules:
     * <ul>
     *   <li>Creates and shuffles a fresh {@link Deck}, then deals two cards each to the player and dealer.</li>
     *   <li>Checks for natural Blackjacks before allowing player actions.</li>
     *   <li>Prompts the player to Hit ({@code H}) or Stand ({@code S}) until they stand or bust.</li>
     *   <li>Plays the dealer's turn automatically, drawing cards until reaching a total of at least 17.</li>
     *   <li>Compares final totals to determine the winner.</li>
     * </ul>
     *
     * @return the {@link Outcome} of the round from the player's perspective
     *         ({@link Outcome#BLACKJACK}, {@link Outcome#WIN}, {@link Outcome#LOSS},
     *         {@link Outcome#BUST}, or {@link Outcome#PUSH})
     * @throws GameException if the round cannot be completed (input closed, deck empty, etc.)
     */
    public Outcome playRound() {
        Deck deck = new Deck();
        deck.shuffle();

        Hand player = new Hand();
        Hand dealer = new Hand();

        // Deal two cards each (drawCard is our safe helper, see below)
        player.addCard(drawCard(deck));
        dealer.addCard(drawCard(deck));
        player.addCard(drawCard(deck));
        dealer.addCard(drawCard(deck));

        System.out.println();
        System.out.println("Dealer shows: " + dealer.getCards().get(0) + ", [hidden card]");
        System.out.println("Your hand:    " + player + " (total " + player.getTotal() + ")");

        // Natural blackjack checks
        if (player.isBlackjack() || dealer.isBlackjack()) {
            System.out.println("Dealer's hand: " + dealer + " (total " + dealer.getTotal() + ")");
            if (player.isBlackjack() && dealer.isBlackjack()) {
                System.out.println("Both have BlackJack - Push!");
                return Outcome.PUSH;
            } else if (player.isBlackjack()) {
                System.out.println("BLACKJACK! You win!");
                return Outcome.BLACKJACK;
            } else {
                System.out.println("Dealer has BlackJack. You lose.");
                return Outcome.LOSS;
            }
        }

        // Player's turn
        while (true) {
            String choice = readChoice(); // already trimmed and upper-cased, never null

            if (choice.equals("H")) {
                Card card = drawCard(deck);
                player.addCard(card);
                System.out.println("You drew " + card + ". Your hand: " + player
                        + " (total " + player.getTotal() + ")");
                if (player.isBust()) {
                    System.out.println("BUST! You went over 21.");
                    return Outcome.BUST;
                }
            } else if (choice.equals("S")) {
                break;
            } else {
                System.out.println("Please type H or S.");
            }
        }

        // Dealer's turn: reveal hole card, hit until 17 or higher
        System.out.println();
        System.out.println("Dealer reveals: " + dealer + " (total " + dealer.getTotal() + ")");
        while (dealer.getTotal() < 17) {
            Card card = drawCard(deck);
            dealer.addCard(card);
            System.out.println("Dealer draws " + card + " (total " + dealer.getTotal() + ")");
        }

        // Decide the winner
        int p = player.getTotal();
        int d = dealer.getTotal();
        System.out.println("You: " + p + "  Dealer: " + d);

        if (dealer.isBust()) {
            System.out.println("Dealer busts! You win!");
            return Outcome.WIN;
        } else if (p > d) {
            System.out.println("You win!");
            return Outcome.WIN;
        } else if (p < d) {
            System.out.println("Dealer wins. You lose.");
            return Outcome.LOSS;
        } else {
            System.out.println("Push - it's a tie.");
            return Outcome.PUSH;
        }
    }

    /**
     * Prompts the player and reads one line of input.
     *
     * @return the player's input, trimmed and in upper case
     * @throws GameException if the input stream is closed or has no more lines
     */
    private String readChoice() {
        System.out.print("(H)it or (S)tand? ");
        try {
            return scanner.nextLine().trim().toUpperCase();
        } catch (NoSuchElementException e) {
            // Thrown on end of input (e.g. Ctrl+D / Ctrl+Z) - no more lines to read
            throw new GameException("No more input available, the round was aborted", e);
        } catch (IllegalStateException e) {
            // Thrown if the Scanner has been closed
            throw new GameException("The input scanner is closed", e);
        }
    }

    /**
     * Draws a card and turns low-level failures into a clear {@link GameException}.
     *
     * @param deck the deck to draw from
     * @return the drawn card, never {@code null}
     * @throws GameException if the deck is empty or returns no card
     */
    private Card drawCard(Deck deck) {
        try {
            Card card = deck.drawCard();
            // Objects.requireNonNull throws NullPointerException if the deck gives us null
            return Objects.requireNonNull(card, "Deck returned a null card");
        } catch (IllegalStateException | NoSuchElementException | IndexOutOfBoundsException
                 | NullPointerException e) {
            // Which of these Deck throws depends on how drawCard is implemented
            throw new GameException("Could not draw a card from the deck", e);
        }
    }
}