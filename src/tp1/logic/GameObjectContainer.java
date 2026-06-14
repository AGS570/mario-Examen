package tp1.logic;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import tp1.logic.gameobjects.GameItem;
import tp1.logic.gameobjects.GameObject;

public class GameObjectContainer {
	private ArrayList<GameObject> gameObjects; 
	
	public GameObjectContainer(){
		gameObjects = new ArrayList<>(); 
	}
	
	public GameObjectContainer(GameObjectContainer original) {
		if (original == null) {
			throw new IllegalArgumentException("El contenedor original no puede ser nulo");
		}

		// 1. Inicializamos nuestra propia lista vac�a
		this.gameObjects = new ArrayList<>();

		// 2. Recorremos la lista original y clonamos cada objeto individualmente
		for (GameObject obj : original.gameObjects) {
			if (obj != null) {
				
			}
		}
	}
	
	public void add(GameObject object) {
		gameObjects.add(object); 
	}
	
	
	public boolean isSolid(Position pos) {
		for (int i = 0; i < gameObjects.size(); i++) {
			if(gameObjects.get(i).isSolid() && gameObjects.get(i).isInPosition(pos)) return true; 
		}
		return false;
	}
	
	
	public void reset() {
		this.gameObjects.clear();
	}
	
	public boolean doInteraction(GameItem other){
		boolean result = false; 
		 List<GameObject> snapshot = new ArrayList<>(gameObjects);

		    for (GameObject obj : snapshot) {
		        if (!other.isAlive()) break;
		        if (!obj.isAlive()) continue;

		        if (other.interactWith(obj)) result = true;
		        if (obj.interactWith(other)) result = true;
		    }
		return result; 
	}
	
	public String checkPos(Position pos) {
		String icons = ""; 
		for (int i = 0; i < gameObjects.size(); i++) {
			if(gameObjects.get(i).isInPosition(pos)) {
				icons += gameObjects.get(i).getIcon(); 
			}
		}
		return icons; 
	}
	
	public void clean() {
		Iterator<GameObject> it = gameObjects.iterator();
		while (it.hasNext()) {
		    GameObject obj = it.next();
		    if (!obj.isAlive()) {
		        it.remove(); 
		    }
		}
	}
	
	public void update() {
		for (int i = 0; i < gameObjects.size(); i++) {
			gameObjects.get(i).update();
		}
		clean(); 
	}
	/*@Override
	public String toString() {
	    StringBuilder sb = new StringBuilder();
	    for (GameObject obj : gameObjects) {
	        sb.append(obj.toString());
	        sb.append(System.lineSeparator());
	    }
	    return sb.toString();
	    }
	*/
	@Override
	public String toString() {
			    StringBuilder sb = new StringBuilder();
	    for (GameObject obj : gameObjects) {
	        sb.append(obj.toString()).append("\n");
	    }
	    return sb.toString();
	}
	
	
	public void reverseDirections() {
		for(GameObject obj : gameObjects) {
			obj.reverseDirection();
		}
	}
	
	 
	public void freeze() {
		for(GameObject obj : gameObjects) {
			obj.freeze();
		}
	}
	
	}
