package tp1.logic.gameobjects;

import tp1.exceptions.ObjectParseException;
import tp1.exceptions.OffBoardException;
import tp1.logic.GameWorld;
import tp1.logic.Position;
import tp1.view.Messages;

public class Pipe extends GameObject{
	 private static final String NAME = "pipe";
	 private static final String SHORTCUT = "p";
	
	 
	private Position destPos;
	

	public Pipe(GameWorld game, Position pos, Position dpos) {
		super(game, pos, NAME, SHORTCUT); 
		this.isSolid = false; 
		this.destPos = dpos;
	}

	private Pipe(Pipe original, GameWorld game,Position dpos) {
		super(original, game);
		this.destPos = dpos;
		
	}
	
	
	protected Pipe create(GameWorld game, Position pos, Position dpos) {
		return new Pipe(game, pos, dpos);
	}

	@Override
	public Pipe copy(GameWorld game) {
		return new Pipe(this, game,this.destPos);
	}
	
	public Pipe() {
		super(NAME, SHORTCUT); 
	}
	
	
	@Override
	public boolean interactWith(GameItem other) {
	    boolean canInteract = other.isInPosition(this.pos.getAbovePosition());

	    if (canInteract) {
	        return other.receiveInteraction(this, destPos); 
	    }

	    return false;
	}
	
	@Override
	public void update() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public String getIcon() {
		// TODO Auto-generated method stub
		return "| |";
	}
	
	@Override 

	public GameObject parse(String objWords[], GameWorld game) throws ObjectParseException, OffBoardException {
		if (objWords[1].equalsIgnoreCase(this.NAME) || objWords[1].equalsIgnoreCase(this.SHORTCUT)) {
			Position pos;
		
			pos = this.parsePosition(objWords[0]);
			Position dpos = this.parsePosition(objWords[2]);
			if(pos == null && pos == null) 
				throw new ObjectParseException(Messages.INVALID_COMMAND_PARAMETERS.formatted(objWords[0]));
			
			if(!pos.isOnBoard()&& !pos.isOnBoard()) {
				throw new OffBoardException(Messages.POSITION_OFF_BOARD.formatted(objWords[0]));
			}
			if (game.isSolid(pos) && game.isSolid(pos)) {
				throw new ObjectParseException(Messages.INVALID_COMMAND_PARAMETERS.formatted(objWords[0]));
			}
			return create(game, pos,dpos);
		}
	    return null;
		
	}

	@Override
	protected GameObject create(GameWorld game, Position pos) {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public String toString() {
		return (this.pos.toString() + " " + this.NAME+ " " + this.destPos.toString() );}
	

}
