package com.github.tcy0903.view.mainpanel;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JSlider;
import javax.swing.border.Border;

/**
 * Panel where user can set game parameters: difficulty, number of player
 */
public class GameSetPanel extends JPanel {
	//Title
	private JLabel title;
	
	//Difficulty
	private JLabel difficultyLabel;
	private ButtonGroup btnGroup;
	private JRadioButton easy;
	private JRadioButton normal;
	private JRadioButton hard;
	
	//Number of player
	private JLabel numPlayerLabel;
	private JSlider numPlayerSlider;
	
	//Cancel and start button
	private JButton cancel;
	private JButton start;
	
	/**
	 * Constructor of GameSetPanel
	 */
	public GameSetPanel() {
		//Title
		title = new JLabel("Game settings");
		title.setFont(new Font("Arial", Font.BOLD, 40));
		
		//Difficulty
		difficultyLabel = new JLabel("Difficulty: ");
		
		easy = new JRadioButton("Easy");
		easy.setActionCommand("Easy");
		
		normal = new JRadioButton("Normal");
		normal.setActionCommand("Normal");
		normal.setSelected(true);
		
		hard = new JRadioButton("Hard");
		hard.setActionCommand("Hard");
		
		btnGroup = new ButtonGroup();
		btnGroup.add(easy);
		btnGroup.add(normal);
		btnGroup.add(hard);
		
		//Number of player
		numPlayerLabel = new JLabel("Number of Player: ");
		numPlayerSlider = new JSlider(1,5,1); 	//min,max,default
		numPlayerSlider.setPreferredSize(new Dimension(150,50));
		numPlayerSlider.setMajorTickSpacing(1);
		numPlayerSlider.setMinorTickSpacing(1);
		numPlayerSlider.setPaintTicks(true);	//Paint ticks
		numPlayerSlider.setPaintLabels(true);	//Paint labels
		
		//Cancel and start button
		cancel = new JButton("Cancel");
		start = new JButton("Start");
		
		//Set border
		Border bdOutside = BorderFactory.createEmptyBorder(5,5,5,5);
		Border bdInside = BorderFactory.createLineBorder(Color.BLACK);
		setBorder(BorderFactory.createCompoundBorder(bdOutside,bdInside));
		//Set layout
		setLayout(new GridBagLayout());
		
		//Title
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.gridx = 0;
		gbc.gridy = 0;
		gbc.weightx = 0.1;
		gbc.weighty = 0.1;
		gbc.gridwidth = 2;
		gbc.insets = new Insets(20,0,0,0);
		gbc.anchor = GridBagConstraints.CENTER;
		add(title, gbc);
		
		//Difficulty
		gbc = new GridBagConstraints();
		gbc.gridx = 0;
		gbc.gridy = 1;
		gbc.weightx = 0.1;
		gbc.weighty = 0.1;
		gbc.insets = new Insets(0,70,0,20);
		gbc.anchor = GridBagConstraints.LINE_START;
		add(difficultyLabel, gbc);
		
		gbc = new GridBagConstraints();
		gbc.gridx = 1;
		gbc.gridy = 1;
		gbc.weightx = 0.1;
		gbc.weighty = 0.1;
		gbc.insets = new Insets(0,0,0,70);
		gbc.anchor = GridBagConstraints.LINE_START;
		add(easy, gbc);
		
		gbc = new GridBagConstraints();
		gbc.gridx = 1;
		gbc.gridy = 2;
		gbc.weightx = 0.1;
		gbc.weighty = 0.1;
		gbc.anchor = GridBagConstraints.LINE_START;
		add(normal, gbc);
		
		gbc = new GridBagConstraints();
		gbc.gridx = 1;
		gbc.gridy = 3;
		gbc.weightx = 0.1;
		gbc.weighty = 0.1;
		gbc.anchor = GridBagConstraints.LINE_START;
		add(hard, gbc);
		
		//Number of player
		gbc = new GridBagConstraints();
		gbc.gridx = 0;
		gbc.gridy = 4;
		gbc.weightx = 0.1;
		gbc.weighty = 0.1;
		gbc.insets = new Insets(0,70,0,20);
		gbc.anchor = GridBagConstraints.LINE_START;
		add(numPlayerLabel, gbc);
		
		gbc = new GridBagConstraints();
		gbc.gridx = 1;
		gbc.gridy = 4;
		gbc.weightx = 0.1;
		gbc.weighty = 0.1;
		gbc.insets = new Insets(0,0,0,70);
		gbc.anchor = GridBagConstraints.LINE_START;
		add(numPlayerSlider, gbc);
		
		//Buttons
		gbc = new GridBagConstraints();
		gbc.gridx = 0;
		gbc.gridy = 5;
		gbc.weightx = 0.1;
		gbc.weighty = 0.1;
		gbc.anchor = GridBagConstraints.CENTER;
		add(cancel, gbc);
		
		gbc = new GridBagConstraints();
		gbc.gridx = 1;
		gbc.gridy = 5;
		gbc.weightx = 0.1;
		gbc.weighty = 0.1;
		gbc.anchor = GridBagConstraints.CENTER;
		add(start, gbc);
	}
	
	/**
	 * Get settings event
	 * @return settingsEvent with difficulty and number of player
	 */
	public SettingsEvent getSettingsEvent() {
		String difficulty = btnGroup.getSelection().getActionCommand();
		int numPlayer = numPlayerSlider.getValue();
		return new SettingsEvent(this,difficulty,numPlayer);
	}
	/**
	 * Get cancel button
	 * @return cancel
	 */
	public JButton getCancel() {
		return cancel;
	}
	/**
	 * Get start button
	 * @return start
	 */
	public JButton getStart() {
		return start;
	}
}
