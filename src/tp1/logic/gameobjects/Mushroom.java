package tp1.logic.gameobjects;

import tp1.logic.Action;
import tp1.logic.GameWorld;
import tp1.logic.Position;
import tp1.view.Messages;

public class Mushroom extends MovingObject{
	private static final String NAME = Messages.COMMAND_ADD_MUSHROOM_NAME;
	private static final String SHORTCUT = Messages.COMMAND_ADD_MUSHROOM_SHORTCUT;
	
	public Mushroom(GameWorld game, Position pos){
		super(game, pos, NAME, SHORTCUT); 
		this.direction = Action.RIGHT; 
		this.isSolid = false; 
		if (this.game.isSolid(this.pos.getBelowPosition())) this.isFalling = false; 
		else this.isFalling = true; 
	}

	private Mushroom(Mushroom original, GameWorld game) {
		super(original, game);
	}
	
	public Mushroom() {
		super(NAME, SHORTCUT); 
	}
	
	protected Mushroom(GameWorld game, Position pos, Action dir){
		super(game, pos, NAME, SHORTCUT); 
		this.direction = dir; 
		this.isSolid = false; 
		if (this.game.isSolid(this.pos.getBelowPosition())) this.isFalling = false; 
		else this.isFalling = true; 
	}

	
	public void update() {
		this.Movement();
	}
	
	@Override
	public boolean interactWith(GameItem other) {
	    boolean canInteract = other.isInPosition(this.pos);

	    if (canInteract) {
	        return other.receiveInteraction(this); 
	    }

	    return false;
	}
	
	
	@Override
	public  boolean receiveInteraction(Mario obj) {
		this.dead();
		return true; 
	}

	public String getIcon() {
		return Messages.MUSHROOM; 
	}
	
	
	
	@Override
	protected Mushroom create(GameWorld game, Position pos) {
		return new Mushroom(game, pos);
	}

	@Override
	public Mushroom copy(GameWorld game) {
		return new Mushroom(this, game);
	}


}
