package tp1.logic;
import tp1.exceptions.ActionParseException;
import tp1.logic.Action;
import java.util.ArrayList;



public class ActionList {
	 private ArrayList<Action> actionList; 
	 private int horizontalCount; 
	 private int verticalCount; 
	 private Action horizontalDir;  // puede ser LEFT o RIGHT
	 private Action verticalDir;    // puede ser UP o DOWN
	
	public ActionList() {
        this.actionList = new ArrayList<>();
        this.horizontalCount = 0;
        this.verticalCount = 0;
        this.horizontalDir = null;
        this.verticalDir = null;
	}
	
	public Action getAction(int i) {
		return actionList.get(i);
	}
	
	public int getSize() {
		return actionList.size(); 
	}
	
	public void deleteList() {
		actionList.clear();
		horizontalCount = 0;
        verticalCount = 0;
        horizontalDir = null;
        verticalDir = null;
	}
	
	public boolean addAction(String action) {
		try {
			Action a = Action.stringToAction(action);
			addAction(a);
			return true;}
		catch(ActionParseException apep){
			return false;}
	}


	public void addAction(Action action) {
		
		switch (action) {

        case RIGHT:
        case LEFT:
            if (horizontalDir == null || horizontalDir == action) {
                if (horizontalCount < 4) {
                    actionList.add(action);
                    horizontalDir = action;
                    horizontalCount++;
                }
            }
            break;

        case UP:
        case DOWN:
            if (verticalDir == null || verticalDir == action) {
                if (verticalCount < 4) {
                    actionList.add(action);
                    verticalDir = action;
                    verticalCount++;
                }
            }
            break;

        case STOP:
            actionList.add(action);
            break;
    }
}
}
