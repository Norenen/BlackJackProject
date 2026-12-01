package se.yrgo.isbntools;

public class BlackJackGame {

    public static void main(String[] args) {

        Deck deck = new Deck();

        deck.shuffle();

        Card card = deck.drawCard();

        System.out.println(card);

    }
}
