package tp1.view;

import tp1.logic.Game;

public interface ViewInterface {
	// show methods
	public void showWelcome();
	public void showGame();
	public void showEndMessage();
	public void showError(String message);
	public void showMessage(String message);

	// get data from view methods
	public String[] getPrompt();
}
