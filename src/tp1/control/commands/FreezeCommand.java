package tp1.control.commands;

import tp1.exceptions.CommandExecuteException;
import tp1.logic.GameModel;
import tp1.view.GameView;
import tp1.view.Messages;

public class FreezeCommand extends NoParamsCommand{
	
	private static final String NAME = "freeze";
	private static final String SHORTCUT = "fr";
	private static final String DETAILS = "Commeme los huevos";
	private static final String HELP = "Rodrigo es una puta morsa amarilla que se le suben los huevos cuando caga";

	public FreezeCommand() {
		super(NAME, SHORTCUT, DETAILS, HELP); 
	}
	
	public FreezeCommand(String name, String shortcut, String details, String help) {
		super(NAME, SHORTCUT, DETAILS, HELP); 
		// TODO Auto-generated constructor stub
	}

	@Override
	public void execute(GameModel game, GameView view) throws CommandExecuteException {
		// TODO Auto-generated method stub
		game.freeze();
	}

}
