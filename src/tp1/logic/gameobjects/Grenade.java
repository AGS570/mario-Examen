package tp1.logic.gameobjects;

import tp1.logic.Action;
import tp1.logic.GameWorld;
import tp1.logic.Position;
import tp1.view.Messages;

public class Grenade extends MovingObject{
	private static final String NAME = "Grenade";
	private static final String SHORTCUT = "gr";
	
	private int time;
	private boolean ex;
	
	public Grenade(GameWorld game, Position pos, Action dir) {
		super(game,pos,NAME,SHORTCUT);
		this.direction = dir;
		this.time = 2;
		this.ex = false;
	}
	
	public Grenade() {
		super(NAME,SHORTCUT);
		this.direction = Action.RIGHT;
		this.time = 2;
		this.ex = false;
	}

	@Override
	public boolean interactWith(GameItem item) {
		// TODO Auto-generated method stub
		boolean inter = isInRange(item);
		if(inter && ex) {
			return item.receiveInteraction(this);
		}
		return false;
	}

	@Override
	protected GameObject create(GameWorld game, Position pos) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public GameObject copy(GameWorld game) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void update() {
		// TODO Auto-generated method stub
		if(time > 0 && this.isAlive() ) {
			time--;
			this.Movement();
			
		}else {
			ex = true;
			this.Movement();
			this.dead();
		}
	}

	@Override
	public String getIcon() {
		// TODO Auto-generated method stub
		return "G";
	}
	
	private boolean isInRange(GameItem other) {
		if(other.isInPosition(this.pos.getleftPosition())) return true;
		if(other.isInPosition(this.pos.getAboveLeftPosition())) return true;
		if(other.isInPosition(this.pos.getAbovePosition())) return true;
		if(other.isInPosition(this.pos.getAboveRightPosition())) return true;
		if(other.isInPosition(this.pos.getleftPosition())) return true;
		if(other.isInPosition(this.pos.getBelowLeftPosition())) return true;
		if(other.isInPosition(this.pos.getRightPosition())) return true;
		if(other.isInPosition(this.pos.getBelowPosition())) return true;
		return false;
	}
	

}
