package com.github.tcy0903.view.mainpanel;

import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.JButton;
import javax.swing.JPanel;

/**
 * Panel with 3 buttons: startGame, gameRules, exit
 */
public class ButtonPanel extends JPanel {
	private JButton startGame;		//Button to start a new match
	private JButton gameRules;		//Button to read game's rules
	private JButton exit;			//Button to exit from the program
	
	/**
	 * Constructor of ButtonPanel
	 */
	public ButtonPanel() {
		startGame = new JButton("Start Game");
		startGame.setPreferredSize(new Dimension(110,40));
		
		gameRules = new JButton("Game Rules");
		gameRules.setPreferredSize(new Dimension(110,40));
		
		exit = new JButton("Exit");
		exit.setPreferredSize(new Dimension(110,40));

		//Set layout
		setLayout(new GridBagLayout());
		
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.gridx = 0;
		gbc.gridy = 0;
		gbc.insets = new Insets(0,0,70,70);
		add(startGame, gbc);
			
		gbc = new GridBagConstraints();
		gbc.gridx = 0;
		gbc.gridy = 1;
		gbc.insets = new Insets(0,0,0,70);
		add(gameRules, gbc);
			
		gbc = new GridBagConstraints();
		gbc.gridx = 0;
		gbc.gridy = 2;
		gbc.insets = new Insets(70,0,0,70);
		add(exit, gbc);
	}
	
	/**
	 * Get startGame button
	 * @return startGame
	 */
	public JButton getStartGame() {
		return startGame;
	}
	/**
	 * Get gameRules button
	 * @return gameRules
	 */
	public JButton getGameRules() {
		return gameRules;
	}
	/**
	 * Get exit button
	 * @return exit
	 */
	public JButton getExit() {
		return exit;
	}
}
