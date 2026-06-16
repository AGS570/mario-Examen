package tp1.control.commands;

import tp1.exceptions.CommandExecuteException;
import tp1.logic.GameModel;
import tp1.view.GameView;
import tp1.view.Messages;

public class JumpCommand extends NoParamsCommand{
	
	private static final String NAME = "jump";
	private static final String SHORTCUT = "j";
	private static final String DETAILS = "[j]";
	private static final String HELP = "jumppea y o s q mas no se ingles";

	
	public JumpCommand() {
			super(NAME, SHORTCUT, DETAILS, HELP); 
	}
			
	@Override
	public void execute(GameModel game, GameView view) throws CommandExecuteException {
		    game.jump(); 	
	}

	
	
	
}
