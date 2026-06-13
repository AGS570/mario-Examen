package tp1.control.commands;

import tp1.exceptions.CommandExecuteException;
import tp1.exceptions.CommandParseException;
import tp1.logic.GameModel;
import tp1.view.GameView;
import tp1.view.Messages;

public class GranadeCommand extends NoParamsCommand {
	
	private static final String NAME = "grenade";
	private static final String SHORTCUT = "gr";
	private static final String DETAILS = Messages.COMMAND_EXIT_DETAILS;
	private static final String HELP = "Grenade";
	public GranadeCommand(String name, String shorcut, String details, String help) {
		super(NAME, SHORTCUT, DETAILS, HELP);
		// TODO Auto-generated constructor stub
	}
	
	public GranadeCommand() {
		super(NAME, SHORTCUT, DETAILS, HELP);
		// TODO Auto-generated constructor stub
	} 
	@Override
	public void execute(GameModel game, GameView view) throws CommandExecuteException {
		// TODO Auto-generated method stub
		game.throwGrenade();
	}
	
}
