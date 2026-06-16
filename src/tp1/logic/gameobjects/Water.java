package tp1.logic.gameobjects;

import tp1.logic.GameWorld;
import tp1.logic.Position;
import tp1.view.Messages;

public class Water extends GameObject{
	private static final String NAME = "water";
	private static final String SHORTCUT = "w";

	public Water(GameWorld game, Position pos) {
		super(game, pos, NAME, SHORTCUT);
		this.isSolid = false; 
	}

	private Water(Water original, GameWorld game) {
		super(original, game);
		this.isSolid = false; 
	}
	
	public Water() {
		super(NAME, SHORTCUT);
		this.isSolid = false; 
	}

	
	protected Water create(GameWorld game, Position pos) {
		return new Water(game,pos); 
	}

	@Override
	public Water copy(GameWorld game) {
		return new Water(this, game);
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
	public void update() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public String getIcon() {
		// TODO Auto-generated method stub
		return "w";
	}

}
