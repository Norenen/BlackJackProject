package se.yrgo.isbntools;

import org.junit.jupiter.api.Test;
import se.yrgo.isbntools.model.Deck;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class DeckTest {

    @Test
    void newDeckShouldHave52Cards() {
        Deck deck = new Deck();

        assertEquals(52, deck.size());
    }

    @Test
    void drawCardShouldRemoveOneCard() {
        Deck deck = new Deck();

        assertNotNull(deck.drawCard());
        assertEquals(51, deck.size());
    }

    @Test
    void allCardsShouldBeUnique() {
        Deck deck = new Deck();
        Set<String> drawn = new HashSet<>();

        for (int i = 0; i < 52; i++) {
            drawn.add(deck.drawCard().toString());
        }

        assertEquals(52, drawn.size());
    }

    @Test
    void shuffleShouldKeepAllCards() {
        Deck deck = new Deck();

        deck.shuffle();

        assertEquals(52, deck.size());
    }

    @Test
    void drawFromEmptyDeckShouldThrow() {
        Deck deck = new Deck();

        for (int i = 0; i < 52; i++) {
            deck.drawCard();
        }

        assertThrows(IllegalStateException.class, deck::drawCard);
    }
}