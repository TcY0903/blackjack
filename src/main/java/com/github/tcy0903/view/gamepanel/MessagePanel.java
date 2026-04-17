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
 * Panel which show message to user
 */
public class MessagePanel extends JPanel {
	private JLabel label;
	private JButton button;
	
	/**
	 * Constructor of MessagePanel
	 */
	public MessagePanel() {
        //Set labels and button
		label = new JLabel();
		label.setFont(new Font("Arial", Font.BOLD, 25));
		label.setForeground(Color.black);
		
		button = new JButton();

		//Add border
		Border bdOutside = BorderFactory.createEmptyBorder(5,5,5,5);
		Border bdInside = BorderFactory.createLineBorder(Color.black);
		setBorder(BorderFactory.createCompoundBorder(bdOutside,bdInside));
		//Set Layout
		setLayout(new GridBagLayout());
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.gridx = 0;
		gbc.gridy = 0;
		gbc.insets = new Insets(10,10,10,10);
		gbc.anchor = GridBagConstraints.CENTER;
		add(label, gbc);
		
		gbc = new GridBagConstraints();
		gbc.gridx = 0;
		gbc.gridy = 1;
		gbc.insets = new Insets(10,10,10,10);
		gbc.anchor = GridBagConstraints.CENTER;
		add(button, gbc);
	}
	
	/**
	 * Get label
	 * @return label
	 */
	public JLabel getLabel() {
		return label;
	}
	/**
	 * Get button
	 * @return button
	 */
	public JButton getButton() {
		return button;
	}
}
