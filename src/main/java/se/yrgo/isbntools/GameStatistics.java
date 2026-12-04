package se.yrgo.isbntools;

/**
 * 
 * GameStatistics class for BlackJack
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
        switch (outcome) {
            case WIN -> {
                wins++;
                winStreak++;
                losStreak = 0;
                currentStreak = winStreak;
            }
            case LOSS -> {
                losses++;
                losStreak++;
                winStreak = 0;
                currentStreak = 0;
            }
            case PUSH -> {
                pushes++;
                winStreak = 0;
                losStreak = 0;
                currentStreak = 0;
            }
            case BLACKJACK -> {
                blackjacks++;
                wins++;
                winStreak++;
                losStreak = 0;
                currentStreak = winStreak;
            }
            case BUST -> {
                losses++;
                busts++;
                losStreak++;
                winStreak = 0;
                currentStreak = 0;
            }
        }
        // If your current streak is higher than your best streak, your current streak
        // is your best streak.
        if (bestStreak < currentStreak) {
            bestStreak = currentStreak;
        }
    }

    // <<<<<<<HEAD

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

    // =======>>>>>>>origin/feature/arisa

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
