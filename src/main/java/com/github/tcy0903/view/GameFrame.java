package com.github.tcy0903.view;

import javax.swing.JFrame;

import com.github.tcy0903.controller.SoundManager;
import com.github.tcy0903.controller.GameController;
import com.github.tcy0903.view.gamepanel.GamePanel;
import com.github.tcy0903.view.mainpanel.MainPanel;
import com.github.tcy0903.view.startpanel.StartPanel;

/**
 * View, provide GUI which user can interacts with model throw controller 
 */
public class GameFrame extends JFrame {
	private StartPanel startPanel;
	private MainPanel mainPanel;
	private GamePanel gamePanel;
	
	/**
	 * Instance of class
	 */
	private static GameFrame instance;
	/**
	 * Constructor of GameFrame
	 * Singleton pattern
	 */
	private GameFrame() {
		//Set frame's title, size and position
		setTitle("Black Jack");
		setSize(800, 600);
		setLocationRelativeTo(null);
		setResizable(false);
		
		//Start panel
		startPanel = new StartPanel(this);
        //Main panel
		mainPanel = new MainPanel(this);
		//Game panel
		gamePanel = new GamePanel(this);
		
		//Show start panel
		setContentPane(startPanel);
		SoundManager.getInstance().playBGM("audio/bgm1.wav");
		
		//Close window to terminate the program
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		//Set visible
		setVisible(true);
	}
	/**
	 * Get instance
	 * @return instance of GameFrame
	 */
	public static GameFrame getInstance() {
		if(instance==null)
			instance = new GameFrame();
		return instance;
	}
	
	/**
	 * Set controller for mainPanel e gamePanel
	 * @param controller
	 */
	public void setController(GameController controller) {
		mainPanel.setController(controller);
		gamePanel.setController(controller);
	}

	/**
	 * Get startPanel
	 * @return startPanel
	 */
	public StartPanel getStartPanel() {
		return startPanel;
	}
	/**
	 * Get mainPanel
	 * @return mainPanel
	 */
	public MainPanel getMainPanel() {
		return mainPanel;
	}
	/**
	 * Get gamePanel
	 * @return gamePanel
	 */
	public GamePanel getGamePanel() {
		return gamePanel;
	}
}