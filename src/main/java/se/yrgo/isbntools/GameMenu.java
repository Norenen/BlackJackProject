package se.yrgo.isbntools;

/**
 * @author Johan Norén
 * Game Menu for BlackJack
 * 
 */
import java.util.*;

public class GameMenu {
        // Scanner to read terminal input.
        Scanner scanner = new Scanner(System.in);

        // Method for the menu.
        public void blackJackMenu() {
                // Prints for menu and choices.
                System.out.println("Welcome to BlackJack! ");
                System.out.println("Make a choice! ");
                System.out.println("1: Play");
                System.out.println("2: Rules");
                System.out.println("3: ");
                System.out.println("4: Exit");
                // Reads the user input.
                String choice = scanner.nextLine().trim();

                if (choice.equals("1")) {
                        // add play method.
                } else if (choice.equals("2")) {
                        System.out.println(
                                        "------------------------------------------------------------------------------------------------");
                        System.out.println(
                                        "Blackjack is a fast, social casino classic where players compete only against the dealer, not each other. The goal is simple: build a hand closer to 21 than the dealer without busting. With quick decisions, flexible Aces, and a mix of luck and strategy, it’s one of the easiest card games to learn - and one of the most replayable. ");
                        System.out.println();
                        System.out.println("52 cards, no jokers");
                        System.out.println("CARD VALUES!");
                        System.out.println(" Face Cards = 10\r\n" + //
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

                        System.out.println("1: Play");
                        System.out.println("3: ");
                        System.out.println("4: Exit");

                        choice = scanner.nextLine();

                } else if (choice.equals("3")) {
                        // add some bullshit.
                } else if (choice.equals("4")) {
                        System.out.println("Exiting BlackJack. Goodbye!");
                        System.exit(0);
                }
        }

}
