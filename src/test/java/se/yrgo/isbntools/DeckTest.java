package se.yrgo.isbntools;

import org.junit.jupiter.api.Test;
import se.yrgo.isbntools.model.Deck;

public class DeckTest {

    @Test
    void drawFromEmptyDeckShouldThrow() {
        Deck deck = new Deck();

        for (int i = 0; i < 52; i++) {
            deck.drawCard();
        }

        org.junit.jupiter.api.Assertions.assertThrows(
                IllegalStateException.class, deck::drawCard);
    }
}
