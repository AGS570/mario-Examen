package tp1.logic.gameobjects;

import tp1.exceptions.ObjectParseException;
import tp1.exceptions.OffBoardException;
import tp1.logic.GameWorld;
import tp1.logic.Position;
import tp1.view.Messages;

public class Plant extends GameObject{
	
	private static final String NAME = "plant";
	private static final String SHORTCUT = "p";
	private int time;
	private boolean visible; 

	public Plant(GameWorld game, Position pos) {
		super(game, pos, NAME, SHORTCUT);
		this.isSolid = false; 
		this.time = 3;
		this.visible = true; 
	}

	private Plant(Plant original, GameWorld game) {
		super(original, game);
		this.visible = original.visible;
	}
	
	public Plant() {
		super(NAME, SHORTCUT); 
	}
	
	
	
	protected Plant(GameWorld game, Position pos, String open) {
		super(game, pos, NAME, SHORTCUT); 
		this.isSolid = false;
		if (open.equals("f")) this.visible = false; 
		else this.visible = true; 
	}
	
	
	
	@Override
	public boolean interactWith(GameItem other) {
		 boolean canInteract = other.isInPosition(this.pos.getBelowPosition());

		    if (canInteract) {
		        return other.receiveInteraction(this); 
		    }
			return false;
	}
	
	@Override
	public Plant parse(String objWords[], GameWorld game) throws ObjectParseException, OffBoardException {
		try {
		Plant obj = (Plant) super.parse(objWords, game); 
		if (obj == null) return null;
		if (objWords.length >= 4) {
			try {
				
				obj.setState(objWords[2]);
				obj.time = Integer.parseInt(objWords[3]);
			}catch(NumberFormatException e) {				
				throw new ObjectParseException(Messages.INVALID_COMMAND_PARAMETERS + e.getMessage());
			}
				
		}
	    return obj;
		}catch (ObjectParseException ope) {
			throw ope;
		}
		catch (OffBoardException obe) {
			throw obe; 
		}
	}

	protected void setState(String s) {
		if (s.equals("v")) this.visible = false; 
		else this.visible = true; 
	}
	@Override
	protected GameObject create(GameWorld game, Position pos) {
		// TODO Auto-generated method stub
		return new Plant(game,pos);
	}

	@Override
	public GameObject copy(GameWorld game) {
		// TODO Auto-generated method stub
		return new Plant(this,game);
	}

	@Override
	public void update() {
		// TODO Auto-generated method stub
		if(this.visible)this.game.doInteractionsFrom(this);
		time --;
		if(time == 0) {
			if(visible) this.visible = false;
			else this.visible = true;
			this.time  = 3;
		}
	}

	@Override
	public String getIcon() {
		if(visible) return "P";
		else return " ";
	}
	@Override
	public String toString() {
		String state; 
		if(this.visible) state = "v"; 
		else state = "n"; 
		String timer = Integer.toString(time);
		return super.toString() + " " + state+ " "+ timer; 
	}
}
