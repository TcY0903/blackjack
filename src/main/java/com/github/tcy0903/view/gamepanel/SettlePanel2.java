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

import com.github.tcy0903.model.characters.UserPlayer;

/**
 * Panel where user can see how many chip need to earn to win the game
 */
public class SettlePanel2 extends JPanel {
	private JLabel message;
	private JLabel userLabel;
	private JLabel userChip;
	private JLabel targetLabel;
	private JLabel targetChip;
	private JButton quit;
	private JButton next;
	
	/**
	 * Constructor SettlePanel2
	 */
	public SettlePanel2() {
		message = new JLabel("Result");
		message.setFont(new Font("Arial", 1, 30));
		
		userLabel = new JLabel("Your chip: ");
		userChip = new JLabel();
		targetLabel = new JLabel("Target chip: ");
		targetChip = new JLabel();
		
		quit = new JButton("Quit");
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
		//User chip
		gbc = new GridBagConstraints();
		gbc.gridx = 0;
		gbc.gridy = 1;
		gbc.weightx = 0.05;
		gbc.weighty = 0.05;
		gbc.insets = new Insets(10,10,0,0);
		gbc.anchor = GridBagConstraints.LINE_END;
		add(userLabel, gbc);
		
		gbc.gridx = 1;
		gbc.insets = new Insets(10,0,0,10);
		gbc.anchor = GridBagConstraints.LINE_START;
		add(userChip, gbc);
		//Target chip
		gbc = new GridBagConstraints();
		gbc.gridx = 0;
		gbc.gridy = 2;
		gbc.weightx = 0.05;
		gbc.weighty = 0.05;
		gbc.insets = new Insets(10,10,0,0);
		gbc.anchor = GridBagConstraints.LINE_END;
		add(targetLabel, gbc);
		
		gbc.gridx = 1;
		gbc.insets = new Insets(10,0,0,10);
		gbc.anchor = GridBagConstraints.LINE_START;
		add(targetChip, gbc);
		//Buttons
		gbc = new GridBagConstraints();
		gbc.gridx = 0;
		gbc.gridy = 3;
		gbc.weightx = 0.05;
		gbc.weighty = 0.05;
		gbc.insets = new Insets(10,10,10,10);
		gbc.anchor = GridBagConstraints.CENTER;
		add(quit, gbc);
		
		gbc = new GridBagConstraints();
		gbc.gridx = 1;
		gbc.gridy = 3;
		gbc.weightx = 0.05;
		gbc.weighty = 0.05;
		gbc.insets = new Insets(10,10,10,10);
		gbc.anchor = GridBagConstraints.CENTER;
		add(next, gbc);
	}
	
	/**
	 * Show result of the round
	 * @param userPlayer
	 * @param chipChanged
	 * @param targetChip
	 */
	public void showResult(UserPlayer userPlayer, int chipChanged, int targetChip) {
		if(chipChanged > 0)
			userChip.setText(userPlayer.getChip()+" (+"+chipChanged+")");
		else
			userChip.setText(userPlayer.getChip()+" ("+chipChanged+")");
		
		if(targetChip > userPlayer.getChip())
			this.targetChip.setText(targetChip+" ("+(targetChip-userPlayer.getChip())+" short)");
		else
			this.targetChip.setText(targetChip+" (achieved)");
	}
	
	/**
	 * Get quit button
	 * @return quit
	 */
	public JButton getQuit() {
		return quit;
	}
	/**
	 * Get next button
	 * @return next
	 */
	public JButton getNext() {
		return next;
	}
}