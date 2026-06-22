package edu.ncsu.csc216.product_backlog.model.product;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;

import edu.ncsu.csc216.product_backlog.model.command.Command;
import edu.ncsu.csc216.product_backlog.model.command.Command.CommandValue;
import edu.ncsu.csc216.product_backlog.model.task.Task;
import edu.ncsu.csc216.product_backlog.model.task.Task.Type;

/**
 * Tests the Product class.
 * 
 * @author Kesav Kalanidhi
 */
class ProductTest {
	
	/** Name for a product that would be valid*/
	public static final String VALID_PRODUCT_NAME = "New Product";
	/** Name for a product that would be invalid (empty)*/
	public static final String EMPTY_PRODUCT_NAME = "";
	/** Name for a product that would be invalid (null)*/
	public static final String NULL_PRODUCT_NAME = null;

	/**
	 * Test method for the Product constructor with signature Product(String)
	 */
	@Test
	void testProduct() {
		Product testProduct = new Product(VALID_PRODUCT_NAME);
		
		assertEquals(VALID_PRODUCT_NAME, testProduct.getProductName());
		assertEquals(0, testProduct.getTasks().size());
		
		Exception e101 = assertThrows(IllegalArgumentException.class,
							() -> new Product(EMPTY_PRODUCT_NAME));
		assertEquals("Invalid product name.", e101.getMessage());
		
		Exception e102 = assertThrows(IllegalArgumentException.class,
				() -> new Product(NULL_PRODUCT_NAME));
		assertEquals("Invalid product name.", e102.getMessage());
	}

	/**
	 * Test method for Product.addTask(Task) and Product.addTask(String, Type, String, String)
	 */
	@Test
	void testAddTask() {
		Product testProduct = new Product(VALID_PRODUCT_NAME);
		
		//Task firstTask = new Task(1, "Original Task", Type.BUG, "kkalani", "Testing tasks :)");
		ArrayList<String> firstTaskNotes = new ArrayList<String>();
		firstTaskNotes.add("[Backlog] Testing tasks :)");
		
		Task newTask = new Task(4, "Task 1", Type.BUG, "kkalani", "Task note");
		Task errorTask = new Task(4, "Task 2", Type.BUG, "kkalani", "Task note");
		Task extraTask = new Task(3, "Pre-task 1", Type.BUG, "kkalani", "DO THIS BEFORE TASK 1");
		
		testProduct.addTask("Original Task", Type.BUG, "kkalani", "Testing tasks :)");
		assertEquals(1, testProduct.getTasks().size());
		assertEquals(1, testProduct.getTasks().get(0).getTaskId());
		assertEquals("Backlog", testProduct.getTasks().get(0).getStateName());
		assertEquals("Original Task", testProduct.getTasks().get(0).getTitle());
		assertEquals("Bug", testProduct.getTasks().get(0).getTypeLongName());
		assertEquals("kkalani", testProduct.getTasks().get(0).getCreator());
		assertEquals(Task.UNOWNED, testProduct.getTasks().get(0).getOwner());
		assertFalse(testProduct.getTasks().get(0).isVerified());
		assertEquals(firstTaskNotes, testProduct.getTasks().get(0).getNotes());
		
		testProduct.addTask(newTask);
		assertEquals(2, testProduct.getTasks().size());
		assertEquals(newTask, testProduct.getTasks().get(1));
		assertEquals(4, testProduct.getTasks().get(1).getTaskId());
		
		Exception e111 = assertThrows(IllegalArgumentException.class, () ->
							testProduct.addTask(errorTask));
		assertEquals("Task cannot be added.", e111.getMessage());
		assertEquals(2, testProduct.getTasks().size());
		
		testProduct.addTask(extraTask);
		assertEquals(3, testProduct.getTasks().size());
		assertEquals(extraTask, testProduct.getTasks().get(1));
		assertEquals(3, testProduct.getTasks().get(1).getTaskId());
	}

	/**
	 * Test method for Product.getTaskById(int)
	 */
	@Test
	void testGetTaskById() {
		Product testProduct = new Product(VALID_PRODUCT_NAME);
		
		Task newTask = new Task(4, "Task 1", Type.BUG, "kkalani", "Task note");
		Task otherTask = new Task(5, "Task 2", Type.BUG, "kkalani", "Task note");
		
		testProduct.addTask(newTask);
		testProduct.addTask(otherTask);
		
		assertEquals(newTask, testProduct.getTaskById(4));
		assertEquals(otherTask, testProduct.getTaskById(5));
		assertNull(testProduct.getTaskById(0));
	}

	/**
	 * Test method for Product.deleteTaskById(int)
	 */
	@Test
	void testDeleteTaskById() {		
		Product testProduct = new Product(VALID_PRODUCT_NAME);
		
		Task newTask = new Task(4, "Task 1", Type.BUG, "kkalani", "Task note");
		Task otherTask = new Task(5, "Task 2", Type.BUG, "kkalani", "Task note");
		
		testProduct.addTask(newTask);
		testProduct.addTask(otherTask);
		testProduct.deleteTaskById(4);
		
		assertEquals(otherTask, testProduct.getTaskById(5));
		assertNull(testProduct.getTaskById(4));
		assertEquals(1, testProduct.getTasks().size());
		
		testProduct.deleteTaskById(0);
		
		assertEquals(otherTask, testProduct.getTaskById(5));
		assertNull(testProduct.getTaskById(4));
		assertEquals(1, testProduct.getTasks().size());
	}
	
	/**
	 * Test method for Product.executeCommand(int, Command)
	 */
	@Test
	void testExecuteCommand() {
		Product testProduct = new Product(VALID_PRODUCT_NAME);
		
		Task newTask = new Task(4, "Task 1", Type.BUG, "kkalani", "Task note");
		Task otherTask = new Task(5, "Task 2", Type.BUG, "kkalani", "Task note");
		
		testProduct.addTask(newTask);
		testProduct.addTask(otherTask);
		
		testProduct.executeCommand(4, new Command(CommandValue.CLAIM, "dname", "Dummy claims task"));
		
		assertEquals(2, testProduct.getTasks().size());
		assertEquals(newTask, testProduct.getTasks().get(0));
		assertEquals(otherTask, testProduct.getTasks().get(1));
		assertEquals("Owned", testProduct.getTasks().get(0).getStateName());
		assertEquals("[Owned] Dummy claims task", testProduct.getTasks().get(0).getNotes().get(1));
		assertEquals("Backlog", testProduct.getTasks().get(1).getStateName());
		
		testProduct.executeCommand(0, new Command(CommandValue.CLAIM, "dname", "Dummy claims task"));
		
		assertEquals(2, testProduct.getTasks().size());
		assertEquals(newTask, testProduct.getTasks().get(0));
		assertEquals(otherTask, testProduct.getTasks().get(1));
		assertEquals("Owned", testProduct.getTasks().get(0).getStateName());
		assertEquals("[Owned] Dummy claims task", testProduct.getTasks().get(0).getNotes().get(1));
		assertEquals("Backlog", testProduct.getTasks().get(1).getStateName());
	} //End of method
} //End of class