package com.github.tcy0903.model.playingcards;

/**
 * Rank of a playing card
 */
public enum CardRank {
	Ace		(11), 
	Two		(2), 
	Three	(3), 
	Four	(4), 
	Five	(5), 
	Six		(6), 
	Seven	(7), 
	Eight	(8), 
	Nine	(9), 
	Ten		(10), 
	Jack	(10), 
	Queen	(10), 
	King	(10);
	
	private int value;
	/**
	 * Constructor
	 * @param value
	 */
	private CardRank(int value){
		this.value = value;
	}
	/**
	 * Get value
	 * @return value
	 */
	public int getValue() {
		return value;
	}
}
