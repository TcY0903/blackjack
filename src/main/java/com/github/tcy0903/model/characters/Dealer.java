package com.github.tcy0903.model.characters;

import java.util.ArrayList;
import java.util.List;

import com.github.tcy0903.model.playingcards.*;

/**
 * Dealer of the game
 */
public class Dealer {
	private List<Card> cards;			//Cards
	private boolean showFirstCard;		//If show first card
	
	/**
	 * Constructor of Dealer
	 */
	public Dealer() {
		cards = new ArrayList<Card>();
	}
	
	/**
	 * hit, draw a card
	 * @param card
	 */
	public void hit(Card card) {
		cards.add(card);
	}
	/**
	 * Get a card
	 * @param index, index of card
	 * @return card
	 */
	public Card getCard(int index) {
		return cards.get(index);
	}
	
	/**
	 * Calculate cards points
	 * @param cards, cards to calculate
	 * @return cards total points
	 */
	public int calPoints(List<Card> cards) {
		int points = cards.stream()
				.map(x -> x.getRank().getValue())
				.reduce(0,(a,b)->a+b);
		int aceCounter = (int) cards.stream()
					.filter(x -> x.getRank().equals(CardRank.Ace))
					.count();
		//Considerate the value of Ace as 1 point if bust
		while(points>21 && aceCounter>0) {
			points -= 10;
			aceCounter -= 1;
		}
		return points;
	}
	
	/**
	 * Get cards of dealer
	 * @return cards
	 */
	public List<Card> getCards() {
		return cards;
	}
	/**
	 * Set cards of dealer
	 * @param cards
	 */
	public void setCards(List<Card> cards) {
		this.cards = cards;
	}
	/**
	 * If dealer show his first card
	 * @return showFirstCard
	 */
	public boolean isShowFirstCard() {
		return showFirstCard;
	}
	/**
	 * Make dealer show/hide first hand
	 * @param showFirstCard
	 */
	public void setShowFirstCard(boolean showFirstCard) {
		this.showFirstCard = showFirstCard;
	}
}
