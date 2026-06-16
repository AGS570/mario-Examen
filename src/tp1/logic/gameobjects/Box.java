package tp1.logic.gameobjects;
import tp1.exceptions.ObjectParseException;
import tp1.exceptions.OffBoardException;
import tp1.logic.Game;
import tp1.logic.GameWorld;
import tp1.logic.Position;
import tp1.view.Messages;

public class Box extends GameObject{
	private static final String NAME = Messages.COMMAND_ADD_BOX_NAME;
	private static final String SHORTCUT = Messages.COMMAND_ADD_BOX_SHORTCUT;
	protected boolean open; 

	
	public Box(GameWorld game, Position pos) {
		super(game, pos, NAME, SHORTCUT);
		this.isSolid = true; 
		this.open = false; 
	}

	protected Box(Box original, GameWorld game) {
		super(original, game);
		this.open = original.open;
	}
	
	public Box() {
		super(NAME, SHORTCUT); 
	}
	
	
	
	protected Box(GameWorld game, Position pos, String open) {
		super(game, pos, NAME, SHORTCUT); 
		this.isSolid = true;
		if (open.equals("f")) this.open = false; 
		else this.open = true; 
	}
	
	public Box(String name2, String shortcut2) {
		// TODO Auto-generated constructor stub
		super(name2,shortcut2);
	}

	@Override
	public Box parse(String objWords[], GameWorld game) throws ObjectParseException, OffBoardException {
		try {
		Box obj = (Box) super.parse(objWords, game); 
		if (obj == null) return null;
		if (objWords.length >= 3) {
			String parsedOpen = this.parseOpen(objWords[2]);
			if (parsedOpen != null) obj.setState(parsedOpen);
			else throw new ObjectParseException(Messages.INVALID_COMMAND_PARAMETERS);
				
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
		if (s.equals("f")) this.open = false; 
		else this.open = true; 
	}
	
	private String parseOpen(String open) {
		if (open.equals(Messages.COMMAND_ADD_BOX_EMPTY_NAME) || open.equals(Messages.COMMAND_ADD_BOX_EMPTY_SHORTCUT)){
			return "e"; 
		}
		
		else if (open.equals(Messages.COMMAND_ADD_BOX_FULL_NAME) || open.equals(Messages.COMMAND_ADD_BOX_FULL_SHORTCUT)) {
			return "f"; 
		}
		return null; 
	}
	
	@Override
	public boolean interactWith(GameItem other) {
	    boolean canInteract = other.isInPosition(this.pos.getBelowPosition());

	    if (canInteract) {
	        return other.receiveInteraction(this); 
	    }

	    return false;
	}
	
	public String getIcon() {
		if(this.open)  return Messages.EMPTY_BOX; 
		else return Messages.BOX; 
	}
	
	
	@Override
	public  boolean receiveInteraction(Mario obj) {
		if(!this.open) {
			int p = Game.GOOOMBA_POINTS;
			if(md) p*=2;
			this.game.addPoints(p);
			this.game.openBox(this.pos.getAbovePosition());
			this.open = true; 
		}
		return true; 
	}
	
	
	protected Box create(GameWorld game, Position pos) {
		return new Box(game, pos); 
	}

	@Override
	public Box copy(GameWorld game) {
		return new Box(this, game);
	}
	
	@Override
	public boolean canIntereact(Position pos) {
		return pos.equals(this.pos.getBelowPosition()); 
	}

	@Override
	public void update() {
		if(!this.open) this.game.doInteractionsFrom(this);
		checkMd();
	}
	@Override
	public String toString() {
		String state; 
		if(this.open) state = "f"; 
		else state = "e"; 
		return super.toString() + " " + state; 
	}
}
