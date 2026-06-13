package tp1.control.commands;


import tp1.view.GameView;
import tp1.view.Messages;
import tp1.exceptions.CommandExecuteException;
import tp1.exceptions.CommandParseException;
import tp1.logic.ActionList;
import tp1.logic.Game;
import tp1.logic.GameModel;

public class ActionCommand extends AbstractCommand{
	 private static final String NAME = Messages.COMMAND_ACTION_NAME;
	 private static final String SHORTCUT = Messages.COMMAND_ACTION_SHORTCUT;
	 private static final String DETAILS = Messages.COMMAND_ACTION_DETAILS;
	 private static final String HELP = Messages.COMMAND_ACTION_HELP;
	 private ActionList actions; 
	 
	 public ActionCommand() {
		 super(NAME, SHORTCUT, DETAILS, HELP);
		 this.actions = new ActionList(); 
	 }
	 
	 public ActionCommand(ActionList actions) {
		 super(NAME, SHORTCUT, DETAILS, HELP);
		 this.actions = actions; 
	 }
	 
	 public ActionCommand parse(String[] commandWords) throws CommandParseException {
		 if(matchCommandName(commandWords[0]) ) {
			 if(commandWords.length > 1) {
				for(int i = 1; i < commandWords.length; i++) {
					commandWords[i].toLowerCase(); 
					if(!this.actions.addAction(commandWords[i])) 
						throw new CommandParseException(Messages.INVALID_COMMAND_PARAMETERS.formatted(commandWords[i]));
				}
				return new ActionCommand(this.actions); 
	    	}
			 
		  	else {
			 	throw new CommandParseException(Messages.COMMAND_INCORRECT_PARAMETER_NUMBER);
		 	}
		 }
		 return null; 
		 
	 }
	 
	 public void execute(GameModel game, GameView view) throws CommandExecuteException {
		 game.setActions(this.actions); 
		 game.update();
		 view.showGame();
	 }
}
