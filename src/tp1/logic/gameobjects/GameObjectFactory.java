package tp1.logic.gameobjects;

import java.util.Arrays;
import java.util.List;

import tp1.exceptions.GameModelException;
import tp1.exceptions.GameParseException;
import tp1.exceptions.ObjectParseException;
import tp1.exceptions.OffBoardException;
import tp1.logic.GameWorld;
import tp1.logic.Position;
import tp1.view.Messages;



public class GameObjectFactory {
	private static final List<GameObject> availableObjects = Arrays.asList(
			new Mario(),
			new ExitDoor(),
			new Goomba(),
			new Land(),
			new Mushroom(),
			new Box(),
			new Grenade(),
			new Water(),
			new Fish(),
			new FireBall()
	);
	
	//--------------------Revisar
	 public static GameObject parse(String[] objWords, GameWorld game) throws ObjectParseException, OffBoardException {
		 try {
		 	GameObject parsed = null;
	        for (GameObject proto : availableObjects) {
	        	
	        	 parsed = proto.parse(objWords, game);
	        	if(parsed != null)
	        		return parsed;   
	    		}
		 } 
		 catch (OffBoardException e) {
			 throw e; 
		 }
		 catch (ObjectParseException e) {
			 throw e;
		 }
		 
		 throw new ObjectParseException(Messages.INVALID_GAME_OBJECT.formatted(objWords[1]));
	        	
	        
			//throw new ObjectParseException(Messages.INVALID_GAME_OBJECT,ope);
	 
	
	 
}
}
