package com.github.tcy0903.view.mainpanel;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URL;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import com.github.tcy0903.controller.GameController;
import com.github.tcy0903.controller.SoundManager;
import com.github.tcy0903.view.GameFrame;

/**
 * Main Panel where user can:
 * 1. See user profile
 * 2. Start a match
 * 3. Read game rules
 * 4. Exit from the program
 **/
public class MainPanel extends JPanel {
	private Image bgImg;					//Background image
	
	private UserPanel userPanel;			//Panel contains user's profile
    private JButton openProfile;			//Button to open user panel
    private JButton closeProfile;			//Button to close user panel
	
	private ButtonPanel buttonPanel;		//Panel contains buttons
	private GameSetPanel gameSetPanel;		//Panel contains game settings
	private GameRulesPanel gameRulesPanel;	//Panel contains game rules
	
	private GameController controller;
	
	/**
	 * Constructor of MainPanel
	 * @param gameFrame
	 */
	public MainPanel(GameFrame gameFrame) {
		//User panel
		userPanel = new UserPanel(gameFrame);
		userPanel.setVisible(false);
		
		//Button opens user panel
		openProfile = new JButton(">");
		openProfile.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				//Press sound
				SoundManager.getInstance().playSound("audio/press2.wav");
				//Show user panel and close button
				userPanel.setVisible(true);
				closeProfile.setVisible(true);
				//Hide button panel and open button
				buttonPanel.setVisible(false);
				openProfile.setVisible(false);
			}
		});
		//Button closes user panel
		closeProfile = new JButton("<");
		closeProfile.setVisible(false);
		closeProfile.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				//Press sound
				SoundManager.getInstance().playSound("audio/press2.wav");
				//Show user panel and close button
				userPanel.setVisible(false);
				closeProfile.setVisible(false);
				//Hide button panel and open button
				buttonPanel.setVisible(true);
				openProfile.setVisible(true);
			}});

		
		//Button panel
		buttonPanel = new ButtonPanel();
		buttonPanel.setOpaque(false);
		buttonPanel.getStartGame().addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				//Press sound
				SoundManager.getInstance().playSound("audio/press2.wav");
				//Show game set panel
				gameSetPanel.setVisible(true);
				//Hide openProfile and openProfile buttons
				openProfile.setVisible(false);
				buttonPanel.setVisible(false);
			}
		});
		buttonPanel.getGameRules().addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				//Press sound
				SoundManager.getInstance().playSound("audio/press2.wav");
				//Show game rules
				gameRulesPanel.setVisible(true);
				//Hide openProfile and openProfile buttons
				openProfile.setVisible(false);
				buttonPanel.setVisible(false);
			}
		});
        buttonPanel.getExit().addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				//Press sound
				SoundManager.getInstance().playSound("audio/press2.wav");
				//Exit dialog
				int action = JOptionPane.showConfirmDialog(
						gameFrame, 
						"Do you want to exit?",
						"Exit",
						JOptionPane.OK_CANCEL_OPTION,
						JOptionPane.QUESTION_MESSAGE);
				if(action == JOptionPane.OK_OPTION)
					System.exit(0);
			}
		});
		
		//Game set panel
		gameSetPanel = new GameSetPanel();
		gameSetPanel.setVisible(false);
		gameSetPanel.getCancel().addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				//Show openProfile and openProfile
				openProfile.setVisible(true);
				buttonPanel.setVisible(true);
				//Hide game set panel
				gameSetPanel.setVisible(false);
			}
		});
		gameSetPanel.getStart().addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				SoundManager.getInstance().playSound("audio/press2.wav");
				openProfile.setVisible(true);
				buttonPanel.setVisible(true);
				gameSetPanel.setVisible(false);

				//Set a new game
				SettingsEvent event = gameSetPanel.getSettingsEvent();
				String difficlty = event.getDifficulty();
				int numPlayer = event.getNumPlayer();
				controller.newGame(difficlty, numPlayer, userPanel.getUser());
				
				//Show game panel
		        SoundManager.getInstance().stopBGM();
		        SoundManager.getInstance().playBGM("audio/bgm3.wav");
		        gameFrame.setContentPane(gameFrame.getGamePanel());
		        gameFrame.revalidate();
		        gameFrame.repaint();
			}
		});
		//Game rules panel
		gameRulesPanel = new GameRulesPanel();
		gameRulesPanel.setVisible(false);
		gameRulesPanel.setPreferredSize(new Dimension(600,100));
		gameRulesPanel.getClose().addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				gameRulesPanel.setVisible(false);
				//Hide openProfile and openProfile
				buttonPanel.setVisible(true);
				openProfile.setVisible(true);
			}
		});

		//Set layout
		setLayout(new GridBagLayout());
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.gridx = 0;
		gbc.gridy = 0;
		gbc.weightx = 0.05;
		gbc.weighty = 0.05;
		gbc.fill = GridBagConstraints.BOTH;
		gbc.anchor = GridBagConstraints.LINE_START;
		add(userPanel, gbc);
		
		gbc = new GridBagConstraints();
		gbc.gridx = 1;
		gbc.gridy = 0;
		gbc.weightx = 0.05;
		gbc.weighty = 0.05;
		gbc.anchor = GridBagConstraints.LINE_START;
		add(openProfile, gbc);
		
		gbc = new GridBagConstraints();
		gbc.gridx = 1;
		gbc.gridy = 0;
		gbc.weightx = 0.05;
		gbc.weighty = 0.05;
		gbc.anchor = GridBagConstraints.LINE_START;
		add(closeProfile, gbc);
		
		gbc = new GridBagConstraints();
		gbc.gridx = 3;
		gbc.gridy = 0;
		gbc.weightx = 0.05;
		gbc.weighty = 0.05;
		gbc.anchor = GridBagConstraints.LINE_END;
		add(buttonPanel, gbc);
		
		gbc = new GridBagConstraints();
		gbc.gridx = 2;
		gbc.gridy = 0;
		gbc.weightx = 0.05;
		gbc.weighty = 0.05;
		gbc.fill = GridBagConstraints.VERTICAL;
		gbc.anchor = GridBagConstraints.CENTER;
		add(gameSetPanel, gbc);
		
		gbc = new GridBagConstraints();
		gbc.gridx = 2;
		gbc.gridy = 0;
		gbc.weightx = 0.05;
		gbc.weighty = 0.05;
		gbc.fill = GridBagConstraints.VERTICAL;
		gbc.anchor = GridBagConstraints.CENTER;
		add(gameRulesPanel, gbc);
	}

	/**
	 * Paint background
	 */
	protected void paintComponent(Graphics g) {
    	super.paintComponent(g);
    	//Draw background image
		URL imgUrl = getClass().getClassLoader().getResource("img/Backgrounds/bgMain.png");
        if (imgUrl != null) {
            bgImg = new ImageIcon(imgUrl).getImage();
    		g.drawImage(bgImg, 0, 0, this.getWidth(), this.getHeight(), this);
        }
    }
	
	/**
	 * Get userPanel
	 * @return userPanel
	 */
	public UserPanel getUserPanel() {
		return userPanel;
	}
	/**
	 * Set controller
	 * @param controller
	 */
	public void setController(GameController controller) {
		this.controller = controller;
	}
}
