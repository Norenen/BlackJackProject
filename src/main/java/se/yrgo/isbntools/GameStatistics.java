package se.yrgo.isbntools;

/**
 * @author Johan Norén
 *         GameStatistics class for BlackJack
 */
public class GameStatistics {

    private int wins = 0;
    private int losses = 0;
    private int pushes = 0;
    private int blackjacks = 0;
    private int winStreak = 0;
    private int losStreak = 0;
    private int busts = 0;
    private int currentStreak = 0;
    private int bestStreak = 0;

    /**
     * 
     * @param outcome from Outcome enum.
     */
    public void stats(Outcome outcome) {
        // Switch statement keeping track of statistics.
        switch (outcome) {
            case WIN:
                wins++;
                currentStreak++;
            case LOSS:
                losses++;
                losStreak++;
                currentStreak = 0;
            case PUSH:
                pushes++;
            case BLACKJACK:
                blackjacks++;
                wins++;
                currentStreak++;
            case BUST:
                losses++;
                busts++;
                currentStreak = 0;

        }
        // If your current streak is higher than your best streak, your current streak
        // is your best streak.
        if (bestStreak < currentStreak) {
            bestStreak = currentStreak;
        }
    }

    public int getWins() {
        return wins;
    }

    public int getLosses() {
        return losses;
    }

    public int getPushes() {
        return pushes;
    }

    public int getBlackjacks() {
        return blackjacks;
    }

    public int getWinStreak() {
        return winStreak;
    }

    public int getLosStreak() {
        return losStreak;
    }

    public int getBusts() {
        return busts;
    }

    public int getCurrentStreak() {
        return currentStreak;
    }

    public int getBestStreak() {
        return bestStreak;
    }

    public void printStats() {
        int games = wins + losses + pushes;
        System.out.println("---------- STATS ----------");
        System.out.println("Games played: " + games);
        System.out.println("Wins:         " + wins);
        System.out.println("Losses:       " + losses);
        System.out.println("Pushes:       " + pushes);
        System.out.println("Blackjacks:   " + blackjacks);
        System.out.println("Busts:        " + busts);
        System.out.println("Win streak:   " + currentStreak);
        System.out.println("Best streak:  " + bestStreak);
        System.out.println("---------------------------");
    }

}
