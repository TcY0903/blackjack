package com.github.tcy0903.view.gamepanel;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.Border;

import com.github.tcy0903.model.characters.Dealer;
import com.github.tcy0903.model.characters.UserPlayer;

/**
 * Panel shows result of a round
 */
public class SettlePanel extends JPanel {
	private JLabel message;
	private JLabel dealerLabel;
	private JLabel dealerPoints;
	private JLabel userLabel;
	private JLabel userPoints;
	private JLabel userSecLabel;
	private JLabel userSecPoints;
	private JButton next;
	
	/**
	 * Constructor of SettlePanel
	 */
	public SettlePanel() {
		message = new JLabel("Result");
		message.setFont(new Font("Arial", 1, 30));
		
		dealerLabel = new JLabel("Dealer points: ");
		dealerPoints = new JLabel();
		
		userLabel = new JLabel("Your first hand: ");
		userPoints = new JLabel();
		userSecLabel = new JLabel("Your second hand: ");
		userSecLabel.setVisible(false);
		userSecPoints = new JLabel();
		userSecPoints.setVisible(false);
		
		next = new JButton("Next");
		
		//Add border
		Border bdOutside = BorderFactory.createEmptyBorder(5,5,5,5);
		Border bdInside = BorderFactory.createLineBorder(Color.black);
		setBorder(BorderFactory.createCompoundBorder(bdOutside,bdInside));
		//Set Layout
		setLayout(new GridBagLayout());
		//Message
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.gridx = 0;
		gbc.gridy = 0;
		gbc.gridwidth = 2;
		gbc.weightx = 0.05;
		gbc.weighty = 0.05;
		gbc.insets = new Insets(10,10,10,10);
		gbc.anchor = GridBagConstraints.CENTER;
		add(message, gbc);
		//Dealer point
		gbc = new GridBagConstraints();
		gbc.gridx = 0;
		gbc.gridy = 1;
		gbc.weightx = 0.05;
		gbc.weighty = 0.05;
		gbc.insets = new Insets(10,10,0,0);
		gbc.anchor = GridBagConstraints.LINE_END;
		add(dealerLabel, gbc);
		
		gbc.gridx = 1;
		gbc.insets = new Insets(10,0,0,10);
		gbc.anchor = GridBagConstraints.LINE_START;
		add(dealerPoints, gbc);
		//User points
		gbc = new GridBagConstraints();
		gbc.gridx = 0;
		gbc.gridy = 2;
		gbc.weightx = 0.05;
		gbc.weighty = 0.05;
		gbc.insets = new Insets(10,10,0,0);
		gbc.anchor = GridBagConstraints.LINE_END;
		add(userLabel, gbc);
		
		gbc.gridx = 1;
		gbc.insets = new Insets(10,0,0,10);
		gbc.anchor = GridBagConstraints.LINE_START;
		add(userPoints, gbc);
		
		gbc = new GridBagConstraints();
		gbc.gridx = 0;
		gbc.gridy = 3;
		gbc.weightx = 0.05;
		gbc.weighty = 0.05;
		gbc.insets = new Insets(10,10,0,0);
		gbc.anchor = GridBagConstraints.LINE_END;
		add(userSecLabel, gbc);
		
		gbc.gridx = 1;
		gbc.insets = new Insets(10,0,0,10);
		gbc.anchor = GridBagConstraints.LINE_START;
		add(userSecPoints, gbc);
		//Next button
		gbc = new GridBagConstraints();
		gbc.gridx = 0;
		gbc.gridy = 4;
		gbc.gridwidth = 2;
		gbc.weightx = 0.05;
		gbc.weighty = 0.05;
		gbc.insets = new Insets(10,10,10,10);
		gbc.anchor = GridBagConstraints.CENTER;
		add(next, gbc);
	}
	
	/**
	 * Show result of the round
	 * @param roundResult, 		if players win with first hand
	 * @param roundResultSec, 	if players win with second hand
	 * @param dealer
	 * @param userPlayer
	 */
	public void showResult(String roundResult, String roundResultSec,
						   Dealer dealer, UserPlayer userPlayer) {
		if(dealer.calPoints(dealer.getCards())<21) {
			dealerPoints.setText(dealer.calPoints(dealer.getCards())+"");
		} else if(dealer.calPoints(dealer.getCards())==21) {
			dealerPoints.setText(dealer.calPoints(dealer.getCards())+" (BJ)");
		} else {
			dealerPoints.setText(dealer.calPoints(dealer.getCards())+" (bust)");
		}
		
		userPoints.setText(userPlayer.calPoints(userPlayer.getHand())
				+" ("+roundResult+")");

		userSecLabel.setVisible(false);
		userSecPoints.setVisible(false);
		if(userPlayer.hasSplit()) {
			userSecLabel.setVisible(true);
			userSecPoints.setText(userPlayer.calPoints(userPlayer.getSecHand())
					+" ("+roundResultSec+")");
			userSecPoints.setVisible(true);
		}
	}
	
	/**
	 * Get next button
	 * @return next
	 */
	public JButton getNext() {
		return next;
	}
}
