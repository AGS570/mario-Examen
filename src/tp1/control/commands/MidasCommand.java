package tp1.control.commands;

import tp1.exceptions.CommandExecuteException;
import tp1.logic.GameModel;
import tp1.view.GameView;
import tp1.view.Messages;

public class MidasCommand extends NoParamsCommand{

	private static final String NAME = "midas";
	private static final String SHORTCUT = "m";
	private static final String DETAILS = "[m]idas";
	private static final String HELP = "m[midas]";
	
	
	public MidasCommand() {
		super(NAME, SHORTCUT, DETAILS, HELP);
		// TODO Auto-generated constructor stub
	} 

	@Override
	public void execute(GameModel game, GameView view) throws CommandExecuteException {
		// TODO Auto-generated method stub
		game.midas();
	}

}
