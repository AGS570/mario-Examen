package tp1.logic;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

import tp1.exceptions.GameLoadException;
import tp1.logic.gameobjects.GameObject;
import tp1.logic.gameobjects.GameObjectFactory;
import tp1.logic.gameobjects.Mario;
import tp1.view.Messages;

public class FileGameConfiguration implements GameConfiguration {
	private int remainingTime;
	private int points;
	private int lives;
	private List<GameObject> gameObjects;
	private GameWorld game;
	private String fileName; 
	
	public FileGameConfiguration(String fileName, GameWorld game) throws GameLoadException {
		this.fileName = fileName; 
		this.game = game;
	    this.gameObjects = new ArrayList<>();

	    try (BufferedReader r = new BufferedReader(new FileReader(fileName))) {
	        String line = r.readLine();

	        if (line == null) {
	            throw new GameLoadException(Messages.FILE_NOT_FOUND.formatted("Empty file"));
	        }
	        

	        parseLine(line);

	        while ((line = r.readLine()) != null) {
	            parseObjects(line, game);
	        }

	    } catch (GameLoadException gle) {
	        throw gle;
	    } catch (Exception e) {
	        throw new GameLoadException(Messages.LOAD_ERROR.formatted(fileName), e);
	    }
	}
	
	@Override
	public int getRemainingTime() {
		// TODO Auto-generated method stub
		return this.remainingTime;
	}

	@Override
	public int getPoints() {
		// TODO Auto-generated method stub
		return this.points;
	}
	
	

	@Override
	public int getLives() {
		
		// TODO Auto-generated method stub
		return this.lives;
	}
	
	@Override
	public String getFileName() {
		return this.fileName; 
	}


	@Override
	public List<GameObject> getGameObjects() {
		List<GameObject> copy = new ArrayList<>();
		for (GameObject object : this.gameObjects) {
			copy.add(object.copy(this.game));
		}
		return copy;
	}
	
	//---------------------- leer time, point, lives
	public void parseLine(String line) throws GameLoadException {
	    if (line == null || line.isBlank())
	        throw new GameLoadException(Messages.LOAD_ERROR.formatted(line));
	    
	    String[] parts = line.trim().split("\\s+");
	    
	    if (parts.length != 3) {
	        throw new GameLoadException(Messages.LOAD_ERROR.formatted(line));
	    }
	    try {
	        this.remainingTime = Integer.parseInt(parts[0]);
	        this.points = Integer.parseInt(parts[1]);
	        this.lives = Integer.parseInt(parts[2]);
	    } catch (NumberFormatException nfe) {
	        throw new GameLoadException(Messages.LOAD_ERROR.formatted(line), nfe);
	    }
	}
	

	
	public void parseObjects(String line, GameWorld game) throws GameLoadException {
		
	    String[] objWords = line.trim().split("\\s+");
	    try {
	        GameObject object = GameObjectFactory.parse(objWords, game);
	        if (object == null) {
	            throw new GameLoadException(Messages.LOAD_ERROR.formatted(line));
	        } 
	        this.gameObjects.add(object);
	    } catch (Exception e) {
	        throw new GameLoadException(Messages.LOAD_ERROR.formatted(line), e);
	    }
	}

}
