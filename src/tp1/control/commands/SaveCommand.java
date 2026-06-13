package tp1.control.commands;

import tp1.exceptions.CommandExecuteException;
import tp1.exceptions.CommandParseException;
import tp1.logic.GameModel;
import tp1.view.GameView;
import tp1.view.Messages;

public class SaveCommand extends AbstractCommand{
	
	private static final String NAME = Messages.COMMAND_SAVE_NAME;
	private static final String SHORTCUT = Messages.COMMAND_SAVE_SHORTCUT;
	private static final String DETAILS = Messages.COMMAND_SAVE_DETAILS;
	private static final String HELP =	 Messages.COMMAND_SAVE_HELP;
	private String filename; 
	
	public SaveCommand() {
		super(NAME, SHORTCUT, DETAILS, HELP); 
		this.filename = null; 
	}
	
	public SaveCommand(String filename) {
		super(NAME, SHORTCUT, DETAILS, HELP); 
		this.filename = filename; 
	}
	
	@Override
	public SaveCommand parse(String[] commandWords) throws CommandParseException{
		if(matchCommandName(commandWords[0])) {
			if(commandWords.length > 1) {
				return new SaveCommand(commandWords[1]); 
			}
			else {
				throw new CommandParseException(Messages.INVALID_COMMAND_PARAMETERS.formatted(commandWords[1]));
			}
	 	}
		return null; 
	}
	
	@Override
	public void execute(GameModel game, GameView view) throws CommandExecuteException {
	    try {
			game.save(this.filename);
			view.showMessage("Game saved to " + this.filename);
		} catch (Exception e) {
			throw new CommandExecuteException(e.getMessage(), e);
		} 	
	}

	

}
