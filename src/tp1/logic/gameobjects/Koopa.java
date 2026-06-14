package tp1.logic.gameobjects;

import tp1.logic.Action;
import tp1.logic.Game;
import tp1.logic.GameWorld;
import tp1.logic.Position;
import tp1.view.Messages;

public class Koopa extends MovingObject{

	private static final String NAME = "koopa";
	private static final String SHORTCUT = "k";
	private Boolean big; 
	
	public Koopa(GameWorld game, Position pos){
		super(game, pos, NAME, SHORTCUT); 
		this.direction = Action.LEFT; 
		this.isSolid = false; 
		if (this.game.isSolid(this.pos.getBelowPosition())) this.isFalling = false; 
		else this.isFalling = true; 
		this.big = true;
	}

	private Koopa(Goomba original, GameWorld game) {
		super(original, game);
		this.big = true;
	}
	
	public Koopa() {
		super(NAME, SHORTCUT);
		this.big = true;
	}
	
	@Override
	public boolean interactWith(GameItem item) {
		 boolean canInteract = item.isInPosition(this.pos);

		    if (canInteract) {
		        return item.receiveInteraction(this); 
		    }

		    return false;
	}

	@Override
	protected GameObject create(GameWorld game, Position pos) {
		return new Koopa(game,pos);
	}
	
	@Override
	public  boolean receiveInteraction(Mario obj) {
			if (obj != null) {
			this.game.addPoints(Game.GOOOMBA_POINTS);
			if(this.big) {
				this.big  = false;
			}else
			{this.dead();
			return true; }
			}
			return false; 
	}
	
	private Koopa(Koopa original, GameWorld game) {
		super(original, game);
		big = true;
	}
	
	@Override
	public GameObject copy(GameWorld game) {
		// TODO Auto-generated method stub
		return new Koopa(this, game);
	}

	@Override
	public void update() {
		// TODO Auto-generated method stub
		if(this.isAlive()) this.Movement();
	}

	@Override
	public String getIcon() {
		if(this.big ) return "K";
		else return "C";
	}


	
}
