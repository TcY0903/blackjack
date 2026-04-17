package com.github.tcy0903.view.mainpanel;

import java.util.EventObject;

/** 
 * Event object contains game settings: difficulty and number of player
 */
public class SettingsEvent extends EventObject {
	//Settings
	private String difficulty;		//Difficulty of the game
	private int numPlayer;			//Number of player

	/**
	 * Constructor of SettingsEvent
	 * @param source
	 * @param difficulty
	 * @param numPlayer
	 */
	public SettingsEvent(Object source, String difficulty, int numPlayer) {
		super(source);
		this.difficulty = difficulty;
		this.numPlayer = numPlayer;
	}

	/**
	 * Get difficulty
	 * @return difficulty
	 */
	public String getDifficulty() {
		return difficulty;
	}
	/**
	 * Get number of player
	 * @return numPlayer
	 */
	public int getNumPlayer() {
		return numPlayer;
	}
}
