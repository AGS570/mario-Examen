package tp1.logic.gameobjects;
import tp1.logic.Position; 
import tp1.view.Messages;
import tp1.logic.Game;
import tp1.logic.GameWorld;
import tp1.logic.Action; 


public class Goomba extends MovingObject{
	private static final String NAME = Messages.COMMAND_ADD_GOOMBA_NAME;
	private static final String SHORTCUT = Messages.COMMAND_ADD_GOOMBA_SHORTCUT;
	
	public Goomba(GameWorld game, Position pos){
		super(game, pos, NAME, SHORTCUT); 
		this.direction = Action.LEFT; 
		this.isSolid = false; 
		if (this.game.isSolid(this.pos.getBelowPosition())) this.isFalling = false; 
		else this.isFalling = true; 
	}

	private Goomba(Goomba original, GameWorld game) {
		super(original, game);
	}
	
	public Goomba() {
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
		return Messages.GOOMBA; 
	}
	
	@Override
	public  boolean receiveInteraction(Mario obj) {
			if (obj != null) {
			this.game.addPoints(Game.GOOOMBA_POINTS);
			this.dead();
			return true; 
			}
			return false; 
	}
	
	@Override
	public  boolean receiveInteraction(Koopa obj) {
			if (obj != null) {
			this.game.addPoints(Game.GOOOMBA_POINTS);
			this.dead();
			return true; 
			}
			return false; 
	}
	
	
	public void update() {
		if(this.isAlive()) this.Movement();
	}

	@Override
	protected Goomba create(GameWorld game, Position pos) {
		return new Goomba(game, pos);
	}

	@Override
	public Goomba copy(GameWorld game) {
		return new Goomba(this, game);
	}




}
