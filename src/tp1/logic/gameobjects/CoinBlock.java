package tp1.logic.gameobjects;

import tp1.exceptions.ObjectParseException;
import tp1.exceptions.OffBoardException;
import tp1.logic.Game;
import tp1.logic.GameWorld;
import tp1.logic.Position;
import tp1.view.Messages;

public class CoinBlock extends GameObject{
	private static final String NAME = "Coin Block";
	private static final String SHORTCUT = "cb";
	private boolean open; 
	private int lives;
	

	public CoinBlock(GameWorld game, Position pos) {
		super(game, pos, NAME, SHORTCUT);
		this.isSolid = true; 
		this.open = false;
		this.lives = 3;
	}

	private CoinBlock(CoinBlock original, GameWorld game) {
		super(original, game);
		this.lives = original.lives;
		this.open = original.open;
	}
	
	public CoinBlock() {
		super(NAME, SHORTCUT); 
		this.open = false;
		this.lives = 3;
	}
	
	@Override
	public CoinBlock parse(String objWords[], GameWorld game) throws ObjectParseException, OffBoardException {
		try {
		CoinBlock obj = (CoinBlock) super.parse(objWords, game); 
		if (obj == null) return null;
		if (objWords.length >= 3) {
			try {
				
				obj.setState(objWords[2]);
			}catch(ObjectParseException e) {				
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
	
	protected void setState(String s) throws ObjectParseException{
		try {
			
			int l = Integer.parseInt(s);
			this.lives = l;
			if (l > 0) this.open = false; 
			else this.open = true; 
		}catch(NumberFormatException e) {
			throw new ObjectParseException("Estado De coinblock mal");
		}
	}
	
	protected CoinBlock(GameWorld game, Position pos, String open) {
		super(game, pos, NAME, SHORTCUT); 
		this.isSolid = true;
		if (open.equals("f")) this.open = false; 
		else this.open = true; 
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
	protected GameObject create(GameWorld game, Position pos) {
		// TODO Auto-generated method stub
		return new CoinBlock(game,pos);
	}

	@Override
	public GameObject copy(GameWorld game) {
		// TODO Auto-generated method stub
		return new CoinBlock(this,game);
	}

	@Override
	public void update() {
		// TODO Auto-generated method stub
		
	}

	public String getIcon() {
		if(!this.open)  return "[?]";
		else return "[ ]"; 
	}
	
	
	@Override
	public  boolean receiveInteraction(Mario obj) {
		if(!this.open) {
			this.game.addPoints(Game.BOX_POINTS);
			this.lives --;
			if(lives <= 0) open = true;
			
			
	
		}
		return true; 
	}
	

}
