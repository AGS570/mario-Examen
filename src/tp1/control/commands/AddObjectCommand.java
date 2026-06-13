package tp1.control.commands;

import java.util.Arrays;

import tp1.exceptions.CommandExecuteException;
import tp1.exceptions.CommandParseException;
import tp1.exceptions.GameModelException;
import tp1.logic.GameModel;
import tp1.logic.gameobjects.GameObject;
import tp1.logic.gameobjects.GameObjectFactory;
import tp1.view.GameView;
import tp1.view.Messages;
import tp1.logic.GameWorld;

public class AddObjectCommand extends AbstractCommand{
	 private static final String NAME = Messages.COMMAND_ADD_NAME;
	 private static final String SHORTCUT = Messages.COMMAND_ADD_SHORTCUT;
	 private static final String DETAILS = Messages.COMMAND_ADD_DETAILS;
	 private static final String HELP = Messages.COMMAND_ADD_HELP;
	 private String[] objWords; 
	 private String objectDescription; 
	 
	 public AddObjectCommand() {
		 super(NAME, SHORTCUT, DETAILS, HELP);
	 }
	 
	 private AddObjectCommand(String[] objWords, String objectDescription) {
		 super(NAME, SHORTCUT, DETAILS, HELP);
		 this.objWords = objWords; 
		 this.objectDescription = objectDescription; 
	 }
	 
	 public AddObjectCommand parse(String[] commandWords) throws CommandParseException {
		 if (this.matchCommandName(commandWords[0])) {
			 if(commandWords.length > 2) {
				 String[] words = Arrays.copyOfRange(commandWords, 1, commandWords.length);
				 String description = String.join(" ", words);
				 return new AddObjectCommand(words, description); 
			 }else
				 throw new CommandParseException(Messages.COMMAND_INCORRECT_PARAMETER_NUMBER);
		 }
		 
		 return null;
	 }

	 public void execute(GameModel game, GameView view) throws CommandExecuteException {
		    try {
		        game.addObject(this.objWords);
		        view.showGame();
		        
		    } catch (GameModelException gme) {
		    		throw new CommandExecuteException(Messages.ERROR_COMMAND_EXECUTE, gme);
		    }
		}
	 
}
