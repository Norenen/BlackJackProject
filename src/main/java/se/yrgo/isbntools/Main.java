package se.yrgo.isbntools;

import se.yrgo.isbntools.statistics.GameStatistics;
import se.yrgo.isbntools.ui.GameMenu;

public class Main {
    public static void main(String[] args) {
        GameStatistics stats = new GameStatistics();
        GameMenu game = new GameMenu(stats);
        game.blackJackMenu();
    }
}
