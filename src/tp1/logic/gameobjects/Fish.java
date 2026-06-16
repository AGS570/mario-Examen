package tp1.logic.gameobjects;

import tp1.logic.Action;
import tp1.logic.Game;
import tp1.logic.GameWorld;
import tp1.logic.Position;
import tp1.view.Messages;

public class Fish extends MovingObject{

	private static final String NAME = "fish";
	private static final String SHORTCUT = "f";
	
	private int timer;
	public Fish(GameWorld game, Position pos){
		super(game, pos, NAME, SHORTCUT); 
		this.direction = Action.LEFT; 
		this.isSolid = false;
		this.timer = 7;
		if (this.game.isSolid(this.pos.getBelowPosition())) this.isFalling = false; 
		else this.isFalling = true; 
	}

	private Fish(Fish original, GameWorld game) {
		super(original, game);
		this.timer = 7;
	}
	
	public Fish() {
		super(NAME, SHORTCUT); 
		this.timer = 7;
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
	public  boolean receiveInteraction(Water obj) {
		if (obj != null) {
			this.move(Action.UP);
			this.move(Action.UP);
			return true; 
			}
			return false; 
		
	}
	
	@Override
	public  boolean receiveInteraction(Land obj) {
		if (obj != null) {
			this.dead();
			return true; 
			}
			return false; 
		
	}

	@Override
	protected Fish create(GameWorld game, Position pos) {
		return new Fish(game, pos);
	}

	@Override
	public Fish copy(GameWorld game) {
		return new Fish(this, game);
	}


	public void update() {
		if(timer <= 0) { this.throwFire();
			timer = 7;
		}else {
			if(this.isAlive()) this.Movement();
			timer--;
		}
		
	}

	@Override
	public String getIcon() {
		// TODO Auto-generated method stub
		return ("8=>");
	}
	
	private void throwFire() {
		this.game.throwFire(this.pos,this.direction);
	}
	
	
}
