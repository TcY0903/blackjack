package com.github.tcy0903.model.characters;

import java.util.ArrayList;
import java.util.List;

import com.github.tcy0903.model.playingcards.Card;
import com.github.tcy0903.model.playingcards.CardRank;

/**
 * Player in the game, abstract
 */
public abstract class Player {
	protected String avatarPath;	//Avatar path
	protected String nickname;		//Player nickname
	protected int chip;				//Player's chip
	protected int insurance;		//Insurance
	protected boolean isOutGame;	//If player is out of the game
	
	protected List<Card> hand;		//Hand
	protected int bet;				//Bet for hand
	protected boolean hasSplit;		//If player has split
	protected List<Card> secHand;	//Player's second hand
	protected int secBet;			//Bet for second hand

	/**
	 * Constructor of Player
	 * @param avatarPath
	 * @param nickname
	 * @param chip
	 */
	public Player(String avatarPath, String nickname, int chip) {
		this.avatarPath = avatarPath;
		this.nickname = nickname;
		this.chip = chip;
		hand = new ArrayList<Card>();
		secHand = new ArrayList<Card>();
	}
	
	/**
	 * Add chip
	 * @param chip
	 */
	public void addChip(int chip) {
		this.chip += chip;
	}
	/**
	 * Take insurance
	 */
	public void takeInsurance() {
		this.chip -= bet/2;
		insurance += bet/2;
	}
	/**
	 * Add bet for first hand
	 * @param bet quantity of bet
	 */
	public void addBet(int bet) {
		chip -= bet;
		this.bet += bet;
	}
	/**
	 * Add bet for second hand
	 * @param bet, quantity of bet
	 */
	public void addBetSec(int bet) {
		chip -= bet;
		this.secBet += bet;
	}
	
	/**
	 * Hit for first hand
	 * @param card
	 */
	public void hit(Card card) {
		hand.add(card);
	}
	/**
	 * Hit for second hand
	 * @param card
	 */
	public void hitSec(Card card) {
		secHand.add(card);
	}
	/**
	 * Split the hand
	 */
	public void split() {
		hasSplit = true;
		
		Card card = hand.get(1);
		hand.remove(1);
		secHand.add(card);
		addBetSec(this.getBet());
	}
	/**
	 * Double down for first hand
	 * @param card, card draw for first hand
	 */
	public void doubleDown(Card card) {
		addBet(this.getBet());
		hand.add(card);
	}
	/**
	 * Double down for second hand
	 * @param card, card draw for second hand
	 */
	public void doubleDownSec(Card card) {
		addBetSec(this.getBet());
		secHand.add(card);
	}
	
	/**
	 * Calculate cards points
	 * @param cards cards to calculate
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
	 * Check if the player can take insurance
	 * @return if player can take insurance
	 */
	public boolean canTakeInsurance() {
		if(chip >= bet/2) 
			return true;
		return false;
	}
	/**
	 * Check if the player can split
	 * @return if a player can split
	 */
	public boolean canSplit() {
		if(!hasSplit && 					//hasn't split
			chip >= bet &&					//has enough chip for split
			hand.size()==2 &&				//has only 2 cards
			hand.get(0).getRank().equals(hand.get(1).getRank())) 
				return true;
		return false;
	}
	/**
	 * Check if the player can double down
	 * @return if a player can double down
	 */
	public boolean canDoubleDown() {
		if(hand.size()==2 && chip >= bet)
			return true;
		return false;
	}
	/**
	 * Check if the player can double down
	 * @return if a player can double down
	 */
	public boolean canDoubleDownSec() {
		if(secHand.size()==2 && chip >= secBet)
			return true;
		return false;
	}
	
	
	/**
	 * Get avatar image path
	 * @return avatarPath
	 */
	public String getAvatarPath() {
		return avatarPath;
	}
	/**
	 * Set avatar image path
	 * @param avatarPath
	 */
	public void setAvatarPath(String avatarPath) {
		this.avatarPath = avatarPath;
	}
	/**
	 * Get nickname
	 * @return nickname
	 */
	public String getNickname() {
		return nickname;
	}
	/**
	 * Set nickname
	 * @param nickname
	 */
	public void setNickname(String nickname) {
		this.nickname = nickname;
	}
	/**
	 * Get chip
	 * @return chip
	 */
	public int getChip() {
		return chip;
	}
	/**
	 * Set chip
	 * @param chip
	 */
	public void setChip(int chip) {
		this.chip = chip;
	}
	/**
	 * Get insurance
	 * @return insurance
	 */
	public int getInsurance() {
		return insurance;
	}
	/**
	 * Set insurance
	 * @param insurance
	 */
	public void setInsurance(int insurance) {
		this.insurance = insurance;
	}
	/**
	 * If player is out of game
	 * @return isOutGame
	 */
	public boolean isOutGame() {
		return isOutGame;
	}
	/**
	 * make player out of game
	 * @param isOutGame
	 */
	public void setOutGame(boolean isOutGame) {
		this.isOutGame = isOutGame;
	}
	/**
	 * Get hand
	 * @return hand
	 */
	public List<Card> getHand() {
		return hand;
	}
	/**
	 * Set hand
	 * @param hand
	 */
	public void setHand(List<Card> hand) {
		this.hand = hand;
	}
	/**
	 * Get bet
	 * @return bet
	 */
	public int getBet() {
		return bet;
	}
	/**
	 * Set bet
	 * @param bet
	 */
	public void setBet(int bet) {
		this.bet = bet;
	}
	/**
	 * If player has split
	 * @return hasSplit
	 */
	public boolean hasSplit() {
		return hasSplit;
	}
	/**
	 * Set hasSplit
	 * @param hasSplit
	 */
	public void setHasSplit(boolean hasSplit) {
		this.hasSplit = hasSplit;
	}
	/**
	 * Get second hand
	 * @return secHand
	 */
	public List<Card> getSecHand() {
		return secHand;
	}
	/**
	 * Set second hand
	 * @param secHand
	 */
	public void setSecHand(List<Card> secHand) {
		this.secHand = secHand;
	}
	/**
	 * Get bet of second hand
	 * @return secBet
	 */
	public int getSecBet() {
		return secBet;
	}
	/**
	 * Set bet of second hand
	 * @param secBet
	 */
	public void setSecBet(int secBet) {
		this.secBet = secBet;
	}

	/**
	 * toString of Player
	 */
	@Override
	public String toString() {
		String s = nickname+"\n";
		for(Card card:hand) {
			s += card.toString()+"\n";
		}
		return s;
	}
}
