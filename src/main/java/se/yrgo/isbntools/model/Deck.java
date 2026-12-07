package se.yrgo.isbntools.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Deck {

    // The collection of cards
    private final List<Card> cards;

    // Constructor: creates the deck
    public Deck() {
        cards = new ArrayList<>();

        // One card for every combination of suit and rank
        for (Suit suit : Suit.values()) {
            for (Rank rank : Rank.values()) {
                cards.add(new Card(rank, suit));
            }
        }
    }

    // Shuffles the cards
    public void shuffle() {
        Collections.shuffle(cards);
    }

    // Draws and removes one card
    public Card drawCard() {
        if (cards.isEmpty()) {
            throw new IllegalStateException("The deck is empty!");
        }

        return cards.removeLast();
    }

    // Returns the number of cards left
    public int size() {
        return cards.size();
    }
}