package se.yrgo.isbntools;

public class Main {
    public static void main(String[] args) {
        GameStatistics stats = new GameStatistics();
        GameMenu game = new GameMenu(stats);
        game.blackJackMenu();
    }
}
