package tp1.control;
import tp1.logic.gameobjects.Land;
import tp1.logic.Action;
import tp1.logic.Game;
import tp1.logic.GameModel;
import tp1.view.GameView;
import tp1.logic.Position;
import tp1.logic.GameObjectContainer;
import java.util.Scanner;
import tp1.view.ConsoleColorsView;
import java.util.ArrayList;
import tp1.view.Messages; 
import tp1.control.commands.*;
import tp1.exceptions.CommandException;

/**
 *  Accepts user input and coordinates the game execution logic
 */
public class Controller {

	private GameModel game;
	private GameView view;

	public Controller(GameModel game, GameView view) {
		this.game = game;
		this.view = view;
	}


	/**
	 * Runs the game logic, coordinate Model(game) and View(view)
	 * 
	 */
	public void run() {
		view.showWelcome();
		view.showGame(); 
		
		while(game.isRunning()) {
			
			String[] words = view.getPrompt(); 
			try {
			Command command = CommandGenerator.parse(words); 
			
			command.execute(game, view);
			}
			catch (CommandException e) {
	 			view.showError(e.getMessage());
	 			Throwable cause = e.getCause();
	 			while (cause != null) {
	 				view.showError(cause.getMessage());
	 				cause = cause.getCause();
	 			}
	 		}
		}
		view.showEndMessage();
	}
	

}
