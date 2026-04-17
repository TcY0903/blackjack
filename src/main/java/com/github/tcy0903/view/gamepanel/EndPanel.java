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

import com.github.tcy0903.controller.SoundManager;

/**
 * Panel display the result of the game
 */
public class EndPanel extends JPanel {
	private JLabel label;
	private JLabel targetLabel;
	private JLabel target;
	private JLabel chipLabel;
	private JLabel chip;
	private JLabel message;
	
	private JButton back;
	
	/**
	 * Constructor of EndPanel
	 */
	public EndPanel() {
		label = new JLabel("Result");
		label.setFont(new Font("Arial", 1, 30));

		targetLabel = new JLabel("Target: ");
		target = new JLabel();
		chipLabel = new JLabel("Your chip: ");
		chip = new JLabel();
		
		message = new JLabel();
		label.setFont(new Font("Arial", 1, 16));
		
		back = new JButton("Back");
		
		//Add border
		Border bdOutside = BorderFactory.createEmptyBorder(5,5,5,5);
		Border bdInside = BorderFactory.createLineBorder(Color.black);
		setBorder(BorderFactory.createCompoundBorder(bdOutside,bdInside));
		
		//Set Layout
		setLayout(new GridBagLayout());
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.gridx = 0;
		gbc.gridy = 0;
		gbc.gridwidth = 2;
		gbc.weightx = 0.05;
		gbc.weighty = 0.05;
		gbc.insets = new Insets(10,10,10,10);
		gbc.anchor = GridBagConstraints.CENTER;
		add(label, gbc);
		
		gbc = new GridBagConstraints();
		gbc.gridx = 0;
		gbc.gridy = 1;
		gbc.weightx = 0.05;
		gbc.weighty = 0.05;
		gbc.insets = new Insets(10,10,10,10);
		gbc.anchor = GridBagConstraints.LINE_END;
		add(targetLabel, gbc);
		gbc = new GridBagConstraints();
		gbc.gridx = 1;
		gbc.gridy = 1;
		gbc.weightx = 0.05;
		gbc.weighty = 0.05;
		gbc.insets = new Insets(10,10,10,10);
		gbc.anchor = GridBagConstraints.LINE_START;
		add(target, gbc);
		
		gbc = new GridBagConstraints();
		gbc.gridx = 0;
		gbc.gridy = 2;
		gbc.weightx = 0.05;
		gbc.weighty = 0.05;
		gbc.insets = new Insets(10,10,10,10);
		gbc.anchor = GridBagConstraints.LINE_END;
		add(chipLabel, gbc);
		gbc = new GridBagConstraints();
		gbc.gridx = 1;
		gbc.gridy = 2;
		gbc.weightx = 0.05;
		gbc.weighty = 0.05;
		gbc.insets = new Insets(10,10,10,10);
		gbc.anchor = GridBagConstraints.LINE_START;
		add(chip, gbc);
		
		gbc = new GridBagConstraints();
		gbc.gridx = 0;
		gbc.gridy = 3;
		gbc.gridwidth = 2;
		gbc.weightx = 0.05;
		gbc.weighty = 0.05;
		gbc.insets = new Insets(10,10,10,10);
		gbc.anchor = GridBagConstraints.CENTER;
		add(message, gbc);
		
		gbc = new GridBagConstraints();
		gbc.gridx = 0;
		gbc.gridy = 4;
		gbc.gridwidth = 2;
		gbc.weightx = 0.05;
		gbc.weighty = 0.05;
		gbc.insets = new Insets(10,10,10,10);
		gbc.anchor = GridBagConstraints.CENTER;
		add(back, gbc);
	}
	
	/**
	 * Display result of game
	 * @param targetChip
	 * @param userChip
	 */
	public void showResult(int targetChip, int userChip) {
		target.setText(targetChip+"");
		chip.setText(userChip+"");
		SoundManager.getInstance().stopBGM();
		if(targetChip > userChip) {
			SoundManager.getInstance().playSound("audio/lose.wav");
			message.setText("You haven't get enough chip");
		} else {
			SoundManager.getInstance().playSound("audio/win.wav");
			message.setText("Target achieved!");
		}
	}
	
	/**
	 * Get back button
	 * @return back
	 */
	public JButton getBack() {
		return back;
	}
}
