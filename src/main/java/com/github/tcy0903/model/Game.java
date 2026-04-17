package com.github.tcy0903.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Observable;
import java.util.Observer;
import java.util.stream.Collectors;

import com.github.tcy0903.model.characters.*;
import com.github.tcy0903.model.playingcards.*;

/**
 * Model, contains the logic of the game
 */
public class Game extends Observable {
	private List<Observer> observers;	//Obervers: view
	
	private List<AIPlayer> players;		//AI Players
	private UserPlayer userPlayer;		//User player
	private List<Player> allPlayers;	//All Players
	private Dealer dealer;				//Dealer
	private Deck deck;					//Deck
	
	private int round;					//Round
	private String roundResult;			//Round result
	private String roundResultSec;		//Round result for second hand
	private int chipChanged;			//Chip changed in the round
	
	private int targetChip;				//Target Chip that user need own
	private List<Player> playersRanking;//Players' ranking
	
	/**
	 * Instance of class
	 */
	private static Game instance;
	/**
	 * Constructor of Game
	 * Singleton pattern
	 */
	private Game() {
		observers = new ArrayList<Observer>();
        playersRanking = new ArrayList<Player>();
	}
	/**
	 * Get instance
	 * @return instance of Game
	 */
	public static Game getInstance() {
		if(instance == null)
			instance = new Game();
		return instance;
	}
	
	/**
	 * Start a new game
	 * @param difficulty
	 * @param numPlayer
	 * @param user
	 */
	public void newGame(String difficulty, int numPlayer, User user) {
		round = 0;
		
		//Set difficulty
		if(difficulty.equals("Easy")) {
			targetChip = 550;
		} else if(difficulty.equals("Normal")) {
			targetChip = 600;
		} else {
			targetChip = 650;
		}
		
		//Set AI players
		players = new ArrayList<AIPlayer>();
		for(int i=0; i<numPlayer-1; i++) {
	        players.add(new AIPlayer("Player"+i, 500));
		}
		//Set user player
		userPlayer = new UserPlayer(user.getAvatarPath(),user.getNickname(),500);
		//All players
        allPlayers = new ArrayList<Player>();
        for(Player p: players) {
        	allPlayers.add(p);
        }
        allPlayers.add(userPlayer);
        
		//Set dealer
        dealer = new Dealer();
        
        //Set deck
        deck = new Deck();
	}
	
	/**
	 * Start a new round, reset status
	 */
	public void newRound() {
		round += 1;
		
		for(Player player : allPlayers) {
			player.setInsurance(0);
			player.setHand(new ArrayList<Card>());
			player.setBet(0);
			player.setHasSplit(false);;
			player.setSecHand(new ArrayList<Card>());
			player.setSecBet(0);
		}
		
		dealer.setCards(new ArrayList<Card>());
		dealer.setShowFirstCard(false);
		
		chipChanged = userPlayer.getChip();
	}
	/**
	 * Players place bets
	 * @param userBet bet that user want to place
	 */
	public void placeBet(int userBet) {
		//AI players place bet
		for(AIPlayer player : players) {
			//If player don't have enough chip, is eliminated from the game
			if(player.getChip()<50) {
				player.setOutGame(true);
				continue;
			}
			int bet = player.getBetBound();
			while(bet>player.getChip())
				bet -= 50;
			player.addBet(bet);
		}
		//User player place bet
		userPlayer.addBet(userBet);
	}
	/**
	 * Deal 2 initial cards to every player and dealer
	 */
	public void dealInitialCards() {
		for(int i=0; i<2; i++) {
			for(Player player:allPlayers) {
				if(!player.isOutGame())
					player.hit(deck.deal());
					//player.hit(new Card(CardSuit.Clubs,CardRank.Six));
			}
			dealer.hit(deck.deal());
		}
		//dealer.hit(new Card(CardSuit.Clubs,CardRank.Nine));
		//dealer.hit(new Card(CardSuit.Clubs,CardRank.Ten));
		//dealer.hit(new Card(CardSuit.Clubs,CardRank.Ace));
	}
	/**
	 * Players decide if take insurance
	 * @param take
	 */
	public void takeInsurance(boolean take) {
		//AI players take insurance
		for(AIPlayer player : players) {
			if(player.buyInsurance() && player.canTakeInsurance() && 
			   player.calPoints(player.getHand())!=21)
				player.takeInsurance();
		}
		//User take insurance
		if(take)
			userPlayer.takeInsurance();
	}
	
	/**
	 * Player act
	 * @param index index of player
	 */
	public void playerTurn(int index) {
		AIPlayer player = players.get(index);
		//First hand
		while(!player.isOutGame() && player.calPoints(player.getHand()) < 21){
			int points = player.calPoints(player.getHand());
			//If double down
			if(player.canDoubleDown() &&
			   points <= player.getDoubleUpperBound() &&
			   points >= player.getDoubleLowerBound()) {
				player.doubleDown(deck.deal());
				//System.out.println(player.getName()+" double");
				//Finish the turn
				break;									
			} else 
			//If split
			if(player.canSplit() && 
			   points < player.getSplitBound()) {
				player.split();
				player.hit(deck.deal());
				player.hitSec(deck.deal());
				//System.out.println(player.getName()+" split");
			} else
			//If hit
			if(points < player.getHitBound()) {
				player.hit(deck.deal());
				//System.out.println(player.getName()+" hit");
			} 
			//Stand
			else {
				//System.out.println(player.getName()+" stand");
				break;
			}
		}
		//If split, play with second hand
		if(player.hasSplit()) {
			while(player.calPoints(player.getSecHand()) < 21){
				int points = player.calPoints(player.getSecHand());
				//If double down
				if(player.canDoubleDownSec() &&
				   points <= player.getDoubleUpperBound() &&
				   points >= player.getDoubleLowerBound()) {
					//System.out.println(player.getName()+" doubleS");
					player.doubleDownSec(deck.deal());
					//Finish the turn
					break;									
				} else
				//If hit
				if(points < player.getHitBound()) {
					//System.out.println(player.getName()+" hitS");
					player.hitSec(deck.deal());
				} 
				//Stand
				else {
					//System.out.println(player.getName()+" standS");
					break;
				}
			}
		}
	}
	/**
	 * User act
	 * @param command action that user take
	 */
	public void userTurn(String command) {
		if(command.equals("hit"))
			userPlayer.hit(deck.deal());
		else if(command.equals("double"))
			userPlayer.doubleDown(deck.deal());
		else if(command.equals("split"))
			userPlayer.split();
		else if(command.equals("hitSec"))
			userPlayer.hitSec(deck.deal());
		else if(command.equals("doubleSec"))
			userPlayer.doubleDownSec(deck.deal());
	}
	/**
	 * Dealer act
	 */
	public void dealerTurn() {
		dealer.hit(deck.deal());
	}
	
	/**
	 * Settle when dealer has black jack with initial cards
	 */
	public void settle1() {
		dealer.setShowFirstCard(true);
		for(Player player : allPlayers) {
			player.addChip(player.getInsurance()*2);
		}
		roundResult = "lose";
		chipChanged = userPlayer.getChip()-chipChanged;
	}
	/**
	 * Settle after all players and dealer finish their turn
	 */
	public void settle2() {
		dealer.setShowFirstCard(true);
		for (Player player : allPlayers) {
	    	//Player points
	        int playerPoints = player.calPoints(player.getHand());
	        //Player bets
	        int bet = player.getBet();
	        //Dealer points
	        int dealerPoints = dealer.calPoints(dealer.getCards());

	        //Black jack cases
	        if(playerPoints==21 && dealerPoints==21) {
	        	player.addChip(bet);
	        	roundResult = "push";
	        } else if(dealerPoints == 21) {
	        	roundResult = "lose";
	        } else if(playerPoints == 21) {
	        	player.addChip((int)(bet*2.5));
	        	roundResult = "winBJ";
	        }
	        //Bust cases
	        else if(dealerPoints>21 && playerPoints>21) {
	        	player.addChip(bet);
	        	roundResult = "push";
	        } else if(dealerPoints > 21) {
	        	player.addChip(bet*2);
	        	roundResult = "win";
	        } else if(playerPoints > 21) {
	        	roundResult = "bust";
	        }
	        //Compare dealerPoints and playerPoints
	        else if(dealerPoints > playerPoints) {
	        	roundResult = "lose";
	        } else if(dealerPoints < playerPoints) {
	        	player.addChip(bet*2);
	        	roundResult = "win";
	        } else {
	        	player.addChip(bet);
	        	roundResult = "push";
	        }
	        
	        //Settle for second hand
	        if(player.hasSplit()) {
		        int playerPointsSec = player.calPoints(player.getSecHand());
		        int betSec = player.getSecBet();
		        
		        //Black jack cases
		        if(playerPointsSec==21 && dealerPoints==21) {
		        	player.addChip(betSec);
		        	roundResultSec = "push";
		        } else if(dealerPoints == 21) {
		        	roundResultSec = "lose";
		        } else if(playerPointsSec == 21) {
		        	player.addChip((int)(betSec*2.5));
		        	roundResultSec = "winBJ";
		        }	
		        //Bust cases
		        else if(dealerPoints>21 && playerPointsSec>21) {
		        	player.addChip(betSec);
		        	roundResult = "push";
		        } else if(dealerPoints > 21) {
		        	player.addChip(betSec*2);
		        	roundResultSec = "win";
		        } else if(playerPointsSec > 21) {
		        	roundResultSec = "bust";
		        }
		        //Compare dealerPoints and playerPoints
		        else if(dealerPoints > playerPointsSec) {
		        	roundResultSec = "lose";
		        } else if(dealerPoints < playerPointsSec) {
		        	player.addChip(betSec*2);
		        	roundResultSec = "win";
		        } else {
		        	player.addChip(betSec);
		        	roundResultSec = "push";
		        }
	        }
	    }
        //calculate changed chip
        chipChanged = userPlayer.getChip()-chipChanged; 
	}
	
	/**
	 * Make a ranking of players based on chip they have
	 */
	public void ranking() {
		playersRanking = allPlayers.stream()
				.sorted((x,y) -> y.getChip()-x.getChip())
				.collect(Collectors.toList());
	}
	
	
	/**
	 * Add an observer that observe the game
	 */
	@Override
	public void addObserver(Observer observer) {
		observers.add(observer);
	}
	/**
	 * Notify all observers the game's changes
	 */
	@Override
	public void notifyObservers() {
		for(Observer observer : observers)
			observer.update(this, null);
	}

	
	/**
	 * Get observers
	 * @return observers
	 */
	public List<Observer> getObservers() {
		return observers;
	}
	/**
	 * Get players
	 * @return players
	 */
	public List<AIPlayer> getPlayers() {
		return players;
	}
	/**
	 * Get userPlayer
	 * @return userPlayer
	 */
	public UserPlayer getUserPlayer() {
		return userPlayer;
	}
	/**
	 * Get all players
	 * @return all players
	 */
	public List<Player> getAllPlayers() {
		return allPlayers;
	}
	/**
	 * Get dealer
	 * @return dealer
	 */
	public Dealer getDealer() {
		return dealer;
	}
	/**
	 * Get deck
	 * @return deck
	 */
	public Deck getDeck() {
		return deck;
	}
	/**
	 * Get round
	 * @return round
	 */
	public int getRound() {
		return round;
	}
	/**
	 * Get result of hand
	 * @return roundResult
	 */
	public String getRoundResult() {
		return roundResult;
	}
	/**
	 * Get result of second hand
	 * @return roundResultSec
	 */
	public String getRoundResultSec() {
		return roundResultSec;
	}
	/**
	 * Get chip changed in the round
	 * @return chipChanged
	 */
	public int getChipChanged() {
		return chipChanged;
	}
	/**
	 * Get target chip
	 * @return targetChip
	 */
	public int getTargetChip() {
		return targetChip;
	}
	/**
	 * Get the ranking of players
	 * @return playersRanking
	 */
	public List<Player> getPlayersRanking() {
		return playersRanking;
	}
}
