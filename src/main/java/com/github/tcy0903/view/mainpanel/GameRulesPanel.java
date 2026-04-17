package com.github.tcy0903.view.mainpanel;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

/**
 * Panel where user can read game rules
 */
public class GameRulesPanel extends JPanel {
	private JLabel title;
	private JLabel subtitle1;
	private JLabel subtitle2;
	private JLabel subtitle3;
	private JLabel subtitle4;
	private JButton close;
	
	/**
	 * Constructor of GameRulesPanel
	 */
	public GameRulesPanel() {
		title = new JLabel("Blackjack Game Rules\r\n");
		title.setFont(new Font("Arial", Font.BOLD, 30));
		
		subtitle1 = new JLabel("Objective\r\n");
		subtitle1.setFont(new Font("Arial", Font.BOLD, 20));
		JLabel t100 = new JLabel("In Blackjack, the objective is for players to have a hand total as close to or equal to ");
		JLabel t101 = new JLabel("21 as possible, without exceeding 21.");
		
		subtitle2 = new JLabel("Card Values\n");
		subtitle2.setFont(new Font("Arial", Font.BOLD, 20));
		JLabel t200 = new JLabel("- The numerical cards (2-10) are worth their face value.");
		JLabel t201 = new JLabel("- Jacks (J), Queens (Q), and Kings (K) are worth 10.");
		JLabel t202 = new JLabel("- Aces (A) can be worth either 1 or 11, depending on the player's choice and the");
		JLabel t203 = new JLabel("  situation.");
		
		subtitle3 = new JLabel("Gameplay\n");
		subtitle3.setFont(new Font("Arial", Font.BOLD, 20));
		JLabel t300 = new JLabel("1. At the beginning of the game, players place their bets.");
		JLabel t301 = new JLabel("2. Both the player and the dealer (also known as the croupier) are dealt two cards from");
		JLabel t302 = new JLabel("    one or multiple decks of cards. The player's two cards are usually face-up, while the");
		JLabel t303 = new JLabel("    dealer's first card is face-up, and the second card is face-down.");
		JLabel t304 = new JLabel("3. Based on the total value of their hand, players decide whether to draw another card ");
		JLabel t305 = new JLabel("    (Hit) or stop drawing cards (Stand).");
		JLabel t306 = new JLabel("4. If the player's hand total exceeds 21, they go bust and lose the game.");
		JLabel t307 = new JLabel("5. When the player decides to stand, the dealer reveals their face-down card.");
		JLabel t308 = new JLabel("6. If the dealer's hand total is less than 17, the dealer must continue to draw cards.");
		JLabel t309 = new JLabel("7. If the dealer's hand total exceeds 21, they go bust, and the player wins.");
		JLabel t310 = new JLabel("8. If the dealer's hand total is between 17 and 21, the dealer's and player's hands are ");
		JLabel t311 = new JLabel("    compared, and the one closer to 21 wins.");
		JLabel t312 = new JLabel("9. If the dealer's and player's hands have the same total, the game results in a tie ");
		JLabel t313 = new JLabel("    (Push), and the player gets back their bet.");
		
		subtitle4 = new JLabel("Special Rules and Options\n");
		subtitle4.setFont(new Font("Arial", Font.BOLD, 20));
		JLabel t400 = new JLabel("In addition to the basic gameplay and rules, Blackjack includes some special rules and ");
		JLabel t401 = new JLabel("options, such as:");
		JLabel t402 = new JLabel("- Split: If a player has two cards of the same value, they can choose to split them into");
		JLabel t403 = new JLabel("  two separate hands and continue the game.");
		JLabel t404 = new JLabel("- Double Down: After receiving the first card, players have the option to double their ");
		JLabel t405 = new JLabel("  bet and draw only one more card.");
		JLabel t406 = new JLabel("- Insurance: If the dealer's face-up card is an Ace, players can choose to purchase ");
		JLabel t407 = new JLabel("  insurance to guard against the dealer having a natural blackjack.");
		
		close = new JButton("x");
		
		JPanel panel = new JPanel();
		panel.setLayout(new GridBagLayout());
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.gridx = 0;
		gbc.gridy = 0;
		gbc.weightx = 0.05;
		gbc.weighty = 0.05;
		gbc.insets = new Insets(20,50,0,20);
		gbc.anchor = GridBagConstraints.CENTER;
		panel.add(title, gbc);
		gbc.gridy += 1;
		panel.add(new JLabel(" "), gbc);
		
		//1st paragraph
		gbc.gridy += 1;
		gbc.insets = new Insets(0,50,0,20);
		gbc.anchor = GridBagConstraints.LINE_START;
		panel.add(subtitle1, gbc);
		gbc.gridy += 1;
		panel.add(t100, gbc);
		gbc.gridy += 1;
		panel.add(t101, gbc);
		gbc.gridy += 1;
		panel.add(new JLabel(" "), gbc);

		//2nd paragraph
		gbc.gridy += 1;
		panel.add(subtitle2, gbc);
		gbc.gridy += 1;
		panel.add(t200, gbc);
		gbc.gridy += 1;
		panel.add(t201, gbc);
		gbc.gridy += 1;
		panel.add(t202, gbc);
		gbc.gridy += 1;
		panel.add(t203, gbc);
		gbc.gridy += 1;
		panel.add(new JLabel(" "), gbc);

		//3rd paragraph
		gbc.gridy += 1;
		panel.add(subtitle3, gbc);
		gbc.gridy += 1;
		panel.add(t300, gbc);
		gbc.gridy += 1;
		panel.add(t301, gbc);
		gbc.gridy += 1;
		panel.add(t302, gbc);
		gbc.gridy += 1;
		panel.add(t303, gbc);
		gbc.gridy += 1;
		panel.add(t304, gbc);
		gbc.gridy += 1;
		panel.add(t305, gbc);
		gbc.gridy += 1;
		panel.add(t306, gbc);
		gbc.gridy += 1;
		panel.add(t307, gbc);
		gbc.gridy += 1;
		panel.add(t308, gbc);
		gbc.gridy += 1;
		panel.add(t309, gbc);
		gbc.gridy += 1;
		panel.add(t310, gbc);
		gbc.gridy += 1;
		panel.add(t311, gbc);
		gbc.gridy += 1;
		panel.add(t312, gbc);
		gbc.gridy += 1;
		panel.add(t313, gbc);
		gbc.gridy += 1;
		panel.add(new JLabel(" "), gbc);

		//4th paragraph
		gbc.gridy += 1;
		panel.add(subtitle4, gbc);
		gbc.gridy += 1;
		panel.add(t400, gbc);
		gbc.gridy += 1;
		panel.add(t401, gbc);
		gbc.gridy += 1;
		panel.add(t402, gbc);
		gbc.gridy += 1;
		panel.add(t403, gbc);
		gbc.gridy += 1;
		panel.add(t404, gbc);
		gbc.gridy += 1;
		panel.add(t405, gbc);
		gbc.gridy += 1;
		panel.add(t406, gbc);
		gbc.gridy += 1;
		panel.add(t407, gbc);
		gbc.gridy += 1;
		panel.add(new JLabel(" "), gbc);
;
		//Set layout
		setLayout(new BorderLayout());
		add(new JScrollPane(panel), BorderLayout.CENTER);
		add(close,BorderLayout.PAGE_END);
	}
	
	/**
	 * Get close button
	 * @return close
	 */
	public JButton getClose() {
		return close;
	}
}
