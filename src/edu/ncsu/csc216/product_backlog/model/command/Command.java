package edu.ncsu.csc216.product_backlog.model.command;

/**
 * The Command class represents a Command given to change the state of a Task object. The class
 * contains an enum called CommandValue with the six values of a Command, defining the type of the
 * Command and what state the Task should switch to.
 * 
 * A Command has an owner, a note, and a commandValue that can be one of the six CommandValues.
 * 
 * The Command constructor takes in three parameters and sets the instance fields of Command to the
 * parameters if no IllegalArgumentException is thrown due to an invalid parameter. Each instance
 * field has a getter but no setter, meaning the fields can only be set once during construction.
 * 
 * @author Kesav Kalanidhi
 */
public class Command {
	/**
	 * The six possible values of any command.
	 */
	public enum CommandValue {
		/** CommandValue for switching to Backlog state*/
		BACKLOG,
		/** CommandValue for switching to Owned state*/
		CLAIM,
		/** CommandValue for switching to Processing state*/
		PROCESS,
		/** CommandValue for switching to Verifying state*/
		VERIFY,
		/** CommandValue for switching to Done state*/
		COMPLETE,
		/** CommandValue for switching to Rejected state*/
		REJECT }
	
	/** The value defining the Command's type*/
	private CommandValue commandValue;
	/** The text in the Command's note*/
	private String note;
	/** The new owner of the Task, if the commandValue is CommandValue.CLAIM*/
	private String owner;
	
	/** Error message for any invalid Command given*/
	public static final String COMMAND_ERROR_MESSAGE = "Invalid command.";
	
	/**
	 * Constructs a Command by taking in a CommandValue parameter, plus two Strings representing the
	 * note and the owner. Sets the instance fields for the first and only time.
	 * 
	 * @param c the CommandValue that defines the Command
	 * @param owner the owner specified by the Command, only specified if c is CommandValue.CLAIM
	 * and otherwise null
	 * @param noteText the text of the Command's note
	 * @throws IllegalArgumentException if noteText is null or "", if c is null, or if owner is
	 * invalid. The owner parameter must be non-empty if c is CommandValue.CLAIM and it must be null
	 * otherwise
	 */
	public Command (CommandValue c, String owner, String noteText) {
		if (noteText == null || "".equals(noteText))	{
			throw new IllegalArgumentException(COMMAND_ERROR_MESSAGE);
		}
		
		if (c == null)	{
			throw new IllegalArgumentException(COMMAND_ERROR_MESSAGE);
		}
		
		if (c == CommandValue.CLAIM)	{
			if (owner == null || "".equals(owner))	{
				throw new IllegalArgumentException(COMMAND_ERROR_MESSAGE);
			}
		}
		else	{
			if (owner != null)	{
				throw new IllegalArgumentException(COMMAND_ERROR_MESSAGE);
			}
		}
		
		note = noteText;
		this.owner = owner;
		commandValue = c;
	}

	/**
	 * Returns the note of the text.
	 * 
	 * @return the note
	 */
	public String getNoteText() {
		return note;
	}

	/**
	 * Returns the owner field, whether it is blank or not.
	 * 
	 * @return the owner
	 */
	public String getOwner() {
		return owner;
	}

	/**
	 * Returns the commandValue type.
	 * 
	 * @return the commandValue field
	 */
	public CommandValue getCommand() {
		return commandValue;
	}
	
}