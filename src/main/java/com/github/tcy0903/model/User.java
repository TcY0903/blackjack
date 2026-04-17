package com.github.tcy0903.model;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

/**
 * Contains user profile: nickname, avatar, data of matches
 * Serializable, can be save/load to/from a file
 */
public class User implements Serializable {
	private String avatarPath;		//Avatar image path
	private String nickname;		//Nickname
	private int match;				//Match played
	private int win;				//Match win
	private int lose;				//Match lose

	/**
	 * Constructor of User
	 * @param avatarPath
	 * @param nickname
	 */
	public User(String avatarPath, String nickname) {
		this.avatarPath = avatarPath;
		this.nickname = nickname;
	}
	
	/**
	 * Add a win match
	 */
	public void addWinMatch() {
		match += 1;
		win += 1;
	}
	/**
	 * Add a lose match
	 */
	public void addLoseMatch() {
		match += 1;
		lose += 1;
	}
	
	/**
	 * Save user data to a file
	 * @param file file you want to store the data
	 * @throws IOException
	 */
	public void save(File file) throws IOException {
		FileOutputStream fos = new FileOutputStream(file);
		ObjectOutputStream oos = new ObjectOutputStream(fos);
		
		oos.writeObject(this);
		
		oos.close();
		fos.close();
	}
	/**
	 * Load user data from a file
	 * @param file file contains user data
	 * @throws IOException
	 */
	public void load(File file) throws IOException {
		FileInputStream fis = new FileInputStream(file);
		ObjectInputStream ois = new ObjectInputStream(fis);
		
		try {
			User user = (User) ois.readObject();
			this.nickname = user.getNickname();
			this.avatarPath = user.getAvatarPath();
			this.match = user.getMatch();
			this.win = user.getWin();
			this.lose = user.getLose();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		
		ois.close();
		fis.close();
		
	}

	/**
	 * Get nickname
	 * @return nickname
	 */
	public String getNickname() {
		return nickname;
	}
	/**
	 * Get avatar's image path
	 * @return avatarPath
	 */
	public String getAvatarPath() {
		return avatarPath;
	}
	/**
	 * Get number of match
	 * @return match
	 */
	public int getMatch() {
		return match;
	}
	/**
	 * Get number of win match
	 * @return win
	 */
	public int getWin() {
		return win;
	}
	/**
	 * Get number of lose match
	 * @return lose
	 */
	public int getLose() {
		return lose;
	}

	/**
	 * Set nickname
	 * @param nickname
	 */
	public void setNickname(String nickname) {
		this.nickname = nickname;
	}
	/**
	 * Set avatarPath
	 * @param avatarPath
	 */
	public void setAvatarPath(String avatarPath) {
		this.avatarPath = avatarPath;
	}
}
