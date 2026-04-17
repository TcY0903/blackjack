package com.github.tcy0903.model.playingcards;

import java.util.ArrayList;
import java.util.Collections;

/**
 * Deck contains playing cards
 */
public class Deck {
	private ArrayList<Card> deck;
	
	/**
	 * Constructor of Deck
	 */
	public Deck() {
		deck = new ArrayList<Card>();
		generateDeck();
	}
	
	/**
	 * Generate a deck of 52 cards
	 */
	public void generateDeck() {
		for(int i=0; i<CardSuit.values().length; i++) {
			for(int j=0; j<CardRank.values().length; j++)
				deck.add(
						new Card(CardSuit.values()[i],CardRank.values()[j]));
		}
		shuffle();
	}
	/**
	 * Shuffle the deck
	 */
	public void shuffle() {
		Collections.shuffle(deck);
	}
	/**
	 * Deal card
	 * @return card
	 */
	public Card deal() {
		if(deck.size()==0) {
			generateDeck();
		}
		Card c = deck.get(0);
		deck.remove(0);
		return c;
	}
	
	/**
	 * Get deck
	 * @return deck
	 */
	public ArrayList<Card> getDeck() {
		return deck;
	}

	/**
	 * toString of Deck
	 */
	@Override
	public String toString() {
		String s = "";
		for(Card c:deck)
			s += c.toString()+"\n";
		return s;
	}
}
