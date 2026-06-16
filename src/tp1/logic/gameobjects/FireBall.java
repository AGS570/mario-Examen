package tp1.logic.gameobjects;

import tp1.logic.Action;
import tp1.logic.Game;
import tp1.logic.GameWorld;
import tp1.logic.Position;
import tp1.view.Messages;

public class FireBall extends MovingObject{

	private static final String NAME = "fire";
	private static final String SHORTCUT = "fi";

	private int life;
	public FireBall(GameWorld game, Position pos){
		super(game, pos, NAME, SHORTCUT); 
		this.direction = Action.LEFT; 
		this.isSolid = false; 
		this.life = 5;
		if (this.game.isSolid(this.pos.getBelowPosition())) this.isFalling = false; 
		else this.isFalling = true; 
	}

	public FireBall(GameWorld game, Position pos,Action dir){
		super(game, pos, NAME, SHORTCUT); 
		this.direction = dir;
		this.isSolid = false; 
		if (this.game.isSolid(this.pos.getBelowPosition())) this.isFalling = false; 
		else this.isFalling = true; 
	}

	
	private FireBall(FireBall original, GameWorld game) {
		super(original, game);
	}
	
	public FireBall() {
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
	
	@Override
	protected FireBall create(GameWorld game, Position pos) {
		return new FireBall(game, pos);
	}

	@Override
	public FireBall copy(GameWorld game) {
		return new FireBall(this, game);
	}



	public void update() {
		if(life <= 0) this.dead();
		else {
			if(this.isAlive()) this.Movement();
			life--;
		}
		
	}
	@Override
	public String getIcon() {
		// TODO Auto-generated method stub
		return "*";
	}
	
	@Override
	public  boolean receiveInteraction(Mario obj) {
			if (obj != null) {
			this.dead();
			return true; 
			}
			return false; 
	}

}
