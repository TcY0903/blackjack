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

/**
 * Panel where user decide if take insurance
 */
public class InsurancePanel extends JPanel {
	private JLabel insuranceLabel;
	private JButton yes;
	private JButton no;
	
	/**
	 * Constructor of InsurancePanel
	 */
	public InsurancePanel() {
		insuranceLabel = new JLabel("Do you want to take insurance?");
		insuranceLabel.setFont(new Font("Arial", 1, 20));
		
		yes = new JButton("Yes");
		no = new JButton("No");
		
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
		gbc.gridwidth = 2;
		gbc.insets = new Insets(10,10,10,10);
		gbc.anchor = GridBagConstraints.CENTER;
		add(insuranceLabel, gbc);
		
		gbc = new GridBagConstraints();
		gbc.gridx = 0;
		gbc.gridy = 1;
		gbc.weightx = 0.05;
		gbc.weighty = 0.05;
		gbc.insets = new Insets(10,10,10,0);
		gbc.anchor = GridBagConstraints.CENTER;
		add(yes, gbc);
		
		gbc = new GridBagConstraints();
		gbc.gridx = 1;
		gbc.gridy = 1;
		gbc.weightx = 0.05;
		gbc.weighty = 0.05;
		gbc.insets = new Insets(10,0,10,10);
		gbc.anchor = GridBagConstraints.CENTER;
		add(no, gbc);
	}

	/**
	 * Get yes button
	 * @return yes
	 */
	public JButton getYes() {
		return yes;
	}
	/**
	 * Get no button
	 * @return no
	 */
	public JButton getNo() {
		return no;
	}
}
