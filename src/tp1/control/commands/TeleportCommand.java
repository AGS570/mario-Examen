package tp1.control.commands;

import java.util.Arrays;

import tp1.exceptions.CommandExecuteException;
import tp1.exceptions.CommandParseException;
import tp1.exceptions.GameModelException;
import tp1.exceptions.OffBoardException;
import tp1.exceptions.PositionParseException;
import tp1.logic.GameModel;
import tp1.logic.Position;
import tp1.view.GameView;
import tp1.view.Messages;

public class TeleportCommand extends AbstractCommand{
	
	private static final String NAME = "teleport";
	 private static final String SHORTCUT = "tl";
	 private static final String DETAILS = "teleport to given coordinates";
	 private static final String HELP = "telepot to given coordinates";
	 private String[] objWords; 
	
	 private Position Pos;

	public TeleportCommand(String name, String shorcut, String details, String help) {
		super(NAME, SHORTCUT, DETAILS, HELP);
		 this.objWords = objWords; 
		 this.Pos = null;
		// TODO Auto-generated constructor stub
	}

	public TeleportCommand() {
		super(NAME, SHORTCUT, DETAILS, HELP);
		 this.objWords = objWords; 
		 this.Pos = null;
		// TODO Auto-generated constructor stub
	}

	public TeleportCommand(Position Pos) {
		super(NAME, SHORTCUT, DETAILS, HELP);
		 this.objWords = objWords; 
		 this.Pos = Pos;
		// TODO Auto-generated constructor stub
	}

	
	 private TeleportCommand(String[] objWords, String objectDescription) {
		 super(NAME, SHORTCUT, DETAILS, HELP);
		 this.objWords = objWords; 
		 this.Pos = null;
	 }
	 
	@Override
	public void execute(GameModel game, GameView view) throws CommandExecuteException {
		// TODO Auto-generated method stub
		try {
			game.teleport(this.Pos);
			view.showGame();
		} catch (GameModelException gme) {
    		throw new CommandExecuteException(Messages.ERROR_COMMAND_EXECUTE, gme);
		}
	}

	@Override
	public Command parse(String[] commandWords) throws CommandParseException {
		if (this.matchCommandName(commandWords[0])) {
			 if(commandWords.length ==3) {
				 try {
					 int row  = Integer.parseInt(commandWords[1]);
					 int col =  Integer.parseInt(commandWords[2]);
					 this.Pos = new Position(row,col);
					 if(!this.Pos.isOnBoard()) throw new OffBoardException("Off board");
					 return new TeleportCommand(this.Pos);
				 }catch(OffBoardException ppe) {
					 throw new CommandParseException(Messages.COMMAND_INCORRECT_PARAMETER_NUMBER);
				 }catch(NumberFormatException ppe) {
					 throw new CommandParseException(Messages.COMMAND_INCORRECT_PARAMETER_NUMBER);
				 }
	 
			 }else
				 throw new CommandParseException(Messages.COMMAND_INCORRECT_PARAMETER_NUMBER);
		 }
		 
		 return null;

	}
	
	

}
