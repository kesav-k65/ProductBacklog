package edu.ncsu.csc216.product_backlog.model.task;

import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import org.junit.jupiter.api.Test;
import edu.ncsu.csc216.product_backlog.model.command.Command;
import edu.ncsu.csc216.product_backlog.model.command.Command.CommandValue;
import edu.ncsu.csc216.product_backlog.model.task.Task.Type;

/**
 * Tests the Task class.
 * 
 * @author Kesav Kalanidhi
 */
class TaskTest {
	/** Task id number that would be valid*/
	public static final int VALID_TASK_ID = 1;
	/** Task state that would be valid*/
	public static final String VALID_STATE = "Owned";
	/** Task title that would be valid*/
	public static final String VALID_TITLE = "New Task";
	/** Task Type that would be valid and verifiable*/
	public static final Type VALID_TYPE_VERIFIABLE = Type.BUG;
	/** Task Type String name that would be valid and non verifiable*/
	public static final String VALID_TYPE_STRING_NON_VERIFIABLE = "KA";
	/** Task creator that would be valid*/
	public static final String VALID_CREATOR = "kkalani";
	/** Task owner that would be valid*/
	public static final String VALID_OWNER = "dname";
	/** Task verification status that would be valid*/
	public static final String VALID_IS_VERIFIED = "negative";
	/** Task note that would be valid*/
	public static final String VALID_NOTE = "This is a note :)";	
	/** Task notes that would be valid*/
	public static final ArrayList<String> VALID_NOTES = new ArrayList<String>();
	/** Task id number that would be invalid*/
	public static final int INVALID_TASK_ID = 0;
	/** Task state that would be invalid*/
	public static final String INVALID_STATE = "Vegetable";
	/** Task title that would be invalid*/
	public static final String INVALID_TITLE = null;
	/** Task Type that would be invalid*/
	public static final Type INVALID_TYPE = null;
	/** Task Type String name that would be invalid*/
	public static final String INVALID_TYPE_STRING = "Bagel";
	/** Task creator that would be invalid*/
	public static final String INVALID_CREATOR = "";
	/** Task owner that would be invalid*/
	public static final String INVALID_OWNER = null;
	/** Task verification status that would be invalid*/
	public static final String INVALID_IS_VERIFIED = "";
	/** Task notes that would be invalid*/
	public static final ArrayList<String> INVALID_NOTES = null;
	/** Task note that would be invalid*/
	public static final String INVALID_NOTE = "";
	
	/** Testing Task with default values*/
	public Task defaultTask = new Task(VALID_TASK_ID, VALID_TITLE, VALID_TYPE_VERIFIABLE,
											VALID_CREATOR, VALID_NOTE);
	/** Testing Task with set values*/
	public Task setTask = new Task(VALID_TASK_ID, VALID_STATE, VALID_TITLE,
										VALID_TYPE_STRING_NON_VERIFIABLE, VALID_CREATOR, VALID_OWNER,
										VALID_IS_VERIFIED, VALID_NOTES);

	/**
	 * Test method for the Task constructor with signature Task(int, String, Type, String, String)
	 */
	@Test
	public void testTaskIntStringTypeStringString() {
		String[] noteArray = new String[1];
		noteArray[0] = VALID_NOTE;
		
		ArrayList<String> noteArrayList = new ArrayList<String>();
		noteArrayList.add("[Backlog] " + VALID_NOTE);
		
		assertEquals(VALID_TASK_ID, defaultTask.getTaskId());
		assertEquals("Backlog", defaultTask.getStateName());
		assertEquals(Type.BUG, defaultTask.getType());
		assertEquals("Bug", defaultTask.getTypeLongName());
		assertEquals("B", defaultTask.getTypeShortName());
		assertEquals(VALID_TITLE, defaultTask.getTitle());
		assertEquals(VALID_CREATOR, defaultTask.getCreator());
		assertEquals(Task.UNOWNED, defaultTask.getOwner());
		assertFalse(defaultTask.isVerified());
		assertEquals(noteArrayList, defaultTask.getNotes());
		assertEquals("- [Backlog] This is a note :)\n", defaultTask.getNotesList());
		assertEquals("[Backlog] " + VALID_NOTE, defaultTask.getNotesArray()[0]);
		assertEquals(1, defaultTask.getNotesArray().length);
		
		Exception e11 = assertThrows(IllegalArgumentException.class, () -> new Task(INVALID_TASK_ID,
							VALID_TITLE, VALID_TYPE_VERIFIABLE, VALID_CREATOR, VALID_NOTE));
		assertEquals("Invalid task information.", e11.getMessage());
		
		Exception e12 = assertThrows(IllegalArgumentException.class, () -> new Task(VALID_TASK_ID,
							INVALID_TITLE, VALID_TYPE_VERIFIABLE, VALID_CREATOR, VALID_NOTE));
		assertEquals("Invalid task information.", e12.getMessage());

		Exception e13 = assertThrows(IllegalArgumentException.class, () -> new Task(VALID_TASK_ID,
							VALID_TITLE, INVALID_TYPE, VALID_CREATOR, VALID_NOTE));
		assertEquals("Invalid task information.", e13.getMessage());

		Exception e14 = assertThrows(IllegalArgumentException.class, () -> new Task(VALID_TASK_ID,
							VALID_TITLE, VALID_TYPE_VERIFIABLE, INVALID_CREATOR, VALID_NOTE));
		assertEquals("Invalid task information.", e14.getMessage());

		Exception e15 = assertThrows(IllegalArgumentException.class, () -> new Task(VALID_TASK_ID,
							VALID_TITLE, VALID_TYPE_VERIFIABLE, VALID_CREATOR, INVALID_NOTE));
		assertEquals("Invalid task information.", e15.getMessage());
	}

	/**
	 * Test method for the Task constructor with signature Task(int, String, String, String,
	 * 															String, String, String, ArrayList)
	 */
	@Test
	public void testTaskIntStringStringStringStringStringStringArrayListOfString() {		
		assertEquals(VALID_TASK_ID, setTask.getTaskId());
		assertEquals("Owned", setTask.getStateName());
		assertEquals(Type.KNOWLEDGE_ACQUISITION, setTask.getType());
		assertEquals("Knowledge Acquisition", setTask.getTypeLongName());
		assertEquals("KA", setTask.getTypeShortName());
		assertEquals(VALID_TITLE, setTask.getTitle());
		assertEquals(VALID_CREATOR, setTask.getCreator());
		assertEquals(VALID_OWNER, setTask.getOwner());
		assertFalse(setTask.isVerified());
		assertEquals(new ArrayList<String>(), setTask.getNotes());
		assertEquals("", setTask.getNotesList());
		assertEquals(0, setTask.getNotesArray().length);
		
		Exception e21 = assertThrows(IllegalArgumentException.class, () -> new Task(INVALID_TASK_ID,
							VALID_STATE, VALID_TITLE, VALID_TYPE_STRING_NON_VERIFIABLE, VALID_OWNER,
							VALID_CREATOR, VALID_IS_VERIFIED, VALID_NOTES));
		assertEquals("Invalid task information.", e21.getMessage());
		
		Exception e22 = assertThrows(IllegalArgumentException.class, () -> new Task(VALID_TASK_ID,
							INVALID_STATE, VALID_TITLE, VALID_TYPE_STRING_NON_VERIFIABLE, VALID_OWNER,
							VALID_CREATOR, VALID_IS_VERIFIED, VALID_NOTES));
		assertEquals("Invalid task information.", e22.getMessage());
		
		Exception e23 = assertThrows(IllegalArgumentException.class, () -> new Task(VALID_TASK_ID,
							VALID_STATE, INVALID_TITLE, VALID_TYPE_STRING_NON_VERIFIABLE, VALID_OWNER,
							VALID_CREATOR, VALID_IS_VERIFIED, VALID_NOTES));
		assertEquals("Invalid task information.", e23.getMessage());

		Exception e24 = assertThrows(IllegalArgumentException.class, () -> new Task(VALID_TASK_ID,
							VALID_STATE, VALID_TITLE, INVALID_TYPE_STRING, VALID_OWNER,
							VALID_CREATOR, VALID_IS_VERIFIED, VALID_NOTES));
		assertEquals("Invalid task information.", e24.getMessage());

		Exception e25 = assertThrows(IllegalArgumentException.class, () -> new Task(VALID_TASK_ID,
							VALID_STATE, VALID_TITLE, VALID_TYPE_STRING_NON_VERIFIABLE, INVALID_OWNER,
							VALID_CREATOR, VALID_IS_VERIFIED, VALID_NOTES));
		assertEquals("Invalid task information.", e25.getMessage());

		Exception e26 = assertThrows(IllegalArgumentException.class, () -> new Task(VALID_TASK_ID,
							VALID_STATE, VALID_TITLE, VALID_TYPE_STRING_NON_VERIFIABLE, VALID_OWNER,
							INVALID_CREATOR, VALID_IS_VERIFIED, VALID_NOTES));
		assertEquals("Invalid task information.", e26.getMessage());

		Exception e27 = assertThrows(IllegalArgumentException.class, () -> new Task(VALID_TASK_ID,
							VALID_STATE, VALID_TITLE, VALID_TYPE_STRING_NON_VERIFIABLE, VALID_OWNER,
							VALID_CREATOR, INVALID_IS_VERIFIED, VALID_NOTES));
		assertEquals("Invalid task information.", e27.getMessage());

		Exception e28 = assertThrows(IllegalArgumentException.class, () -> new Task(VALID_TASK_ID,
							VALID_STATE, VALID_TITLE, VALID_TYPE_STRING_NON_VERIFIABLE, VALID_OWNER,
							VALID_CREATOR, VALID_IS_VERIFIED, INVALID_NOTES));
		assertEquals("Invalid task information.", e28.getMessage());
	}

	/**
	 * Test method for Task.addNoteToList(String)
	 */
	@Test
	public void testAddInvalidNoteToList() {		
		Exception e31 = assertThrows(IllegalArgumentException.class, () ->
							setTask.addNoteToList(null));
		assertEquals("Invalid task information.", e31.getMessage());
		Exception e32 = assertThrows(IllegalArgumentException.class, () ->
							setTask.addNoteToList(INVALID_NOTE));
		assertEquals("Invalid task information.", e32.getMessage());
	}

	/**
	 * Test method for Task.update(Command)
	 */
	@Test
	public void testUpdate() {
		//Default task testing
		
		defaultTask.update(new Command(CommandValue.CLAIM, VALID_OWNER, "Dummy claims task"));
		assertEquals("Owned", defaultTask.getStateName());
		assertEquals(2, defaultTask.getNotes().size());
		assertEquals("[Owned] Dummy claims task", defaultTask.getNotes().get(1));
		assertEquals("dname", defaultTask.getOwner());
		
		Exception e41 = assertThrows(IllegalArgumentException.class, () ->
							defaultTask.update(new Command(null, null, "Dummy claims task")));
		assertEquals(Command.COMMAND_ERROR_MESSAGE, e41.getMessage());
		assertEquals("Owned", defaultTask.getStateName());
		assertEquals(2, defaultTask.getNotes().size());
		assertEquals("dname", defaultTask.getOwner());
		
		defaultTask.update(new Command(CommandValue.PROCESS, null, "Dummy analyzes bug"));
		assertEquals("Processing", defaultTask.getStateName());
		assertEquals(3, defaultTask.getNotes().size());
		assertEquals("[Processing] Dummy analyzes bug", defaultTask.getNotes().get(2));
		assertEquals("dname", defaultTask.getOwner());
		
		defaultTask.update(new Command(CommandValue.PROCESS, null, "Dummy works RELENTLESSLY until 2am"));
		assertEquals("Processing", defaultTask.getStateName());
		assertEquals(4, defaultTask.getNotes().size());
		assertEquals("[Processing] Dummy works RELENTLESSLY until 2am", defaultTask.getNotes().get(3));
		assertEquals("dname", defaultTask.getOwner());
		
		defaultTask.update(new Command(CommandValue.VERIFY, null, "Dummy asks Kesav to check"));
		assertEquals("Verifying", defaultTask.getStateName());
		assertEquals(5, defaultTask.getNotes().size());
		assertEquals("[Verifying] Dummy asks Kesav to check", defaultTask.getNotes().get(4));
		assertEquals("dname", defaultTask.getOwner());
		
		defaultTask.update(new Command(CommandValue.PROCESS, null, "Kesav finds additional errors"));
		assertEquals("Processing", defaultTask.getStateName());
		assertEquals(6, defaultTask.getNotes().size());
		assertEquals("[Processing] Kesav finds additional errors", defaultTask.getNotes().get(5));
		assertEquals("dname", defaultTask.getOwner());
		
		defaultTask.update(new Command(CommandValue.VERIFY, null, "Dummy fixes and asks Kesav to check again"));
		assertEquals("Verifying", defaultTask.getStateName());
		assertEquals(7, defaultTask.getNotes().size());
		assertEquals("[Verifying] Dummy fixes and asks Kesav to check again", defaultTask.getNotes().get(6));
		assertEquals("dname", defaultTask.getOwner());
		
		defaultTask.update(new Command(CommandValue.COMPLETE, null, "Kesav approves! Dummy is finished"));
		assertEquals("Done", defaultTask.getStateName());
		assertEquals(8, defaultTask.getNotes().size());
		assertEquals("[Done] Kesav approves! Dummy is finished", defaultTask.getNotes().get(7));
		assertEquals("dname", defaultTask.getOwner());
		
		Exception e42 = assertThrows(UnsupportedOperationException.class, () ->
							defaultTask.update(new Command(CommandValue.COMPLETE, null,
							"Dr. Heckman approves! Dummy is finished")));
		assertEquals("Invalid transition.", e42.getMessage());
		assertEquals("Done", defaultTask.getStateName());
		assertEquals(8, defaultTask.getNotes().size());
		assertEquals("dname", defaultTask.getOwner());
		
		Exception e43 = assertThrows(UnsupportedOperationException.class, () ->
							defaultTask.update(new Command(CommandValue.REJECT, null,
							"Evil boss tries to reject task")));
		assertEquals("Invalid transition.", e43.getMessage());
		assertEquals("Done", defaultTask.getStateName());
		assertEquals(8, defaultTask.getNotes().size());
		assertEquals("dname", defaultTask.getOwner());
		
		defaultTask.update(new Command(CommandValue.BACKLOG, null,
								"Bug fix gives Dummy inspiration for a new program expansion"));
		assertEquals("Backlog", defaultTask.getStateName());
		assertEquals(9, defaultTask.getNotes().size());
		assertEquals("[Backlog] Bug fix gives Dummy inspiration for a new program expansion",
						defaultTask.getNotes().get(8));
		assertEquals(Task.UNOWNED, defaultTask.getOwner());
		
		defaultTask.update(new Command(CommandValue.REJECT, null,
								"Dummy realizes a flaw in his idea and decides to drop it"));
		assertEquals("Rejected", defaultTask.getStateName());
		assertEquals(10, defaultTask.getNotes().size());
		assertEquals("[Rejected] Dummy realizes a flaw in his idea and decides to drop it",
						defaultTask.getNotes().get(9));
		assertEquals(Task.UNOWNED, defaultTask.getOwner());
		
		//Set task testing
		
		setTask.update(new Command(CommandValue.REJECT, null, "Kesav doesn't need information"));
		assertEquals("Rejected", setTask.getStateName());
		assertEquals(1, setTask.getNotes().size());
		assertEquals("[Rejected] Kesav doesn't need information", setTask.getNotes().get(0));
		assertEquals(Task.UNOWNED, setTask.getOwner());
		
		Exception e44 = assertThrows(UnsupportedOperationException.class, () ->
							defaultTask.update(new Command(CommandValue.CLAIM, "dname",
							"Dummy attempts to claim task")));
		assertEquals("Invalid transition.", e44.getMessage());
		assertEquals("Rejected", setTask.getStateName());
		assertEquals(1, setTask.getNotes().size());
		assertEquals(Task.UNOWNED, setTask.getOwner());
		
		setTask.update(new Command(CommandValue.BACKLOG, null, "Kesav needs the information"));
		assertEquals("Backlog", setTask.getStateName());
		assertEquals(2, setTask.getNotes().size());
		assertEquals("[Backlog] Kesav needs the information", setTask.getNotes().get(1));
		assertEquals(Task.UNOWNED, setTask.getOwner());
		
		setTask.update(new Command(CommandValue.CLAIM, "kkalani", "Kesav decides to work on task"));
		assertEquals("Owned", setTask.getStateName());
		assertEquals(3, setTask.getNotes().size());
		assertEquals("[Owned] Kesav decides to work on task", setTask.getNotes().get(2));
		assertEquals("kkalani", setTask.getOwner());
		
		setTask.update(new Command(CommandValue.PROCESS, null, "Kesav starts researching"));
		assertEquals("Processing", setTask.getStateName());
		assertEquals(4, setTask.getNotes().size());
		assertEquals("[Processing] Kesav starts researching", setTask.getNotes().get(3));
		assertEquals("kkalani", setTask.getOwner());
		
		Exception e45 = assertThrows(UnsupportedOperationException.class, () ->
							defaultTask.update(new Command(CommandValue.VERIFY, null,
							"Kesav asks Dummy if 1 + 1 = 2")));
		assertEquals("Invalid transition.", e45.getMessage());
		assertEquals("Processing", setTask.getStateName());
		assertEquals(4, setTask.getNotes().size());
		assertEquals("kkalani", setTask.getOwner());
		
		setTask.update(new Command(CommandValue.COMPLETE, null, "Kesav finds useful info"));
		assertEquals("Done", setTask.getStateName());
		assertEquals(5, setTask.getNotes().size());
		assertEquals("[Done] Kesav finds useful info", setTask.getNotes().get(4));
		assertEquals("kkalani", setTask.getOwner());
		
		Exception e46 = assertThrows(IllegalArgumentException.class, () ->
							setTask.update(new Command(null, null, "Kesav finds useful info")));
		assertEquals(Command.COMMAND_ERROR_MESSAGE, e46.getMessage());
		assertEquals("Done", setTask.getStateName());
		assertEquals(5, setTask.getNotes().size());
		assertEquals("kkalani", setTask.getOwner());
		
		setTask.update(new Command(CommandValue.PROCESS, null, "Kesav decides to check facts"));
		assertEquals("Processing", setTask.getStateName());
		assertEquals(6, setTask.getNotes().size());
		assertEquals("[Processing] Kesav decides to check facts", setTask.getNotes().get(5));
		assertEquals("kkalani", setTask.getOwner());
		
		/*This task was created to meet previously insufficient coverage thresholds in some of
		 * Task's concrete state classes*/
		Task coverageAgent = new Task(12, "Processing", "Coverage Agent", "TW", "kkalani", "dname",
								":(", new ArrayList<String>());
		assertEquals("Processing", coverageAgent.getStateName());
		assertEquals(0, coverageAgent.getNotes().size());
		assertEquals("dname", coverageAgent.getOwner());
		
		coverageAgent.update(new Command(CommandValue.BACKLOG, null, "Dummy gives up :("));
		assertEquals("Backlog", coverageAgent.getStateName());
		assertEquals(1, coverageAgent.getNotes().size());
		assertEquals("[Backlog] Dummy gives up :(", coverageAgent.getNotes().get(0));
		assertEquals(Task.UNOWNED, coverageAgent.getOwner());
		
		coverageAgent.update(new Command(CommandValue.CLAIM, "kkalani", "Kesav takes on the task!"));
		assertEquals("Owned", coverageAgent.getStateName());
		assertEquals(2, coverageAgent.getNotes().size());
		assertEquals("[Owned] Kesav takes on the task!", coverageAgent.getNotes().get(1));
		assertEquals("kkalani", coverageAgent.getOwner());
		
		coverageAgent.update(new Command(CommandValue.BACKLOG, null, "Kesav gives up :("));
		assertEquals("Backlog", coverageAgent.getStateName());
		assertEquals(3, coverageAgent.getNotes().size());
		assertEquals("[Backlog] Kesav gives up :(", coverageAgent.getNotes().get(2));
		assertEquals(Task.UNOWNED, coverageAgent.getOwner());
	}

	/**
	 * Test method for Task.toString()
	 */
	@Test
	public void testToString() {
		String defaultString = defaultTask.toString();
		String setString = setTask.toString();
		
		String expectedDefaultString = "* 1,Backlog,New Task,B,kkalani,unowned,false" + "\n" +
											"- [Backlog] This is a note :)" + "\n";
		String expectedSetString = "* 1,Owned,New Task,KA,kkalani,dname,false" + "\n";
		
		assertEquals(expectedDefaultString, defaultString);
		assertEquals(expectedSetString, setString);
	} //End of method
} //End of class