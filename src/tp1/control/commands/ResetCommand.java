package tp1.control.commands;


import tp1.exceptions.CommandExecuteException;
import tp1.exceptions.CommandParseException;
import tp1.logic.GameModel;
import tp1.view.GameView;
import tp1.view.Messages;

public class ResetCommand extends AbstractCommand{
	 private static final String NAME = Messages.COMMAND_RESET_NAME;
	 private static final String SHORTCUT = Messages.COMMAND_RESET_SHORTCUT;
	 private static final String DETAILS = Messages.COMMAND_RESET_DETAILS;
	 private static final String HELP = Messages.COMMAND_RESET_HELP;
	 private Integer nLevel; 
	 
	public ResetCommand() {
		super(NAME, SHORTCUT, DETAILS, HELP); 
		this.nLevel = 1; 
	}
	
	public ResetCommand(Integer nLevel) {
		super(NAME, SHORTCUT, DETAILS, HELP); 
		this.nLevel = nLevel; 
	}
	
	/*private int processInput(String number) {
		 if (number.equals("0")) {
			 return 0; 
		 }
		 
		 else if (number.equals("1")) {
			 return 1;
		 }
		 
		 else if (number.equals("-1")) {
			 return -1; 
		 }
		 
		 
		 return -2; 
	}
	*/
	
	@Override
	public ResetCommand parse(String[] commandWords) throws CommandParseException{
		if(matchCommandName(commandWords[0])) {
			if(commandWords.length > 1) {
				try {
				int param = Integer.parseInt(commandWords[1]);
				return new ResetCommand(param); }
				catch(NumberFormatException nfe) {
					throw new CommandParseException(Messages.INVALID_COMMAND_PARAMETERS.formatted(commandWords[1]), nfe);
				}
			}
			else return new ResetCommand(null); 
    	}
		return null;
	}
	
	@Override
	public void execute(GameModel game, GameView view) throws CommandExecuteException {
		game.reset(this.nLevel);
		view.showGame();
	}
}
