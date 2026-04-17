package com.github.tcy0903.view.gamepanel;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.Border;

/**
 * Panel where user decide how many bet
 */
public class BetPanel extends JPanel {
	private JLabel betLabel;
	private int bet;
	private JButton subBet;
	private JButton addBet;
	private JButton betButton;
	
	/**
	 * Constructor of BetPanel
	 */
	public BetPanel() {
		betLabel = new JLabel("Place your bet");
		betLabel.setFont(new Font("Arial", 1, 20));
		
		bet = 50;
		JLabel betLb = new JLabel(bet+"");
		subBet = new JButton("-");
		subBet.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				if(bet>=100)
					bet -= 50;
				betLb.setText(bet+"");
			}
		});
		addBet = new JButton("+");
		addBet.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				if(bet<=150)
					bet += 50;
				betLb.setText(bet+"");
			}
		});
		
		betButton = new JButton("Bet!");

		//Add border
		Border bdOutside = BorderFactory.createEmptyBorder(5,5,5,5);
		Border bdInside = BorderFactory.createLineBorder(Color.black);
		setBorder(BorderFactory.createCompoundBorder(bdOutside,bdInside));
		//Set Layout
		setLayout(new GridBagLayout());
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.gridx = 0;
		gbc.gridy = 0;
		gbc.gridwidth = 3;
		gbc.weightx = 0.05;
		gbc.weighty = 0.05;
		gbc.insets = new Insets(10,10,0,10);
		gbc.anchor = GridBagConstraints.CENTER;
		add(betLabel, gbc);
		
		gbc = new GridBagConstraints();
		gbc.gridx = 0;
		gbc.gridy = 1;
		gbc.weightx = 0.05;
		gbc.weighty = 0.05;
		gbc.insets = new Insets(0,10,0,0);
		gbc.anchor = GridBagConstraints.LINE_END;
		add(subBet, gbc);
		
		gbc = new GridBagConstraints();
		gbc.gridx = 1;
		gbc.gridy = 1;
		gbc.weightx = 0.05;
		gbc.weighty = 0.05;
		gbc.insets = new Insets(0,5,0,5);
		gbc.anchor = GridBagConstraints.CENTER;
		add(betLb, gbc);
		
		gbc = new GridBagConstraints();
		gbc.gridx = 2;
		gbc.gridy = 1;
		gbc.weightx = 0.05;
		gbc.weighty = 0.05;
		gbc.insets = new Insets(0,0,0,10);
		gbc.anchor = GridBagConstraints.LINE_START;
		add(addBet, gbc);
		
		gbc = new GridBagConstraints();
		gbc.gridx = 1;
		gbc.gridy = 2;
		gbc.insets = new Insets(0,0,10,0);
		gbc.anchor = GridBagConstraints.CENTER;
		add(betButton, gbc);
	}
	
	/**
	 * Get bet button
	 * @return betButton
	 */
	public JButton getBetBtn() {
		return betButton;
	}
	/**
	 * Get bet value
	 * @return bet
	 */
	public int getBetValue() {
		return bet;
	}
}
