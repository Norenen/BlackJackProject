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
        System.out.println("Welcome to BlackJack! ");
        System.out.println("Select a choice! ");
        System.out.println("1: Play");
        System.out.println("2: Rules");
        System.out.println("3: ");
        System.out.println("4: Exit");
        String choice = scanner.nextLine().trim();
        if (choice.equals("1")) {

        } else if (choice.equals("2")) {

        } else if (choice.equals("3")) {

        } else if (choice.equals("4")) {

        }
    }

}
