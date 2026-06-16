package tp1.logic;

import java.util.Objects;

import tp1.exceptions.PositionParseException;
import tp1.view.Messages;

/**
 * 
 * TODO: Immutable class to encapsulate and manipulate positions in the game board
 * 
 */
public class Position {

	private int col;
	private int row;
	
	public Position(int row, int col){
		this.row = row; 
		this.col = col; 
		
	}

	public Position(Position original) {
		this.row = original.row;
		this.col = original.col;
	}
	
	public static final Position parsePosition(String s) throws PositionParseException{ 
		 if (s.startsWith("(") && s.endsWith(")") && s.contains(",")) {
		try {
    		String inside = s.substring(1, s.length() - 1); 
	    	String[] parts = inside.split(",");
	    	
	    	if(parts.length == 2) {
	    		int col = Integer.parseInt(parts[0].trim());
	    		int row = Integer.parseInt(parts[1].trim());
	    		Position objPos = new Position(col, row); 
	    		return objPos;
	        }
    	}catch (NumberFormatException e) {
            throw new PositionParseException(Messages.INVALID_POSITION.formatted(s), e);
            }
	}
		 throw new PositionParseException(Messages.INVALID_POSITION.formatted(s));
	}
/*
 * 
	    if (s == null) return null;
	    
	    s = s.trim();

	    if (!s.startsWith("(") || !s.endsWith(")"))
	        return null;

	    String inside = s.substring(1, s.length() - 1);  // "2,3"


	    if (!inside.contains(",")) return null;

	    String[] parts = inside.split(",");


	    if (parts.length != 2) return null;

	    try {
	        int col = Integer.parseInt(parts[0].trim());
	        int row = Integer.parseInt(parts[1].trim());
	        Position objPos = new Position(col, row); 
	        if(objPos.isOnBoard()) return new Position(col, row);
	        else return null; 

	    } catch (NumberFormatException e) {
	        return null;  
	    }
	}*/
	
	@Override
	public int hashCode() {
		return Objects.hash(col, row);
	}
	
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Position other = (Position) obj;
		return col == other.col && row == other.row;
	}
	
	public Position getBelowPosition() {
		int row = this.row + 1; 
		int col = this.col; 
		return new Position(row,col); 
	}
	
	public Position getAbovePosition() {
		int row = this.row - 1; 
		int col = this.col; 
		return new Position(row,col); 
	}
	
	public Position newRelativePosition(Action direction){
		int row = this.row + direction.getY(); 
		int col = this.col + direction.getX(); 
		return new Position(row,col); 
	}
	
	public boolean isOnBoard() {
		return (this.row < Game.DIM_Y && this.row >= 0) && (this.col < Game.DIM_X && this.col >=0);
	}
	
	public String toString() {
		return "("+ this.row + "," + this.col + ")"; 
	}
	public Position getleftPosition() {
		int row = this.row -1; 
		int col = this.col+1; 
		return new Position(row,col); 
	}
	
	public Position getRightPosition() {
		int row = this.row ; 
		int col = this.col-1; 
		return new Position(row,col); 
	}
	public Position getBelowRightPosition() {
		int row = this.row + 1; 
		int col = this.col +1; 
		return new Position(row,col); 
	}
	
	public Position getAboveRightPosition() {
		int row = this.row - 1; 
		int col = this.col+1; 
		return new Position(row,col); 
	}
	
	public Position getBelowLeftPosition() {
		int row = this.row + 1; 
		int col = this.col-1; 
		return new Position(row,col); 
	}
	
	public Position getAboveLeftPosition() {
		int row = this.row - 1; 
		int col = this.col-1; 
		return new Position(row,col); 
	}
	public Action aim(Position Other) {
		if(Other.col < this.col) return Action.LEFT;
		else return Action.RIGHT;
	}
}
