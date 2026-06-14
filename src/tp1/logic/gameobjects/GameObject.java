package tp1.logic.gameobjects;


import tp1.exceptions.GameModelException;
import tp1.exceptions.GameParseException;
import tp1.exceptions.ObjectParseException;
import tp1.exceptions.OffBoardException;
import tp1.exceptions.PositionParseException;
import tp1.logic.GameWorld;
import tp1.logic.Position;
import tp1.view.Messages;


public abstract class GameObject implements GameItem { // TODO 

	protected Position pos; // If you can, make it private.
	private boolean isAlive;
	protected GameWorld game; 
	protected boolean isSolid; 
	private final String name;
	private final String shortcut;
	protected boolean isFreezed;
	protected int frtime;
	
	public GameObject(GameWorld game, Position pos, String name, String shortcut) {
		this.isAlive = true;
		this.pos = pos;
		this.game = game;
		this.name = name;
		this.shortcut = shortcut; 
		this.isFreezed = false;
		frtime = 0;
	}

	protected GameObject(GameObject original, GameWorld game) {
		this.isAlive = original.isAlive;
		this.pos = new Position(original.pos);
		this.game = game;
		this.isSolid = original.isSolid;
		this.name = original.name;
		this.shortcut = original.shortcut;
		this.isFreezed = false;
		frtime=0;
	}
	
	protected GameObject(GameWorld game, Position pos) {
		this.isAlive = true;
		this.pos = pos;
		this.game = game;
		this.name = null;
		this.shortcut = null; 
		this.isFreezed = true;
		frtime=0;
	}
	
	public GameObject(String name, String shortcut) {
	    this.name = name;
	    this.shortcut = shortcut;
	}
	
	public GameObject() {
		this.name = null;
		this.shortcut = null; 
	}
	
	protected Position getPos() {
		return this.pos;
	}
	
	public boolean isInPosition(Position p) {
		return this.pos.equals(p); 
	}
 	
	
	public boolean isAlive() {
		return isAlive;
	}
	
	
	public boolean canIntereact(Position pos) {
		return this.isInPosition(pos); 
	}
	
	public void onAdded() {
		
	}
	
	
	public GameObject parse(String objWords[], GameWorld game) throws ObjectParseException, OffBoardException {
		if (objWords[1].equalsIgnoreCase(this.name) || objWords[1].equalsIgnoreCase(this.shortcut)) {
			Position pos;
		
			pos = this.parsePosition(objWords[0]);
			if(pos == null) 
				throw new ObjectParseException(Messages.INVALID_COMMAND_PARAMETERS.formatted(objWords[0]));
			
			if(!pos.isOnBoard()) {
				throw new OffBoardException(Messages.POSITION_OFF_BOARD.formatted(objWords[0]));
			}
			if (game.isSolid(pos)) {
				throw new ObjectParseException(Messages.INVALID_COMMAND_PARAMETERS.formatted(objWords[0]));
			}
			return create(game, pos);
		}
	    return null;
		
	}
	
	protected abstract GameObject create(GameWorld game, Position pos);

	public abstract GameObject copy(GameWorld game);
	//--------------no hace throw porque esta en position
	protected Position parsePosition(String s) throws ObjectParseException { 
		Position pos;
		try {
			pos = Position.parsePosition(s);
			
			return pos;
		} catch (PositionParseException e) {
			// TODO Auto-generated catch block
			throw new ObjectParseException(Messages.INVALID_COMMAND_PARAMETERS.formatted(s),e);		}
	}
	public boolean isInBoard() {
		return this.pos.isOnBoard();
	}
	
	public void dead(){
		this.isAlive = false;
	}
	
	// TODO implement and decide, Which one is abstract?
	public boolean isSolid() {
		return isSolid; 
	}
	
	public abstract void update(); 
	
	public abstract String getIcon();
	
	public  boolean receiveInteraction(Land obj) {
		return false; 
	}
	public  boolean receiveInteraction(ExitDoor obj) {
		return false; 
	}
	public  boolean receiveInteraction(Mario obj) {
		return false; 
	}
	public  boolean receiveInteraction(Goomba obj) {
		return false; 
	}
	public  boolean receiveInteraction(Mushroom obj) {
		return false; 
	}
	public  boolean receiveInteraction(Box obj) {
		return false; 
	}
	public  boolean receiveInteraction(Grenade obj) {
		this.dead();
		return true; 
	}
	
	@Override
	public boolean receiveInteraction(Koopa koopa) {
		// TODO Auto-generated method stub
		return false;
	}

	// Not mandatory but recommended
	@Override
	public String toString() {
		return (this.pos.toString() + " " + this.name);} 
	
	public void reverseDirection() {
	}
	
	public void freeze() {
		this.isFreezed = true;
		this.frtime = 5;
	}
	
}


