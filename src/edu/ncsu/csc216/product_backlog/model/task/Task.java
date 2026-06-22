package edu.ncsu.csc216.product_backlog.model.task;

import java.util.ArrayList;
import edu.ncsu.csc216.product_backlog.model.command.Command;
import edu.ncsu.csc216.product_backlog.model.command.Command.CommandValue;

/**
 * The Task class represents a task that is part of a Product. This class contains an enumeration
 * with the four different Types of a Task. It also contains an entire state pattern centered around
 * the Task's state. The state pattern consists of the TaskState interface and six implementing
 * classes (BacklogState, OwnedState, ProcessingState, VerifyingState, DoneState, and RejectedState)
 * representing the states of a Task.
 * 
 * A Task has a taskId, currentState, type, title, creator, owner, boolean that keeps track of if
 * the Task has been verified, and ArrayList of notes.
 * 
 * There are six constants of the class representing the Task state names, four representing Type long
 * names, four representing Type short names, and one representing the possible owner value of unowned.
 * 
 * The class has two constructors. One is meant to create a default Task with some default values,
 * while the other gives more customizability by allowing all variables to be set.
 * 
 * This class has the standard public getters and private setters for all instance variables. Some
 * notable ones include getTypeShortName() (returns Type abbreviation) and getTypeLongName() (returns
 * Type name), getNotesList() (formats and returns notes as a String), getNotesArray() (returns the
 * notes in an array), and setTypeFromString() (takes in a String and sets the Type to a certain Type
 * based on the String).
 * 
 * The addNoteToList() method takes in a String and adds that String to the noteList. The update()
 * method takes in a Command and delegates to the Task state pattern to change the currentState
 * variable.
 * 
 * The toString() method formats and returns the Task as a String and is mainly used for filing.
 * 
 * @author Kesav Kalanidhi
 */
public class Task {

	/** The four possible types of a Task*/
	public enum Type {
		/** Type representing a Feature*/
		FEATURE,
		/** Type representing a Bug*/
		BUG,
		/** Type representing Technical Work*/
		TECHNICAL_WORK,
		/** Type representing a Knowledge Acquisition*/
		KNOWLEDGE_ACQUISITION }
	
	/** The number identifying the Task*/
	private int taskId;
	/** The current TaskState of the Task*/
	private TaskState currentState;
	/** The Type of the task (Feature, Bug, Technical Work, or Knowledge Acquisition)*/
	private Type type;
	/** The title of the Task*/
	private String title;
	/** The creator of the Task*/
	private String creator;
	/** The owner of the Task, or "unowned" if there isn't one*/
	private String owner;
	/** Whether or not the currentState has gone from Verified to Done*/
	private boolean isVerified;
	/** The ArrayList of Strings with notes for the Task*/
	private ArrayList<String> notes;
	
	/** Name that represents the Backlog state*/
	public static final String BACKLOG_NAME = "Backlog";
	/** Name that represents the Owned state*/
	public static final String OWNED_NAME = "Owned";
	/** Name that represents the Processing state*/
	public static final String PROCESSING_NAME = "Processing";
	/** Name that represents the Verifying state*/
	public static final String VERIFYING_NAME = "Verifying";
	/** Name that represents the Done state*/
	public static final String DONE_NAME = "Done";
	/** Name that represents the Rejected state*/
	public static final String REJECTED_NAME = "Rejected";
	
	/** Name that represents the Feature Type*/
	public static final String FEATURE_NAME = "Feature";
	/** Name that represents the Bug Type*/
	public static final String BUG_NAME = "Bug";
	/** Name that represents the Technical Work Type*/
	public static final String TECHNICAL_WORK_NAME = "Technical Work";
	/** Name that represents the Knowledge Acquisition Type*/
	public static final String KNOWLEDGE_ACQUISITION_NAME = "Knowledge Acquisition";
	
	/** Symbol that represents the Feature Type*/
	public static final String T_FEATURE = "F";
	/** Symbol that represents the Bug Type*/
	public static final String T_BUG = "B";
	/** Symbol that represents the Technical Work Type*/
	public static final String T_TECHNICAL_WORK = "TW";
	/** Symbol that represents the Knowledge Acquisition Type*/
	public static final String T_KNOWLEDGE_ACQUISITION = "KA";
	
	/** Default owner status of a Task that is not owned*/
	public static final String UNOWNED = "unowned";
	
	/**
	 * Interface for states in the Task State Pattern.  All 
	 * concrete task states must implement the TaskState interface.
	 * 
	 * @author Dr. Sarah Heckman (sarah_heckman@ncsu.edu) 
	 */
	private interface TaskState {
		
		/**
		 * Update the Task based on the given Command
		 * An UnsupportedOperationException is thrown if the Command is not a
		 * is not a valid action for the given state.  
		 * 
		 * @param c Command describing the action that will update the Task
		 * state.
		 * @throws UnsupportedOperationException if the Command is not a valid action
		 * for the given state.
		 */
		void updateState(Command c);
		
		/**
		 * Returns the name of the current state as a String.
		 * 
		 * @return the name of the current state as a String.
		 */
		String getStateName();
	
	}
	
	/**
	 * This concrete class represents the Backlog state of the Task's FSM and implements the
	 * TaskState interface.
	 * 
	 * The class only has two overridden methods from TaskState. The updateState method will change
	 * the State from the Backlog state to whatever change is specified by the Command parameter. The
	 * getStateName method returns the name of this state (in this case "Backlog").
	 * 
	 * @author Kesav Kalanidhi
	 */
	private class BacklogState implements TaskState {
		/**
		 * Updates the Task's state to the state specified by a parameter Command or throws an
		 * UnsupportedOperationException if the specific transition is not allowed.
		 *
		 * @param c the Command that contains a CommandValue specifying the destination state
		 * @throws UnsupportedOperationException if the destination state cannot be directly reached
		 * from the Backlog state
		 */
		public void updateState(Command c)	{
			if (c.getCommand() == CommandValue.CLAIM)	{
				setState(OWNED_NAME);
				addNoteToList(c.getNoteText());
				setOwner(c.getOwner());
			}
			else if (c.getCommand() == CommandValue.REJECT)	{
				setState(REJECTED_NAME);
				addNoteToList(c.getNoteText());
			}
			else	{
				throw new UnsupportedOperationException("Invalid transition.");
			} //End of else statement
		} //End of method
		
		/**
		 * Returns this state's name (in this case, "Backlog")
		 * 
		 * @return BACKLOG_NAME the constant String with the name of the Backlog TaskState
		 */
		public String getStateName()	{
			return BACKLOG_NAME;
		} //End of method
	} //End of class
	
	/**
	 * This concrete class represents the Owned state of the Task's FSM and implements the
	 * TaskState interface.
	 * 
	 * The class only has two overridden methods from TaskState. The updateState method will change
	 * the State from the Owned state to whatever change is specified by the Command parameter. The
	 * getStateName method returns the name of this state (in this case "Owned").
	 * 
	 * @author Kesav Kalanidhi
	 */
	private class OwnedState implements TaskState {
		/**
		 * Updates the Task's state to the state specified by a parameter Command or throws an
		 * UnsupportedOperationException if the specific transition is not allowed.
		 *
		 * @param c the Command that contains a CommandValue specifying the destination state
		 * @throws UnsupportedOperationException if the destination state cannot be directly reached
		 * from the Owned state
		 */
		public void updateState(Command c)	{
			if (c.getCommand() == CommandValue.PROCESS)	{
				setState(PROCESSING_NAME);
				addNoteToList(c.getNoteText());
			}
			else if (c.getCommand() == CommandValue.BACKLOG)	{
				setState(BACKLOG_NAME);
				addNoteToList(c.getNoteText());
				setOwner(UNOWNED);
			}
			else if (c.getCommand() == CommandValue.REJECT)	{
				setState(REJECTED_NAME);
				addNoteToList(c.getNoteText());
				setOwner(UNOWNED);
			}
			else	{
				throw new UnsupportedOperationException("Invalid transition.");
			} //End of else statement
		} //End of method
		
		/**
		 * Returns this state's name (in this case, "Owned")
		 * 
		 * @return OWNED_NAME the constant String with the name of the Owned TaskState
		 */
		public String getStateName()	{
			return OWNED_NAME;
		} //End of method
	} //End of class
	
	/**
	 * This concrete class represents the Processing state of the Task's FSM and implements the
	 * TaskState interface.
	 * 
	 * The class only has two overridden methods from TaskState. The updateState method will change
	 * the State from the Processing state to whatever change is specified by the Command parameter. The
	 * getStateName method returns the name of this state (in this case "Processing").
	 * 
	 * @author Kesav Kalanidhi
	 */
	private class ProcessingState implements TaskState {
		/**
		 * Updates the Task's state to the state specified by a parameter Command or throws an
		 * UnsupportedOperationException if the specific transition is not allowed.
		 *
		 * @param c the Command that contains a CommandValue specifying the destination state
		 * @throws UnsupportedOperationException if the destination state cannot be directly reached
		 * from the Processing state
		 */
		public void updateState(Command c)	{
			if (c.getCommand() == CommandValue.PROCESS)	{
				setState(PROCESSING_NAME);
				addNoteToList(c.getNoteText());
			}
			else if (c.getCommand() == CommandValue.VERIFY)	{
				if (getTypeShortName() != T_KNOWLEDGE_ACQUISITION)	{
					setState(VERIFYING_NAME);
					addNoteToList(c.getNoteText());
				}
				else	{
					throw new UnsupportedOperationException("Invalid transition.");
				} //End of else statement
			} //End of else if statement
			else if (c.getCommand() == CommandValue.COMPLETE)	{
				if (getTypeShortName() == T_KNOWLEDGE_ACQUISITION)	{
					setState(DONE_NAME);
					addNoteToList(c.getNoteText());
				}
				else	{
					throw new UnsupportedOperationException("Invalid transition.");
				} //End of else statement
			} //End of else if statement
			else if (c.getCommand() == CommandValue.BACKLOG)	{
				setState(BACKLOG_NAME);
				addNoteToList(c.getNoteText());
				setOwner(UNOWNED);
			}
			else	{
				throw new UnsupportedOperationException("Invalid transition.");
			} //End of else statement
		} //End of method
		
		/**
		 * Returns this state's name (in this case, "Processing")
		 * 
		 * @return PROCESSING_NAME the constant String with the name of the Processing TaskState
		 */
		public String getStateName()	{
			return PROCESSING_NAME;
		} //End of method
	} //End of class
	
	/**
	 * This concrete class represents the Verifying state of the Task's FSM and implements the
	 * TaskState interface.
	 * 
	 * The class only has two overridden methods from TaskState. The updateState method will change
	 * the State from the Verifying state to whatever change is specified by the Command parameter. The
	 * getStateName method returns the name of this state (in this case "Verifying").
	 * 
	 * @author Kesav Kalanidhi
	 */
	private class VerifyingState implements TaskState {
		/**
		 * Updates the Task's state to the state specified by a parameter Command or throws an
		 * UnsupportedOperationException if the specific transition is not allowed.
		 *
		 * @param c the Command that contains a CommandValue specifying the destination state
		 * @throws UnsupportedOperationException if the destination state cannot be directly reached
		 * from the Verifying state
		 */
		public void updateState(Command c)	{
			if (c.getCommand() == CommandValue.COMPLETE)	{
				if (getTypeShortName() != T_KNOWLEDGE_ACQUISITION)	{
					setState(DONE_NAME);
					addNoteToList(c.getNoteText());
					isVerified = true;
				}
				else	{
					throw new UnsupportedOperationException("Invalid transition.");
				} //End of else statement
			} //End of else if statement
			else if (c.getCommand() == CommandValue.PROCESS)	{
				if (getTypeShortName() != T_KNOWLEDGE_ACQUISITION)	{
					setState(PROCESSING_NAME);
					addNoteToList(c.getNoteText());
				}
				else	{
					throw new UnsupportedOperationException("Invalid transition.");
				} //End of else statement
			} //End of else if statement
			else	{
				throw new UnsupportedOperationException("Invalid transition.");
			} //End of else statement
		} //End of method
		
		/**
		 * Returns this state's name (in this case, "Verifying")
		 * 
		 * @return VERIFYING_NAME the constant String with the name of the Verifying TaskState
		 */
		public String getStateName()	{
			return VERIFYING_NAME;
		} //End of method
	} //End of class
	
	/**
	 * This concrete class represents the Done state of the Task's FSM and implements the
	 * TaskState interface.
	 * 
	 * The class only has two overridden methods from TaskState. The updateState method will change
	 * the State from the Done state to whatever change is specified by Command parameter. The
	 * getStateName method returns the name of this state (in this case "Done").
	 * 
	 * @author Kesav Kalanidhi
	 */
	private class DoneState implements TaskState {
		/**
		 * Updates the Task's state to the state specified by a parameter Command or throws an
		 * UnsupportedOperationException if the specific transition is not allowed.
		 *
		 * @param c the Command that contains a CommandValue specifying the destination state
		 * @throws UnsupportedOperationException if the destination state cannot be directly reached
		 * from the Done state
		 */
		public void updateState(Command c)	{
			if (c.getCommand() == CommandValue.PROCESS)	{
				setState(PROCESSING_NAME);
				addNoteToList(c.getNoteText());
				isVerified = false;
			}
			else if (c.getCommand() == CommandValue.BACKLOG)	{
				setState(BACKLOG_NAME);
				addNoteToList(c.getNoteText());
				isVerified = false;
				setOwner(UNOWNED);
			}
			else	{
				throw new UnsupportedOperationException("Invalid transition.");
			} //End of else statement
		} //End of method
		
		/**
		 * Returns this state's name (in this case, "Done")
		 * 
		 * @return DONE_NAME the constant String with the name of the Done TaskState
		 */
		public String getStateName()	{
			return DONE_NAME;
		} //End of method
	} //End of class
	
	/**
	 * This concrete class represents the Rejected state of the Task's FSM and implements the
	 * TaskState interface.
	 * 
	 * The class only has two overridden methods from TaskState. The updateState method will change
	 * the State from the Rejected state to whatever change is specified by the Command parameter. The
	 * getStateName method returns the name of this state (in this case "Rejected").
	 * 
	 * @author Kesav Kalanidhi
	 */
	private class RejectedState implements TaskState {
		/**
		 * Updates the Task's state to the state specified by a parameter Command or throws an
		 * UnsupportedOperationException if the specific transition is not allowed.
		 *
		 * @param c the Command that contains a CommandValue specifying the destination state
		 * @throws UnsupportedOperationException if the destination state cannot be directly reached
		 * from the Rejected state
		 */
		public void updateState(Command c)	{
			if (c.getCommand() == CommandValue.BACKLOG)	{
				setState(BACKLOG_NAME);
				addNoteToList(c.getNoteText());
			}
			else	{
				throw new UnsupportedOperationException("Invalid transition.");
			} //End of else statement
		} //End of method
		
		/**
		 * Returns this state's name (in this case, "Rejected")
		 * 
		 * @return REJECTED_NAME the constant String with the name of the Rejected TaskState
		 */
		public String getStateName()	{
			return REJECTED_NAME;
		} //End of method
	} //End of class
	
	/**
	 * Creates a Task with an id determined by an int parameter, a title determined by a String
	 * parameter, a type determined by a Type parameter, a creator determined by a String parameter,
	 * and a note determined by a String parameter. The Task instance variables not specified are set
	 * to default values. All of the parameters must be valid, or an IllegalArgumentException will be
	 * thrown.
	 * 
	 * @param id the id of the Task
	 * @param title the title of the Task
	 * @param type the Type of the Task
	 * @param creator the creator of the Task
	 * @param note the original note of the Task
	 * @throws IllegalArgumentException if any of the parameters are not valid according to their
	 * individual guidelines.
	 */
	public Task(int id, String title, Type type, String creator, String note)	{
		this(id, "Backlog", title, "F", creator, UNOWNED, "False",
				new ArrayList<String>());
		addNoteToList(note);
		setType(type);
	}
	
	/**
	 * Creates a Task with an id determined by an int parameter, a State determined by a String
	 * parameter, a title determined by a String parameter, a type determined by a Type parameter,
	 * a creator determined by a String parameter, an owner determined by a String parameter,
	 * whether or not the Task has gone from Verifying to Done, and a note determined by a String
	 * parameter. All of the parameters must be valid, or an IllegalArgumentException will be thrown.
	 * 
	 * @param id the id of the Task
	 * @param state the state of the Task
	 * @param title the title of the Task
	 * @param type the Type of the Task
	 * @param creator the creator of the Task
	 * @param owner the owner of the Task
	 * @param verified whether or not the Task has been verified
	 * @param notes the ArrayList of Strings containing notes of the Task
	 * @throws IllegalArgumentException if any of the parameters are not valid according to their
	 * individual guidelines.
	 */
	public Task(int id, String state, String title, String type, String creator, String owner,
					String verified, ArrayList<String> notes)	{
		if ((BACKLOG_NAME.equals(state) || REJECTED_NAME.equals(state)) && !UNOWNED.equals(owner))	{
			throw new IllegalArgumentException("Invalid task information.");
		}
		if ((OWNED_NAME.equals(state) || PROCESSING_NAME.equals(state) || VERIFYING_NAME.equals(state)
				|| DONE_NAME.equals(state)) && UNOWNED.equals(owner))	{
			throw new IllegalArgumentException("Invalid task information.");
		}
		setTaskId(id);
		setTitle(title);
		setTypeFromString(type);
		setCreator(creator);
		setOwner(owner);
		setVerified(verified);
		setNotes(notes);
		setState(state);
	}

	/**
	 * Returns the Task's id number.
	 * 
	 * @return taskId
	 */
	public int getTaskId() {
		return taskId;
	}

	/**
	 * Returns the Task's current state.
	 * 
	 * @return currentState
	 */
	public TaskState getCurrentState() {
		return currentState;
	}

	/**
	 * Returns the Task's Type.
	 * 
	 * @return type
	 */
	public Type getType() {
		return type;
	}
	
	/**
	 * Returns the Task's symbol representing its Type.
	 * 
	 * @return shortName the Type's symbol
	 */
	public String getTypeShortName() {
		String shortName;
		if (type == Type.FEATURE)	{
			shortName = T_FEATURE;
		}
		else if (type == Type.BUG)	{
			shortName = T_BUG;
		}
		else if (type == Type.TECHNICAL_WORK)	{
			shortName = T_TECHNICAL_WORK;
		}
		else	{
			shortName = T_KNOWLEDGE_ACQUISITION;
		}
		return shortName;
	}
	
	/**
	 * Returns the Task's Type name representing its Type.
	 * 
	 * @return longName the Type's name
	 */
	public String getTypeLongName() {
		String longName;
		if (type == Type.FEATURE)	{
			longName = FEATURE_NAME;
		}
		else if (type == Type.BUG)	{
			longName = BUG_NAME;
		}
		else if (type == Type.TECHNICAL_WORK)	{
			longName = TECHNICAL_WORK_NAME;
		}
		else	{
			longName = KNOWLEDGE_ACQUISITION_NAME;
		}
		return longName;
	}

	/**
	 * Returns the Task's title.
	 * 
	 * @return title
	 */
	public String getTitle() {
		return title;
	}

	/**
	 * Returns the Task's creator.
	 * 
	 * @return creator
	 */
	public String getCreator() {
		return creator;
	}

	/**
	 * Returns the Task's owner.
	 * 
	 * @return owner
	 */
	public String getOwner() {
		return owner;
	}

	/**
	 * Returns whether or not the Task is verified.
	 * 
	 * @return isVerified
	 */
	public boolean isVerified() {
		return isVerified;
	}

	/**
	 * Returns the Task's list of notes.
	 * 
	 * @return notes
	 */
	public ArrayList<String> getNotes() {
		return notes;
	}
	
	/**
	 * Returns the Task's notes formatted into a String. Formatted notes begin with a dash.
	 * 
	 * @return noteLines a String with one formatted note per line
	 */
	public String getNotesList() {
		String noteLines = "";
		
		for (String note : notes)	{
			noteLines = noteLines.concat("- ");
			noteLines = noteLines.concat(note);
			noteLines = noteLines.concat("\n");
		}
		
		return noteLines;
	}
	
	/**
	 * Returns the Task's list of notes formatted into an array of Strings.
	 * 
	 * @return notesArray the array containing all the Task's notes in their original order
	 */
	public String[] getNotesArray() {
		String[] notesArray = new String[notes.size()];
		for (int i = 0; i < notes.size(); i++)	{
			notesArray[i] = notes.get(i);
		}
		
		return notesArray;
	}
	
	/**
	 * Accesses the currentState variable and delegates to its concrete state class to get and return
	 * the name of the Task's state.
	 * 
	 * @return stateName the name of the currentState
	 */
	public String getStateName()	{
		String stateName = currentState.getStateName();
		return stateName;
	}

	/**
	 * Sets the Task's id number to a new int parameter or throws an exception if the parameter int
	 * is less than one.
	 * 
	 * Note that this method is only used for Task construction.
	 * 
	 * @param taskId the taskId to set
	 * @throws IllegalArgumentException if the parameter is not a positive number
	 */
	private void setTaskId(int taskId) {
		if (taskId < 1)	{
			throw new IllegalArgumentException("Invalid task information.");
		}
		else	{this.taskId = taskId; }
	}

	/**
	 * Sets the Task's currentState to a new TaskState instance by taking in a String parameter. The
	 * String is evaluated to find the state name it matches and set the currentState to that state.
	 * If the String does not refer to any state or it is null or empty, an IllegalArgumentException
	 * is thrown.
	 * 
	 * Note that this method is only used for Task construction.
	 * 
	 * @param currentState the currentState to set
	 * @throws IllegalArgumentException if the parameter does not signify any of the six state names
	 */
	private void setState(String currentState) {
		if (BACKLOG_NAME.equals(currentState)) {
			this.currentState = new BacklogState();
		}
		else if (OWNED_NAME.equals(currentState)) {
			this.currentState = new OwnedState();
		}
		else if (PROCESSING_NAME.equals(currentState)) {
			this.currentState = new ProcessingState();
		}
		else if (VERIFYING_NAME.equals(currentState)) {
			this.currentState = new VerifyingState();
		}
		else if (DONE_NAME.equals(currentState)) {
			this.currentState = new DoneState();
		}
		else if (REJECTED_NAME.equals(currentState)) {
			this.currentState = new RejectedState();
		}
		else	{
			throw new IllegalArgumentException("Invalid task information.");
		} //End of else statement
	} //End of method

	/**
	 * Sets the Task's Type to a new Type or throws an IllegalArgumentException if the parameter
	 * Type is not a valid Type.
	 * 
	 * Note that this method is only used for Task construction.
	 * 
	 * @param type the Type to set
	 * @throws IllegalArgumentException if the new Type is not any of the four Types.
	 */
	private void setType(Type type) {
		if (Type.FEATURE == type)	{
			this.type = Type.FEATURE;
		}
		else if (Type.BUG == type)	{
			this.type = Type.BUG;
		}
		else if (Type.TECHNICAL_WORK == type)	{
			this.type = Type.TECHNICAL_WORK;
		}
		else if (Type.KNOWLEDGE_ACQUISITION == type)	{
			this.type = Type.KNOWLEDGE_ACQUISITION;
		}
		else	{
			throw new IllegalArgumentException("Invalid task information.");
		} //End of else statement
	}
	
	/**
	 * Sets the Task's Type to a new Type based on a String parameter or throws an
	 * IllegalArgumentException if the parameter Type does not signify any Type.
	 * 
	 * Note that this method is only used for Task construction.
	 * 
	 * @param type a String that is the short or long name of the Type to set
	 * @throws IllegalArgumentException if the new Type is null, empty, or not referring to any Type
	 */
	private void setTypeFromString(String type) {
		if (FEATURE_NAME.equals(type) || T_FEATURE.equals(type))	{
			this.type = Type.FEATURE;
		}
		else if (BUG_NAME.equals(type) || T_BUG.equals(type))	{
			this.type = Type.BUG;
		}
		else if (TECHNICAL_WORK_NAME.equals(type) || T_TECHNICAL_WORK.equals(type))	{
			this.type = Type.TECHNICAL_WORK;
		}
		else if (KNOWLEDGE_ACQUISITION_NAME.equals(type) || T_KNOWLEDGE_ACQUISITION.equals(type))	{
			this.type = Type.KNOWLEDGE_ACQUISITION;
		}
		else	{
			throw new IllegalArgumentException("Invalid task information.");
		} //End of else statement
	} //End of method

	/**
	 * Sets the Task's title to a new String or throws an IllegalArgumentException if the parameter
	 * String is null or empty.
	 * 
	 * Note that this method is only used for Task construction.
	 * 
	 * @param title the title to set
	 * @throws IllegalArgumentException if the new title is null or an empty String.
	 */
	private void setTitle(String title) {
		if (title == null || "".equals(title))	{
			throw new IllegalArgumentException("Invalid task information.");
		}
		else	{this.title = title; }
	}

	/**
	 * Sets the Task's creator to a new String or throws an IllegalArgumentException if the parameter
	 * String is null or empty.
	 * 
	 * Note that this method is only used for Task construction.
	 * 
	 * @param creator the creator to set
	 * @throws IllegalArgumentException if the new creator is null or an empty String.
	 */
	private void setCreator(String creator) {
		if (creator == null || "".equals(creator))	{
			throw new IllegalArgumentException("Invalid task information.");
		}
		else	{this.creator = creator; }
	}

	/**
	 * Sets the Task's owner to a new String or throws an IllegalArgumentException if the parameter
	 * String is null or empty.
	 * 
	 * Note that this method is only used for Task construction.
	 * 
	 * @param owner the owner to set
	 * @throws IllegalArgumentException if the new owner is null or an empty String.
	 */
	private void setOwner(String owner) {
		if (owner == null || "".equals(owner))	{
			throw new IllegalArgumentException("Invalid task information.");
		}
		else	{this.owner = owner; }
	}

	/**
	 * Sets whether the Task has gone from verified to done or throws an IllegalArgumentException if
	 * the parameter String is null or empty.
	 * 
	 * Note that this method is only used for Task construction.
	 * 
	 * @param isVerified the new status of isVerified
	 * @throws IllegalArgumentException if the new isVerified is null or an empty String.
	 */
	private void setVerified(String isVerified) {
		if (isVerified == null || "".equals(isVerified))	{
			throw new IllegalArgumentException("Invalid task information.");
		}
		else	{this.isVerified = Boolean.parseBoolean(isVerified); }
	}

	/**
	 * Sets the Task's notes to a new ArrayList of Strings or throws an IllegalArgumentException if
	 * the parameter ArrayList is null.
	 * 
	 * Note that this method is only used for Task construction.
	 * 
	 * @param notes the notes to set
	 * @throws IllegalArgumentException if the new notes variable is null.
	 */
	private void setNotes(ArrayList<String> notes) {
		if (notes == null || notes == new ArrayList<String>())	{
			throw new IllegalArgumentException("Invalid task information.");
		}
		else	{this.notes = notes; }
	}
	
	/**
	 * Adds the state name in brackets to the beginning of the note, adds the new note to the
	 * ArrayList notes, and returns the index of the new note. Formatting includes adding the
	 * current Task Type in brackets to the front of the note. An IllegalArgumentException is thrown
	 * if the note parameter is null or empty.
	 * 
	 * @param note the note that is being added to the list of notes
	 * @return index the index of the new note in the Task's list of notes
	 * @throws IllegalArgumentException if the new note is null or an empty String (i.e. the note
	 * must have contents)
	 */
	public int addNoteToList(String note)	{
		if (note == null || "".equals(note))	{
			throw new IllegalArgumentException("Invalid task information.");
		}
		String preNote = "[" + this.getStateName() + "] ";
		String fullNote = preNote.concat(note);
		notes.add(fullNote);
		
		int index = notes.size() - 1;
		return index;
	}
	
	/**
	 * Updates the state of the Task via a Command giving the details of the update. Delegates to
	 * the Task state pattern to do so. Throws an UnsupportedOperationException if the transition
	 * specified by the Command parameter is invalid.
	 * 
	 * @param com the Command giving the new TaskState, a note, and sometimes an owner
	 * @throws UnsupportedOperationException if the Command is trying to cause a transition that is
	 * not allowed by the Task state pattern (determined the specific state currentState is coming
	 * from before the transition).
	 */
	public void update(Command com)	{
		currentState.updateState(com);
	}
	
	/**
	 * Returns the proper toString representation of the Task object, which lists all Task variables.
	 * The notes are listed using the getNotesList() method.
	 * 
	 * @return taskString the String representing the Task's toString
	 */
	public String toString()	{
		String taskString = "* " + taskId + "," + getStateName() + "," + title + "," +
								getTypeShortName() + "," + creator + "," + owner + "," +
								isVerified + "\n" + getNotesList();
		return taskString;
	} //End of method
} //End of class