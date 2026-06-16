package tp1.logic;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import java.util.Random;

import tp1.exceptions.GameLoadException;
import tp1.exceptions.GameModelException;
import tp1.exceptions.GameParseException;
import tp1.exceptions.ObjectParseException;
import tp1.exceptions.OffBoardException;
import tp1.logic.Game;
import tp1.logic.gameobjects.Land; 
import tp1.logic.gameobjects.Mario;
import tp1.logic.gameobjects.Mushroom;
import tp1.view.Messages;
import tp1.logic.gameobjects.Goomba;
import tp1.logic.gameobjects.Grenade;
import tp1.logic.gameobjects.Box;
import tp1.logic.gameobjects.ExitDoor;
import tp1.logic.gameobjects.GameItem;
import tp1.logic.gameobjects.GameObject;
import tp1.logic.gameobjects.GameObjectFactory;



public class Game implements GameModel, GameStatus, GameWorld{
	
	private int nLevel; 
	private int remainingTime;
	private GameObjectContainer gameObjects;
	private Mario mario; 
	private boolean gameRunning;
	private int lives; 
	private boolean playerWin; 
	private boolean playerLosses; 
	private int points; 
	private GameConfiguration gameConfig;

	public static final int DIM_X = 30;
	public static final int DIM_Y = 15;

	//TODO fill your code
	
	public Game(int nLevel) {
		this.gameConfig = null; 
		if (nLevel == 1) {
			initLevel1(); 
		}
		
		else {
			initLevel0(); 
		}
	}
	
	public Game(Game original) {
		
        if (original == null) {
            throw new IllegalArgumentException("El objeto original no puede ser nulo");
        }

        // 1. Copiar tipos primitivos (se copian por valor de forma segura)
        this.nLevel = original.nLevel;
        this.remainingTime = original.remainingTime;
        this.gameRunning = original.gameRunning;
        this.lives = original.lives;
        this.playerWin = original.playerWin;
        this.playerLosses = original.playerLosses;
        this.points = original.points;

        // 2. Copiar Objetos/Referencias (Deep Copy obligatorio)
        // Para esto, las clases GameObjectContainer, Mario y GameConfiguration 
        // DEBEN tener también sus propios constructores de copia.
        
        if (original.gameObjects != null) {
            this.gameObjects = new GameObjectContainer(original.gameObjects);
        } else {
            this.gameObjects = null;
        }
        
        this.mario = null;

        if (original.gameConfig != null) {
          this.gameConfig = original.gameConfig; 
        } else {
            this.gameConfig = null;
        }
    }
	
	
	public String positionToString(int col, int row) {
		Position pos = new Position(col, row); 
		return gameObjects.checkPos(pos); 
	}

	public boolean playerWins() {
		// TODO Auto-generated method stub
		return this.playerWin;
	}
	
	public boolean playerLoses() {
		return this.playerLosses;
	}

	public int remainingTime() {
		// TODO Auto-generated method stub
		return this.remainingTime;
	}

	public int points() {
		return this.points;
	}
	
	public void addPoints(int points) {
		this.points += points; 
	}
	
	public int numLives() {
		// TODO Auto-generated method stub
		return this.lives;
	}
	
	
	
	@Override
	public String toString() {
		// TODO returns a textual representation of the object
		return "TODO: Hola soy el game";
	}
	
	public void update() {
		this.remainingTime--; 
		if(this.remainingTime < 0) this.remainingTime = 0; 
		
		this.gameObjects.update();
		if (this.remainingTime == 0 || this.numLives() == 0) {
			this.playerLosses = true; 
			this.playerWin = false; 
			this.gameRunning = false; 
		}
	}
	
	public void newMario(Mario mario) {
		this.mario.dead();
		this.gameObjects.clean();
		this.mario = mario; 
	}
	//----------------------cambio AddObject a void con excepciones
	
	public void addObject(String[] objWords) throws OffBoardException, ObjectParseException {
		try {
			GameObject object;
			object = GameObjectFactory.parse(objWords, this);
			object.onAdded();
			this.gameObjects.add(object);
		} catch (OffBoardException obe) {
			throw obe;
		} catch (ObjectParseException ope) {
			throw ope; 
		}
		 
		
		
	}
	//-----------------------------SAVE
	@Override
	public void save(String fileName) throws GameModelException {
		try {
			BufferedWriter w = new BufferedWriter(new FileWriter(fileName));
			w.write(this.remainingTime + " "+ this.points() + " " + this.lives + "\n");
			w.write(this.gameObjects.toString());
			w.close();
		}catch(IOException ioe) {
			throw new GameModelException(Messages.SAVE_ERROR.formatted(fileName), ioe);
		}
		
	}
	//---------------------LOAD

	public void load(String fileName) throws GameLoadException { //TODO
		try {
		this.gameObjects.reset();
		this.gameConfig = new FileGameConfiguration(fileName, this);
		this.addLoad();
		}
		catch (Exception e) {
			throw new GameLoadException(e.getMessage(), e); 
		}
	}
	
	

	
	private void addLoad() {
		this.remainingTime = this.gameConfig.getRemainingTime();
		this.points =  this.gameConfig.getPoints();
		this.lives = this.gameConfig.getLives();
		this.gameObjects.reset();
		List<GameObject> loadedObjects = this.gameConfig.getGameObjects();
		for (GameObject object : loadedObjects) {
			object.onAdded();
			this.gameObjects.add(object);
		}
	}
	
	public void marioDied() {
		this.lives--; 
		if (this.lives > 0) {
			this.reset(this.nLevel);
		}
	}
	
	public void doInteractionsFrom(GameItem item) {
		this.gameObjects.doInteraction(item); 
	}
	
	public boolean isRunning() {
		return gameRunning; 
	}
	
	public void exit() {
		this.playerWin = false;
		this.playerLosses = false; 
		this.gameRunning = false; 
	}
	
	public void reset(Integer numLevel) {
		int points = this.points; 
		int lives = this.lives; 
		
		
		if (numLevel == null) {
			if (this.gameConfig == null) {
				this.nLevel = 1; 
				this.gameObjects.reset();
				initLevel1();
				this.points = points; 
				this.lives = lives; 
			}
			
			else {
				this.addLoad();
			}
		}
		
		else if (numLevel.equals(0)) {
			this.nLevel = numLevel;
			this.gameObjects.reset(); 
			initLevel0();
			this.points = points; 
			this.lives = lives; 
		}
		
		else if(numLevel.equals(1)) {
			this.nLevel = numLevel; 
			this.gameObjects.reset();
			initLevel1();
			this.points = points; 
			this.lives = lives; 
		}
		
		else if(numLevel.equals(-1)){
			this.nLevel = -1; 
			this.gameObjects.reset();
			initLevelC();
		}
		
	}
	
	
	public void setActions(ActionList action) {
		mario.setActions(action);
	}
	
	
	
	private void initLevel0() {
		this.gameRunning = true; 
		this.nLevel = 0;
		this.remainingTime = 100;
		this.lives = 3; 
		this.points = 0; 
		
		// 1. Mapa
		gameObjects = new GameObjectContainer();
		for(int col = 0; col < 15; col++) {
			this.gameObjects.add(new Land(this, new Position(13,col)));
			gameObjects.add(new Land(this, new Position(14,col)));		
		}

		gameObjects.add(new Land(this, new Position(Game.DIM_Y-3,9)));
		gameObjects.add(new Land(this, new Position(Game.DIM_Y-3,12)));
		for(int col = 17; col < Game.DIM_X; col++) {
			gameObjects.add(new Land(this, new Position(Game.DIM_Y-2, col)));
			gameObjects.add(new Land(this, new Position(Game.DIM_Y-1, col)));		
		}

		gameObjects.add(new Land(this, new Position(9,2)));
		gameObjects.add(new Land(this, new Position(9,5)));
		gameObjects.add(new Land(this, new Position(9,6)));
		gameObjects.add(new Land(this, new Position(9,7)));
		gameObjects.add(new Land(this, new Position(5,6)));
		
		// Salto final
		int tamX = 8, tamY= 8;
		int posIniX = Game.DIM_X-3-tamX, posIniY = Game.DIM_Y-3;
		
		for(int col = 0; col < tamX; col++) {
			for (int fila = 0; fila < col+1; fila++) {
				gameObjects.add(new Land(this, new Position(posIniY- fila, posIniX+ col)));
			}
		}

		gameObjects.add(new ExitDoor(this, new Position(Game.DIM_Y-3, Game.DIM_X-1)));
		
		// 3. Personajes
		//this.mario = new Mario(this, new Position(13, 15)); //prueba muerte por caer del mapa
		//this.mario = new Mario(this, new Position(Game.DIM_Y-3, Game.DIM_X-2)); //#rueba colision con exit door.
		this.mario = new Mario(this, new Position(Game.DIM_Y-3, 0));  //pos defalut
		gameObjects.add(this.mario);

		gameObjects.add(new Goomba(this, new Position(0, 19)));
		//gameObjects.add(new Goomba(this, new Position(12, 2)));
	}
	
	private void initLevel1() {
		this.gameRunning = true; 
		this.nLevel = 1;
		this.remainingTime = 100;
		this.lives = 3; 
		this.points = 0; 
		
		// 1. Mapa
		gameObjects = new GameObjectContainer();
		for(int col = 0; col < 15; col++) {
			this.gameObjects.add(new Land(this, new Position(13,col)));
			gameObjects.add(new Land(this, new Position(14,col)));		
		}

		gameObjects.add(new Land(this, new Position(Game.DIM_Y-3,9)));
		gameObjects.add(new Land(this, new Position(Game.DIM_Y-3,12)));
		for(int col = 17; col < Game.DIM_X; col++) {
			gameObjects.add(new Land(this, new Position(Game.DIM_Y-2, col)));
			gameObjects.add(new Land(this, new Position(Game.DIM_Y-1, col)));		
		}

		gameObjects.add(new Land(this, new Position(9,2)));
		gameObjects.add(new Land(this, new Position(9,5)));
		gameObjects.add(new Land(this, new Position(9,6)));
		gameObjects.add(new Land(this, new Position(9,7)));
		gameObjects.add(new Land(this, new Position(5,6)));
		
		// Salto final
		int tamX = 8, tamY= 8;
		int posIniX = Game.DIM_X-3-tamX, posIniY = Game.DIM_Y-3;
		
		for(int col = 0; col < tamX; col++) {
			for (int fila = 0; fila < col+1; fila++) {
				gameObjects.add(new Land(this, new Position(posIniY- fila, posIniX+ col)));
			}
		}

		gameObjects.add(new ExitDoor(this, new Position(Game.DIM_Y-3, Game.DIM_X-1)));

		// 3. Personajes
		//this.mario = new Mario(this, new Position(13, 15)); //prueba muerte por caer del mapa
		//this.mario = new Mario(this, new Position(Game.DIM_Y-3, Game.DIM_X-2)); //#rueba colision con exit door.
		this.mario = new Mario(this, new Position(Game.DIM_Y-3, 0));  //pos defalut
		gameObjects.add(this.mario);

		gameObjects.add(new Goomba(this, new Position(0, 19)));
		gameObjects.add(new Goomba(this, new Position(4, 6)));
		gameObjects.add(new Goomba(this, new Position(12, 6)));
		gameObjects.add(new Goomba(this, new Position(12, 8)));
		gameObjects.add(new Goomba(this, new Position(10, 10)));
		gameObjects.add(new Goomba(this, new Position(12, 11)));
		gameObjects.add(new Goomba(this, new Position(12, 14)));
		//gameObjects.add(new Goomba(this, new Position(12, 2)));
	}
	
	
	private void initLevelC() {
		this.gameRunning = true; 
		this.nLevel = 0;
		this.remainingTime = 100;
		this.lives = 3; 
		this.points = 0; 
		this.gameObjects.reset();
	}
	
	
	public boolean isSolid(Position pos) {
		return gameObjects.isSolid(pos);
	}
	
	
	public void marioExited() {
		this.playerWin = true; 
		this.points = this.points + (this.remainingTime * 10); 
		this.gameRunning = false; 
	}


	@Override
	public void openBox(Position pos) {	
		this.gameObjects.add(new Mushroom(this, pos));
	}

	@Override
	public void openTBox(Position pos) {
		Random r = new Random();
		double p = r.nextDouble();
		if(p > 0.5)
			this.gameObjects.add(new Mushroom(this, pos));
		else this.addPoints(BOX_POINTS);
	}
	
	@Override
	public void reverseDirections() {
		this.gameObjects.reverseDirections();
	}

	@Override 
	public void throwGrenade(Position pos, Action dir) {
		this.gameObjects.add(new Grenade(this,pos,dir));
	}
	@Override 
	public void throwGrenade() {
		this.mario.throwGrenade();
	}
	@Override
	public void midas() {
		this.gameObjects.midas();
	}
}
