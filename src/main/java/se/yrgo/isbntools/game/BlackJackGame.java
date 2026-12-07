package se.yrgo.isbntools.game;

import se.yrgo.isbntools.model.Outcome;
import se.yrgo.isbntools.model.Card;
import se.yrgo.isbntools.model.Deck;
import se.yrgo.isbntools.model.Hand;

import java.util.Scanner;

/**
 * Plays one round of BlackJack and returns the Outcome for the player.
 */
public class BlackJackGame {

    private final Scanner scanner;

    public BlackJackGame(Scanner scanner) {
        this.scanner = scanner;
    }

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