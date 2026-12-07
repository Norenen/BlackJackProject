package se.yrgo.isbntools.ui;

/**
 * @author Johan Norén
 * Game Menu for BlackJack
 * 
 */
import se.yrgo.isbntools.model.Outcome;
import se.yrgo.isbntools.game.BlackJackGame;
import se.yrgo.isbntools.statistics.GameStatistics;

import java.util.*;

public class GameMenu {
        // Scanner to read terminal input.
        Scanner scanner = new Scanner(System.in);

        // GameStatistics for calling on the Statistics.
        private final GameStatistics stats;

        // constructor.
        public GameMenu(GameStatistics stats) {
                this.stats = stats;
        }

        // Method for the menu.
        public void blackJackMenu() {
                boolean running = true;

                while (running) {
                        printMenu();
                        String choice = scanner.nextLine().trim();

                        switch (choice) {
                                case "1" -> play();
                                case "2" -> printRules();
                                case "3" -> showStats();
                                case "4" -> {
                                        System.out.println("---------------------------");
                                        System.out.println("Goodbye!");
                                        System.out.println("---------------------------");
                                        running = false;
                                }
                                default -> System.out.println("Invalid input! Try again.");

                        }

                }
        }

        // Method for starting the game.
        private void play() {
                BlackJackGame game = new BlackJackGame(scanner);
                Outcome outcome = game.playRound();
                stats.stats(outcome);
                System.out.println();
        }

        // Method for printing the menu.
        private void printMenu() {

                System.out.println("Welcome to BlackJack! ");
                System.out.println("Make a choice! ");
                System.out.println("1: Play");
                System.out.println("2: Rules");
                System.out.println("3: Show Stats");
                System.out.println("4: Exit");
        }

        // Method for printing the rules.
        private void printRules() {

                System.out.println(
                                "------------------------------------------------------------------------------------------------");
                System.out.println(
                                "Blackjack is a fast, social casino classic where players compete only against the dealer, not each other. The goal is simple: build a hand closer to 21 than the dealer without busting. With quick decisions, flexible Aces, and a mix of luck and strategy, it’s one of the easiest card games to learn - and one of the most replayable. ");
                System.out.println();
                System.out.println("52 cards, no jokers");
                System.out.println("CARD VALUES!");
                System.out.println("Face Cards = 10\r\n" + //
                                "\r\n" + //
                                "Ace = 1 or 11\r\n" + //
                                "\r\n" + //
                                "Number Cards = Pip Value ");
                System.out.println("Hit: Take another card to add to your total\r\n" + //
                                "\r\n" + //
                                "Stand/Stay: Keep your current total. End your turn.");
                System.out.println("Dealer reveals the hole card.\r\n" + //
                                "\r\n" + //
                                "Dealer must hit until reaching 17 or higher.\r\n" + //
                                "\r\n" + //
                                "If the dealer busts (goes over 21), all remaining players win.");
                System.out.println(
                                "------------------------------------------------------------------------------------------------");
        }

        // Method for showing your stats.
        private void showStats() {
                stats.printStats();
        }
}
