package tp1.logic.gameobjects;
import tp1.logic.Position; 
import tp1.logic.Game;
import tp1.logic.GameWorld;
import tp1.view.Messages;
import tp1.exceptions.GameModelException;
import tp1.exceptions.GameParseException;
import tp1.exceptions.ObjectParseException;
import tp1.exceptions.OffBoardException;
import tp1.logic.Action;
import tp1.logic.ActionList;


public class Mario extends MovingObject{
	private static final String NAME = Messages.COMMAND_ADD_MARIO_NAME;
	private static final String SHORTCUT = Messages.COMMAND_ADD_MARIO_SHORTCUT;
	private Boolean big; 
	private boolean moved; 
	private ActionList actions; 
	

	
	public Mario() {
		super(NAME, SHORTCUT); 
	}
	
	
	protected Mario(GameWorld game, Position pos, String big, Action dir) {
		super(game, pos, NAME, SHORTCUT); 
		this.actions = new ActionList(); 
		if (big.equals("b")) this.big = true; 
		else this.big = false; 
		this.direction = dir; 
		if (this.game.isSolid(this.pos.getBelowPosition())) this.isFalling = false; 
		else this.isFalling = true; 
	}
	
	public Mario(GameWorld game, Position pos){
		super(game, pos, NAME, SHORTCUT); 
		this.actions = new ActionList(); 
		this.big = true;  
		this.direction = Action.RIGHT; 
		this.isSolid = false; 
		if (this.game.isSolid(this.pos.getBelowPosition())) this.isFalling = false; 
		else this.isFalling = true; 
	}

	private Mario(Mario original, GameWorld game) {
		super(original, game);
		this.big = original.big;
		this.moved = original.moved;
		this.actions = new ActionList();
	}
	
	
	@Override
	public void onAdded() {
		this.game.newMario(this);
	}
	
	
	@Override
	public Mario parse(String objWords[], GameWorld game) throws ObjectParseException, OffBoardException {
		try {
			Mario m = (Mario) super.parse(objWords, game);
			if (m == null) return null;
		
			if (objWords.length == 4) {
				objWords[3].toLowerCase(); 
				String parsedState = parseState(objWords[3]);
				if (parsedState == null) throw new ObjectParseException(Messages.INVALID_COMMAND_PARAMETERS.formatted(objWords[3]));
				m.setState(parsedState); 
		
				return m;
			}
			return m;
		} catch (OffBoardException obe) {
			throw obe; 
		} catch (ObjectParseException ope) {
			throw ope; 
		}
		
}
	
	protected void setState(String s) {
		if (s.equals("s")){
			this.big = false; 
		}
		else this.big = true; 
	}
	
	private String parseState(String state) {
		state = state.toLowerCase(); 
		switch (state) {
		case "":
		case "b":
		case "big":
			return "b"; 
		case "s": 
		case "small":
			return "s";
		default:
			return null; 
		}
	}
	

	@Override
	public boolean isInPosition(Position pos) {
		if(!this.big) return pos.equals(this.pos); 
		else return this.pos.equals(pos) || this.pos.getAbovePosition().equals(pos); 
	}
	
	@Override
	public boolean interactWith(GameItem other) {
		if(other != null) {
			boolean canInteract; 
			if (this.big) {
				canInteract = other.canIntereact(this.pos.getAbovePosition()); 
				if (!canInteract) {
					canInteract = other.canIntereact(this.pos); 
				}
			}
			else {
				canInteract = other.canIntereact(this.pos); 
			}
			if (canInteract) {
				return other.receiveInteraction(this); 
			}
		}

	    return false;
	}
	
	
	
	public String getIcon() {
		if(this.direction == Action.LEFT) {
			return getIconMovingLeft(); 
		}
		
		else if(this.direction == Action.RIGHT) {
			return getIconMovingRight(); 
		}
		
		else {
			return getIconIddle(); 
		}
	}
	
	
	public String getIconMovingRight() {
		return Messages.MARIO_RIGHT; 
	}
	
	public String getIconMovingLeft() {
		return Messages.MARIO_LEFT;
	}
	
	public String getIconIddle() {
		return Messages.MARIO_STOP; 
	}
	
	

	@Override
	public  boolean receiveInteraction(ExitDoor obj) {
		return true; 
	}
	
	@Override
	public  boolean receiveInteraction(Box obj) {
		return true; 
	}
	
	@Override
	public  boolean receiveInteraction(Goomba obj) {
		if(obj != null) {
			if(!this.isFalling) {;
				if(this.big) this.big = false;
				else {
					this.game.marioDied();
				}
				return true; 
			}
			
			else {
				return true; 
			}
		}
		return false; 
	}
	
	public  boolean receiveInteraction(Fish obj) {
		if(obj != null) {
			if(!this.isFalling) {;
				if(this.big) this.big = false;
				else {
					this.game.marioDied();
				}
				return true; 
			}
			
			else {
				return true; 
			}
		}
		return false; 
	}
	
	public  boolean receiveInteraction(FireBall obj) {
		if(obj != null) {
			if(!this.isFalling) {;
				if(this.big) this.big = false;
				else {
					this.game.marioDied();
				}
				return true; 
			}
			
			else {
				return true; 
			}
		}
		return false; 
	}
	
	
	@Override
	public  boolean receiveInteraction(Mushroom obj) {
		big = true; 
		return true;
	}
	
	 @Override
	 protected boolean canMove(Position newPos) {
		 if(newPos.isOnBoard() && !this.game.isSolid(newPos)) {
				if(this.big) {
					if(newPos.getAbovePosition().isOnBoard() && !this.game.isSolid(newPos.getAbovePosition())) {
						return true; 
					}
					else return false; 
				}
				else {
					return true; 
				}
			}
			else {
				return false; 
			}
	 }
	
	public void update() {
		if(this.actions.getSize() == 0) {
			if(this.direction == Action.UP || this.direction == Action.DOWN) this.direction = Action.RIGHT; 
			this.Movement();
			this.game.doInteractionsFrom(this);
		}
		else {
			this.doActions();
		}
	}
	
	public void setActions(ActionList actions) {
		this.actions = actions; 
	}
	
	private void doActions() {
		for(int i = 0; i < this.actions.getSize(); i++) {
			this.doAction(this.actions.getAction(i));
		}
		this.actions.deleteList();
	}
	
	private boolean moveMario() {
		Position newPos = this.pos.newRelativePosition(this.direction); 
		if(newPos.isOnBoard() && !this.game.isSolid(newPos)) {
			if(this.big) {
				if(newPos.getAbovePosition().isOnBoard() && !this.game.isSolid(newPos.getAbovePosition())) {
					this.pos = newPos; 
					this.game.doInteractionsFrom(this);
					return true; 
				}
				else return false; 
			}
			else {
				this.pos = newPos; 
				this.game.doInteractionsFrom(this);
				return true; 
			}
		}
		else {
			return false; 
		}
	}
	
	
	
	private void doAction(Action action) {
		 this.direction = action;
		  if(this.direction == Action.DOWN) {
			  downAction(); 
		  }
		  else if(moveMario()) this.moved = true;
		  this.game.doInteractionsFrom(this); 
	}
	
	/*private boolean doActions() {
		boolean moved = false; 
		for(int i = 0; i < this.actionList.getSize(); i++) {
			  this.direction = this.actionList.getAction(i);
			  if(this.direction == Action.DOWN) {
				  if(downAction()) moved = true; 
			  }
			  else if(moveMario()) moved = true;
		}
		this.actionList.deleteList();
		return moved; 
	}*/
	
	private void downAction() {
		this.isFalling = true; 
		while(true) {
			Position newPos = this.pos.newRelativePosition(this.direction); 
			if(this.game.isSolid(newPos)) {
				this.isFalling = false; 
				break; 
			}
			else {
				this.pos = newPos; 
				this.game.doInteractionsFrom(this);
				moved = true; 
				if(!this.pos.isOnBoard()) {
					this.dead();
					break; 
				}
			}
			this.game.doInteractionsFrom(this);
		}
	}

	

	protected Mario(Game game, Position pos) {
		this.game = game; 
		this.actions = new ActionList(); 
		this.pos = pos; 
		this.big = true; 
		this.direction = Action.RIGHT; 
		this.isSolid = false; 
		if (this.game.isSolid(this.pos.getBelowPosition())) this.isFalling = false; 
		else this.isFalling = true; 
	}
	
	@Override
	protected GameObject create(GameWorld game, Position pos) {
		return new Mario(game, pos);
	}

	@Override
	public Mario copy(GameWorld game) {
		return new Mario(this, game);
	}

	@Override
	public String toString() {
		String state; 
		if(this.big) state = "Big"; 
		else state = "Small"; 
	
		return super.toString() + " " + state ;}
	




	public void throwGrenade() {
		this.game.throwGrenade(this.pos,this.direction);
	}
	
	}

