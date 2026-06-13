package tp1.logic.gameobjects;
import tp1.logic.GameWorld;
import tp1.view.Messages; 
import tp1.logic.Position;

public class Land extends GameObject{
	private static final String NAME = Messages.COMMAND_ADD_LAND_NAME;
	private static final String SHORTCUT = Messages.COMMAND_ADD_LAND_SHORTCUT;

	public Land(GameWorld game, Position pos) {
		super(game, pos, NAME, SHORTCUT);
		this.isSolid = true; 
	}

	private Land(Land original, GameWorld game) {
		super(original, game);
	}
	
	public Land() {
		super(NAME, SHORTCUT); 
	}

	
	protected Land create(GameWorld game, Position pos) {
		return new Land(game, pos); 
	}

	@Override
	public Land copy(GameWorld game) {
		return new Land(this, game);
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
		return Messages.LAND; 
	}
	
	public  void update() {
		
	}
}
