package tp1.logic.gameobjects;

import tp1.exceptions.ActionParseException;
import tp1.exceptions.GameModelException;
import tp1.exceptions.GameParseException;
import tp1.exceptions.ObjectParseException;
import tp1.exceptions.OffBoardException;
import tp1.logic.Action;
import tp1.logic.Game;
import tp1.logic.GameWorld;
import tp1.logic.Position;
import tp1.view.Messages;

public abstract class MovingObject extends GameObject{
	protected Action direction; 
	protected boolean isFalling; 
	protected boolean j;

	
	protected MovingObject(GameWorld game, Position pos) {
		super(game, pos); 
		j = false;
	}
	
	protected MovingObject(GameWorld game, Position pos, String name, String shortcut) {
	    super(game, pos, name, shortcut);
	    j = false;
	}

	protected MovingObject(MovingObject original, GameWorld game) {
		super(original, game);
		this.direction = original.direction;
		this.isFalling = original.isFalling;
		j = false;
	}
	
	
	public MovingObject() {
		super(); 
		j = false;
	}
	
	public MovingObject(String name, String shortcut) {
		super(name, shortcut); 
	}
	
	@Override
	public GameObject parse(String[] objWords, GameWorld game) throws ObjectParseException, OffBoardException {
		try {
	    MovingObject base = (MovingObject) super.parse(objWords, game);
	    if (base == null) return null;
	    
	    if (objWords.length >= 3) {
			try {
				Action parsedAct;
				parsedAct = Action.stringToAction(objWords[2]);
				base.setDirection(parsedAct);
			} catch (ActionParseException ape) {
				// TODO Auto-generated catch block
				throw new ObjectParseException(Messages.INVALID_COMMAND_PARAMETERS.formatted(objWords[2]), ape);
			}
	     
	    }
	    return base;
		}catch (ObjectParseException ope) {
			throw ope;
		}
		catch (OffBoardException obe) {
			throw obe; 
		}

	}
	
	protected void setDirection(Action act) {
		this.direction = act;
	}
	
	public void Movement() {
		if(j) this.move(Action.UP);
		else {
			
		if(this.game.isSolid(this.pos.getBelowPosition())) {
			this.isFalling = false; 
			Position newPos = this.pos.newRelativePosition(this.direction); 
			if(!canMove(newPos)) {
				if (this.direction.equals(Action.LEFT)) {
					this.direction = Action.RIGHT;
				}
				else {
					this.direction = Action.LEFT; 
				}
			}
			this.move(this.direction);
		}
		else {
			this.isFalling = true; 
			this.move(Action.DOWN); 
			if(!this.pos.isOnBoard()) this.dead(); 
		}
		}
		j = false;
		this.game.doInteractionsFrom(this);
			
	}
	
	
	protected boolean canMove(Position newPos) {
		return newPos.isOnBoard() && !this.game.isSolid(newPos);
	}
	
	protected void move(Action dir) {
		this.pos = this.pos.newRelativePosition(dir); 
	}
	
	@Override
	public String toString() {
		return super.toString() + " " + this.direction.toString() ;
	}
	
	@Override
	public void reverseDirection() {
		this.direction = this.direction.reverse();
	}
	@Override 
	public void jump() {
		j = true;
	}
}
