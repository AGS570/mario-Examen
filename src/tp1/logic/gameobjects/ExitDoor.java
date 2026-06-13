package tp1.logic.gameobjects;
import tp1.logic.GameWorld;
import tp1.logic.Position;
import tp1.view.Messages;

public class ExitDoor extends GameObject{
	 private static final String NAME = Messages.COMMAND_ADD_EXIT_DOOR_NAME;
	 private static final String SHORTCUT = Messages.COMMAND_ADD_EXIT_DOOR_SHORTCUT;
	
	public ExitDoor(GameWorld game, Position pos) {
		super(game, pos, NAME, SHORTCUT); 
		this.isSolid = false; 
	}

	private ExitDoor(ExitDoor original, GameWorld game) {
		super(original, game);
	}
	
	
	protected ExitDoor create(GameWorld game, Position pos) {
		return new ExitDoor(game, pos); 
	}

	@Override
	public ExitDoor copy(GameWorld game) {
		return new ExitDoor(this, game);
	}
	
	public ExitDoor() {
		super(NAME, SHORTCUT); 
	}
	
	@Override
	public boolean interactWith(GameItem other) {
	    boolean canInteract = other.isInPosition(this.pos);

	    if (canInteract) {
	        return other.receiveInteraction(this); 
	    }

	    return false;
	}
	
	public String getIcon() {
		return Messages.EXIT_DOOR;
	}
	
	public  void update() {
		
	}
	
	
	@Override
	public  boolean receiveInteraction(Mario obj) {
		this.game.marioExited();
		return true; 
	}
}
