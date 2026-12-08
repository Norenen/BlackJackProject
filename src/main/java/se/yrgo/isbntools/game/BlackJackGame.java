package se.yrgo.isbntools.game;

import se.yrgo.isbntools.model.Card;
import se.yrgo.isbntools.model.Deck;
import se.yrgo.isbntools.model.Hand;
import se.yrgo.isbntools.model.Outcome;

import java.util.Scanner;

/**
 * Manages the flow and rules of a single round of Blackjack via a console interface.
 * Handles dealing cards, natural Blackjack checks, player hit/stand decisions,
 * dealer actions, and determining the final {@link Outcome}.
 */
public class BlackJackGame {

    private final Scanner scanner;

    /**
     * Constructs a new {@code BlackJackGame} using the specified {@link Scanner}
     * to read player input from the console.
     *
     * @param scanner the {@link Scanner} instance used for user input
     */
    public BlackJackGame(Scanner scanner) {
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
     */
    public Outcome playRound() {
        Deck deck = new Deck();
        deck.shuffle();

        Hand player = new Hand();
        Hand dealer = new Hand();

        // Deal two cards each
        player.addCard(deck.drawCard());
        dealer.addCard(deck.drawCard());
        player.addCard(deck.drawCard());
        dealer.addCard(deck.drawCard());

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
            System.out.print("(H)it or (S)tand? ");
            String choice = scanner.nextLine().trim().toUpperCase();

            if (choice.equals("H")) {
                Card card = deck.drawCard();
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
            Card card = deck.drawCard();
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
}