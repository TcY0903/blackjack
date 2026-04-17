package com.github.tcy0903;

import com.github.tcy0903.model.Game;
import com.github.tcy0903.view.GameFrame;
import com.github.tcy0903.controller.GameController;

/**
 * @author Tiancheng Yang 2108100 Canale II (M-Z)
 * @version 1.0
 * 
 * Contains the main method, where you run the program. 
 */
public class JBlackJack {
	public static void main(String[] args) {
		Game model = Game.getInstance();							//Model
		GameFrame view = GameFrame.getInstance();					//View
		GameController controller = new GameController(model,view);	//Controller
		view.getGamePanel().addObservable(model);					//View observe model
		view.setController(controller);								//Set controller
	}
}
