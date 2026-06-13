package tp1.logic;

import tp1.exceptions.ActionParseException;
import tp1.view.Messages;

/**
 * Represents the allowed actions in the game
 *
 */
public enum Action {
	LEFT(-1,0), RIGHT(1,0), DOWN(0,1), UP(0,-1), STOP(0,0);
	
	private int x;
	private int y;
	
	public static final Action stringToAction(String s) throws ActionParseException {
		s = s.toLowerCase(); 
		switch (s) {
		case "r":
		case "right":
			return Action.RIGHT;
		case "l":
		case "left": 
			return Action.LEFT; 
		case "d":
		case "down":
			return  Action.DOWN; 
		case "u":
		case "up":
			return Action.UP;
		case "s":
		case "stop":
			return Action.STOP; 
		default:
			throw new ActionParseException(Messages.ILLEGAL_ACTION.formatted(s));
		}
	}
	
	private Action(int x, int y) { 
		this.x=x;
		this.y=y;
	}
	
	public int getX() {
		return x;
	}

	public int getY() {
		return y;
	}
	
	public boolean equals(Action direction) {
		return this.x == direction.getX() && this.y == direction.getY(); 
	}
	
	
	public String toString() {
		switch(this) {
		case RIGHT:
			return "RIGHT";
		case LEFT:
			return "LEFT";
		case DOWN:
			return "DOWN";
		case UP:
			return "UP";
		case STOP:
			return "STOP";
		default:
			return "";
		}
	}
	
	public Action reverse()  {
		switch(this) {
		case RIGHT:
			return Action.LEFT; 
		case LEFT:
			return Action.RIGHT;
		case DOWN:
			return  Action.DOWN; 
		case UP:
			return Action.UP;
		case STOP:
			return Action.STOP; 
		default:
		}
		return null;
	}
}

