package tp1.control.commands;

import tp1.exceptions.CommandExecuteException;
import tp1.logic.GameModel;
import tp1.view.GameView;
import tp1.view.Messages;

public class ReverseDirectionCommand extends NoParamsCommand{

	private static final String NAME = "reverse";
    private static final String SHORTCUT = "re";
    private static final String DETAILS = "reverseDirections";
    private static final String HELP = Messages.COMMAND_HELP_HELP;
	
	public ReverseDirectionCommand(String name, String shortcut, String details, String help) {
		super(NAME, SHORTCUT, DETAILS, HELP);
		// TODO Auto-generated constructor stub
	}

	public ReverseDirectionCommand() {
		super(NAME, SHORTCUT, DETAILS, HELP);
		// TODO Auto-generated constructor stub
	}
	@Override
	public void execute(GameModel game, GameView view) throws CommandExecuteException {
		// TODO Auto-generated method stub
		game.reverseDirections();
	}

}
