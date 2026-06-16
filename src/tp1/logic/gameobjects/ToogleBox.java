package tp1.logic.gameobjects;

import tp1.logic.Game;
import tp1.logic.GameWorld;
import tp1.logic.Position;
import tp1.view.Messages;

public class ToogleBox extends Box{
	private static final String NAME = "tooglebox";
	private static final String SHORTCUT = "tb";
	
	
	public ToogleBox(GameWorld game, Position pos) {
		super(game, pos);
	}

	private ToogleBox(ToogleBox original, GameWorld game) {
		super(original, game);
		this.open = original.open;
	}
	
	public ToogleBox() {
		super(NAME, SHORTCUT); 	}
	

	protected ToogleBox create(GameWorld game, Position pos) {
		return new ToogleBox(game, pos); 
	}

	@Override
	public ToogleBox copy(GameWorld game) {
		return new ToogleBox(this, game);
	}
	
	protected ToogleBox(GameWorld game, Position pos, String open) {
		super(game, pos, open); 
		this.isSolid = true;
		if (open.equals("f")) this.open = false; 
		else this.open = true; 
	}
	
	
	public String getIcon() {
		if(this.open)  return "[ ]"; 
		else return "[?]"; 
	}
	@Override
	public  boolean receiveInteraction(Mario obj) {
		if(!this.open) {
			int p = Game.GOOOMBA_POINTS;
			if(md) p*=2;
			this.game.addPoints(p);
			this.game.openTBox(this.pos.getAbovePosition());
			this.open = true; 
		}
		return true; 
	}
}
