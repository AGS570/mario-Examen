package tp1.control.commands;

import tp1.exceptions.CommandExecuteException;
import tp1.exceptions.CommandParseException;
import tp1.logic.GameModel;
import tp1.view.GameView;
import tp1.view.Messages;

public class LoadCommand extends AbstractCommand {
	
	private static final String NAME = Messages.COMMAND_LOAD_NAME;
	private static final String SHORTCUT = Messages.COMMAND_LOAD_SHORTCUT;
	private static final String DETAILS = Messages.COMMAND_LOAD_DETAILS;
	private static final String HELP = Messages.COMMAND_LOAD_HELP;
	private String fileName;
	
	public LoadCommand() {
		super(NAME, SHORTCUT, DETAILS, HELP);
		// TODO Auto-generated constructor stub
	}
	public LoadCommand(String fileName) {
		super(NAME, SHORTCUT, DETAILS, HELP);
		this.fileName = fileName;
		// TODO Auto-generated constructor stub
	}

	@Override
	public void execute(GameModel game, GameView view) throws CommandExecuteException {
		// TODO Auto-generated method stub
		try {
			game.load(this.fileName);
			view.showGame();
			
		}catch(Exception e) {
			throw new CommandExecuteException(Messages.LOAD_ERROR.formatted(fileName), e);}
	}

	@Override
	public Command parse(String[] commandWords) throws CommandParseException {
		// TODO Auto-generated method stub
		if(matchCommandName(commandWords[0]) ) {
			if(commandWords.length == 2) {
			
				return new LoadCommand(commandWords[1]); 
	    	} else {
	    		throw new CommandParseException(Messages.COMMAND_INCORRECT_PARAMETER_NUMBER);
	    	}
		}
		return null;
	}

}
