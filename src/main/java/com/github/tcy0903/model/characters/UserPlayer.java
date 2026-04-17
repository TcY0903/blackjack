package com.github.tcy0903.model.characters;

/**
 * Player that user control in the game
 */
public class UserPlayer extends Player {
	/**
	 * Constructor of UserPlayer
	 * @param avatarPath
	 * @param name
	 * @param chip
	 */
	public UserPlayer(String avatarPath, String nickname, int chip) {
		super(avatarPath, nickname, chip);
	}
}