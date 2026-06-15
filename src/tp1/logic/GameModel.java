package tp1.logic;

import tp1.exceptions.GameLoadException;
import tp1.exceptions.GameModelException;
import tp1.exceptions.ObjectParseException;
import tp1.exceptions.OffBoardException;
import tp1.logic.gameobjects.GameObject;

public interface GameModel {
	public boolean isRunning();
	public void update();
	public void reset(Integer nLevel);
	public void exit();
	public void setActions(ActionList actions); 
	public void addObject(String[] objWords) throws OffBoardException, ObjectParseException; 
	public void save(String fileName) throws GameModelException;
	public void load(String fileName) throws GameLoadException; 
	public void reverseDirections();
	public void throwGrenade();
	public void teleport(Position Pos)throws  ObjectParseException;
}
