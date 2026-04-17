
package com.github.tcy0903.model.playingcards;

/**
 * A playing card
 */
public class Card {
	private CardSuit suit;
	private CardRank rank;
	
	/**
	 * Constructor of Card 
	 * @param suit
	 * @param rank
	 */
	public Card(CardSuit suit, CardRank rank) {
		this.suit = suit;
		this.rank = rank;
	}

	/**
	 * Get card suit
	 * @return suit
	 */
	public CardSuit getSuit() { return suit; }
	/**
	 * Get card rank
	 * @return rank
	 */
	public CardRank getRank() { return rank; }
	/**
	 * Get card value
	 * @return rank.getValue()
	 */
	public int getValue() { return rank.getValue(); }

	/**
	 * Equals of Card
	 */
	@Override
	public boolean equals(Object o) {
		if(this == o) return true;
		if(o==null || !this.getClass().equals(o.getClass())) return false;
		Card c = (Card)o;
		return this.getSuit().equals(c.getSuit()) &&
			   this.getRank().equals(c.getRank());
	}
	/**
	 * toString of Card
	 */
	@Override
	public String toString() {
		return suit.toString()+" "+rank.toString();
	}
}
