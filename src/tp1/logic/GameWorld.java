package tp1.logic;

import tp1.logic.gameobjects.GameItem;
import tp1.logic.gameobjects.Mario;

public interface GameWorld {
	public static final int GOOOMBA_POINTS = 100; 
	public static final int BOX_POINTS = 50; 
	
	
	public void addPoints(int points); 
	public void update(); 
	public void marioDied();
	public void doInteractionsFrom(GameItem item);
	public boolean isSolid(Position pos);
	public void marioExited();
	public void newMario(Mario mario); 
	public void openBox(Position pos); 
	public void throwGrenade(Position pos, Action dir);
	void throwFire(Position pos, Action dir);
}
