package se.yrgo.isbntools;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import se.yrgo.isbntools.model.Outcome;
import se.yrgo.isbntools.statistics.GameStatistics;

public class GameStatisticsTest {

    @Test
    void shouldStartWithEmptyStatistics() {
        GameStatistics statistics = new GameStatistics();

        assertAll(
                () -> assertEquals(0, statistics.getWins()),
                () -> assertEquals(0, statistics.getLosses()),
                () -> assertEquals(0, statistics.getPushes()),
                () -> assertEquals(0, statistics.getBlackjacks()),
                () -> assertEquals(0, statistics.getWinStreak()),
                () -> assertEquals(0, statistics.getLosStreak()),
                () -> assertEquals(0, statistics.getBusts()),
                () -> assertEquals(0, statistics.getCurrentStreak()),
                () -> assertEquals(0, statistics.getBestStreak()));
    }

    @Test
    void shouldRecordEachOutcome() {
        GameStatistics statistics = new GameStatistics();

        statistics.stats(Outcome.WIN);
        statistics.stats(Outcome.LOSS);
        statistics.stats(Outcome.PUSH);
        statistics.stats(Outcome.BLACKJACK);
        statistics.stats(Outcome.BUST);

        assertAll(
                () -> assertEquals(2, statistics.getWins()),
                () -> assertEquals(2, statistics.getLosses()),
                () -> assertEquals(1, statistics.getPushes()),
                () -> assertEquals(1, statistics.getBlackjacks()),
                () -> assertEquals(1, statistics.getBusts()),
                () -> assertEquals(0, statistics.getCurrentStreak()));
    }

    @Test
    void shouldTrackCurrentAndBestWinStreak() {
        GameStatistics statistics = new GameStatistics();

        statistics.stats(Outcome.WIN);
        statistics.stats(Outcome.WIN);
        statistics.stats(Outcome.LOSS);
        statistics.stats(Outcome.WIN);

        assertEquals(1, statistics.getCurrentStreak());
        assertEquals(2, statistics.getBestStreak());
        assertEquals(1, statistics.getWinStreak());
        assertEquals(0, statistics.getLosStreak());
    }

    @Test
    void shouldCountBlackjackAsAWin() {
        GameStatistics statistics = new GameStatistics();

        statistics.stats(Outcome.BLACKJACK);

        assertAll(
                () -> assertEquals(1, statistics.getBlackjacks()),
                () -> assertEquals(1, statistics.getWins()),
                () -> assertEquals(1, statistics.getCurrentStreak()),
                () -> assertEquals(1, statistics.getWinStreak()),
                () -> assertEquals(0, statistics.getLosStreak()),
                () -> assertEquals(1, statistics.getBestStreak()));
    }

    @Test
    void shouldCountBustAsALoss() {
        GameStatistics statistics = new GameStatistics();

        statistics.stats(Outcome.BUST);

        assertAll(
                () -> assertEquals(1, statistics.getBusts()),
                () -> assertEquals(1, statistics.getLosses()),
                () -> assertEquals(1, statistics.getLosStreak()),
                () -> assertEquals(0, statistics.getCurrentStreak()));
    }
}
