package tp1.control.commands;

import java.util.Arrays;
import java.util.List;

import tp1.exceptions.CommandParseException;
import tp1.view.Messages;

public class CommandGenerator {

	private static final List<Command> availableCommands = Arrays.asList(
			//TODO fill with your code
			// new UpdateCommand(),
			new HelpCommand(),
			new ExitCommand(),
			new UpdateCommand(),
			new ResetCommand(),
			new AddObjectCommand(),
			new ActionCommand(),
			new SaveCommand(),
			new LoadCommand(),
			new ReverseDirectionCommand(),
			new GranadeCommand(),
			new TeleportCommand()
			
	);

	public static Command parse(String[] commandWords) throws CommandParseException{		
		for (Command c: availableCommands) {
			Command parsed = c.parse(commandWords); 
	        if (parsed != null) return parsed;   
		}
		 throw new CommandParseException(Messages.UNKNOWN_COMMAND.formatted(commandWords[0]));

	}
		
	public static String commandHelp() {
		StringBuilder commands = new StringBuilder();
		
		commands.append(Messages.HELP_AVAILABLE_COMMANDS).append(Messages.LINE_SEPARATOR);
		
		for (Command c: availableCommands) {
			commands.append(c.helpText());
		}
		
		return commands.toString();
	}

}
