package tp1.logic.gameobjects;

import tp1.logic.Action;
import tp1.logic.Game;
import tp1.logic.GameWorld;
import tp1.logic.Position;
import tp1.view.Messages;

public class Lakitu extends MovingObject  {

	private static final String NAME = "lakitu";
	private static final String SHORTCUT = "la";
	
	private int time;
	
	public Lakitu(GameWorld game, Position pos){
		super(game, pos, NAME, SHORTCUT); 
		this.direction = Action.LEFT; 
		this.isSolid = false; 
		this.time = 5; 
	}

	private Lakitu(Lakitu original, GameWorld game) {
		super(original, game);
		this.time = 5;
	}
	
	public Lakitu() {
		super(NAME, SHORTCUT); 
		this.time = 5;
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
			if (obj != null) {
			this.game.addPoints(Game.GOOOMBA_POINTS);
			this.dead();
			return true; 
			}
			return false; 
	}

	@Override
	protected GameObject create(GameWorld game, Position pos) {
		// TODO Auto-generated method stub
		return new Lakitu(game,pos);
	}

	@Override
	public GameObject copy(GameWorld game) {
		// TODO Auto-generated method stub
		return new Lakitu(this,game);
	}

	

	@Override
	public String getIcon() {
		// TODO Auto-generated method stub
		return "(00)";
	}

	@Override
	public void update() {
		// TODO Auto-generated method stub
		if(this.isAlive()) {
			this.Movement();
			if(time > 0) time --;
			else {
				throwGoomba();
				time = 5;
			}
		}
		
	}
	
	@Override
	public void Movement() {
		if(j) this.move(Action.UP);
		else {
			Position newPos = this.pos.newRelativePosition(this.direction); 
			if(!canMove(newPos)) {
				if (this.direction.equals(Action.LEFT)) {
					this.direction = Action.RIGHT;
				}
				else {
					this.direction = Action.LEFT; 
				}
			}
		}
		this.move(this.direction);
	}
	
		private void throwGoomba(){
		this.game.throwGoomba(this.pos);
	}
		

}
