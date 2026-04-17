package com.github.tcy0903.controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.Timer;

import com.github.tcy0903.model.Game;
import com.github.tcy0903.model.User;
import com.github.tcy0903.model.playingcards.CardRank;
import com.github.tcy0903.view.GameFrame;
import com.github.tcy0903.view.gamepanel.GamePanel;
import com.github.tcy0903.view.gamepanel.MovingCard;

/**
 * Controller, receive user action from the view and notify the model to update
 */
public class GameController {
	/**
	 * Model
	 */
	private Game model;
	/**
	 * View
	 */
	private GameFrame view;
	private GamePanel gamePanel;
	
	/**
	 * Constructor of GameController
	 * @param model
	 * @param view
	 */
	public GameController(Game model, GameFrame view) {
		this.model = model;
		this.view = view;
		gamePanel = view.getGamePanel();
	}
	
	/**
	 * Update the view
	 */
	public void update() {
		model.notifyObservers();
		view.repaint();
	}
	
	/**
	 * Start a new game
	 * @param difficulty, difficulty of the game
	 * @param numPlayer, number of player
	 * @param user
	 */
	public void newGame(String difficulty, int numPlayer, User user) {
		model.newGame(difficulty, numPlayer, user);
		//Show message panel
		Timer t = new Timer(500, new ActionListener() {
	        @Override
	        public void actionPerformed(ActionEvent e) {
    			((Timer) e.getSource()).stop();
    			gamePanel.getMessagePanel().setVisible(true);
	        }
		});
		t.start();
		update();
	}
	/**
	 * Start a new round
	 */
	public void newRound() {
		model.newRound();
		//Show bet panel
		Timer timer = new Timer(1000, new ActionListener() {
	        @Override
	        public void actionPerformed(ActionEvent e) {
	        	((Timer) e.getSource()).stop();
	        	gamePanel.getBetPanel().setVisible(true);
	        }
	    });
		timer.start();
		update();
	}
	
	/**
	 * Players place bets
	 * @param bet bet that user want to place
	 */
	public void placeBet(int bet) {
		model.placeBet(bet);
    	update();
    	SoundManager.getInstance().playSoundRepeating("audio/chip.wav", 3, 100);
	}
	/**
	 * Deal 2 initial cards to all players and dealer
	 */
	public void dealInitialCards() {
		//Deal cards animation
		MovingCard[] cards = gamePanel.getCards();
		int[][] pos = gamePanel.getPos();
		for(int i=0; i<model.getAllPlayers().size(); i++) {
			cards[i] = new MovingCard("img/PlayingCards/Back.png",
										375, 160, pos[i][0], pos[i][1], i);
			cards[i].setIsVisible(true);
		}
				
		int[] i = {0};
		//Move cards
		Timer t = new Timer(15, new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				if(i[0] < 50) {
					for(int a=0; a<model.getAllPlayers().size(); a++) {
						cards[a].move();
				}
				view.repaint();
				i[0]++;
				} else {
					((Timer) e.getSource()).stop();
					for(int a=0; a<model.getAllPlayers().size(); a++) {
						cards[a].setIsVisible(false);
					}
					model.dealInitialCards();
					update();
					afterDeal();
				}
			}
		});
		t.start();
		SoundManager.getInstance().playSoundRepeating("audio/deal.wav", 3, 200);		
	}
	/**
	 * Check the situation after deal initial cards, <br>
	 * if dealer's face-up card is an Ace, ask to players if they want to take insurance <br>
	 * otherwise it's players turn
	 */
	public void afterDeal() {
		Timer t = new Timer(1000, new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				((Timer) e.getSource()).stop();
				if(model.getDealer().getCard(1).getRank().equals(CardRank.Ace)) {
					gamePanel.getInsurancePanel().setVisible(true);
				} else {
					playersTurn();
				}
			}
		});
		t.start();
	}
	/**
	 * players decide if they want to take insurance
	 * @param ifTake
	 */
	public void takeInsurance(boolean ifTake) {
		model.takeInsurance(ifTake);
    	update();
    	if(model.getDealer().calPoints(model.getDealer().getCards())==21) {
			settle1();
			Timer timer = new Timer(1000, new ActionListener() {
		        @Override
		        public void actionPerformed(ActionEvent e) {
	    			((Timer) e.getSource()).stop();
	    			gamePanel.getMessagePanel2().setVisible(true);
		        }
		    });
			timer.start();
		} else {
			Timer timer = new Timer(1000, new ActionListener() {
		        @Override
		        public void actionPerformed(ActionEvent e) {
	    			((Timer) e.getSource()).stop();
	    			gamePanel.getMessagePanel3().setVisible(true);
		        }
		    });
			timer.start();
		}
	}
	
	/**
	 * players act
	 */
	public void playersTurn() {
		int[] c = {0};
		//AI players act
		Timer t = new Timer(1000, new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				if(c[0]<model.getPlayers().size()) {
					model.playerTurn(c[0]);
					update();
					c[0]++;
				} else {
					((Timer) e.getSource()).stop();
					//User turn
					gamePanel.getMessagePanel4().setVisible(true);
				}
			}
		});
		t.start();
	}
	/**
	 * user act
	 * @param command action that user take
	 */
	public void userTurn(String command) {
		//Recognize command
		int index = -1;
		if((command.equals("hit")||command.equals("double")) && model.getUserPlayer().hasSplit()) {
			index = 0;
		} else if((command.equals("hit")||command.equals("double")) && !model.getUserPlayer().hasSplit()) {
			index = 1;
		} else if(command.equals("hitSec") || command.equals("doubleSec")) {
			index = 2;
		}
		
		if(command.equals("split")) {
			model.userTurn(command);
			update();
			SoundManager.getInstance().playSound("audio/chip.wav");
			Timer timer = new Timer(300, new ActionListener() {
				@Override
			    public void actionPerformed(ActionEvent e) {
			    	((Timer) e.getSource()).stop();
			    	dealAnimation(0,"hit");
					dealAnimation(2,"hitSec");
			    }
			});
			timer.start();
		} else if(index != -1) {
			dealAnimation(index,command);
		} else {
			model.userTurn(command);
		}
	}
	/**
	 * Deal cards animation for action panel
	 * @param indices
	 * @param command
	 */
	public void dealAnimation(int index, String command) {
		//Initalize cards
		MovingCard[] cards = gamePanel.getActionPanel().getCards();
		cards[index] = new MovingCard("img/playingCards/Back.png", 
										425-index*75,10, 425-index*75,200, 2);
		cards[index].setIsVisible(true);
			
		//move cards
		int[] i = {0};
		Timer timer = new Timer(10, new ActionListener() {
			@Override
		    public void actionPerformed(ActionEvent e) {
		    	if(i[0]<30) {
		        	cards[index].move();
					gamePanel.getActionPanel().repaint();
					i[0]++;
		        } else {
			       	((Timer) e.getSource()).stop();
		        	cards[index].setIsVisible(false);
			       	model.userTurn(command);
			       	update();
		        }
		    }
		});
		timer.start();
	}
	/**
	 * Dealer's turn, hit until 17
	 */
	public void dealerTurn() {
		Timer t = new Timer(1000, new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				if(model.getDealer().calPoints(model.getDealer().getCards())<17) {
		        	model.dealerTurn();
		        	update();
		        } else {
					((Timer) e.getSource()).stop();
		        	settle2();
					gamePanel.getSettlePanel().showResult(
							model.getRoundResult(), model.getRoundResultSec(), 
							model.getDealer(), model.getUserPlayer());
					gamePanel.getSettlePanel().setVisible(true);
		        }
			}
		});
		t.start();
	}
	
	/**
	 * Settle result when dealer has black jack with initial cards
	 */
	public void settle1() {
		model.settle1();
		update();
	}
	/**
	 * Settle result after all players and dealer finish their turn
	 */
	public void settle2() {
		model.settle2();
    	update();
	}
	/**
	 * Make a ranking of players based on chip they have
	 */
	public void ranking() {
		model.ranking();
    	update();
	}
}
