package edu.ncsu.csc216.product_backlog.model.backlog;

import static org.junit.jupiter.api.Assertions.*;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;
import org.junit.jupiter.api.Test;
import edu.ncsu.csc216.product_backlog.model.command.Command;
import edu.ncsu.csc216.product_backlog.model.command.Command.CommandValue;
import edu.ncsu.csc216.product_backlog.model.io.ProductsReader;
import edu.ncsu.csc216.product_backlog.model.task.Task;
import edu.ncsu.csc216.product_backlog.model.task.Task.Type;

/**
 * Tests the BacklogManager class.
 * 
 * @author Kesav Kalanidhi
 */
class BacklogManagerTest {
	
	/**
	 * Test method for BacklogManager.getInstance() and BacklogManager.resetManager()
	 */
	@Test
	void testGetAndResetInstance() {
		BacklogManager newBacklog = BacklogManager.getInstance();
		newBacklog.resetManager();
		
		assertEquals(0, newBacklog.getProductList().length);
		assertNull(newBacklog.getProductName());
		
		newBacklog.addProduct("New Product!");
		assertEquals(1, newBacklog.getProductList().length);
		assertEquals("New Product!", newBacklog.getProductName());
		
		newBacklog.resetManager();
		assertEquals(0, newBacklog.getProductList().length);
		assertNull(newBacklog.getProductName());
	}

	/**
	 * Test method for BacklogManager.loadFromFile(String) with a valid test case
	 * 
	 * (This is not an extensive test method since the io package is well tested)
	 */
	@Test
	void testLoadValidDataFromFile() {
		BacklogManager newBacklog = BacklogManager.getInstance();
		newBacklog.resetManager();
		
		newBacklog.loadFromFile("test-files/tasks1.txt");
		
		String[] actualProducts = newBacklog.getProductList();
		assertEquals(2, actualProducts.length);
		assertEquals("Shopping Cart Simulation", actualProducts[0]);
		assertEquals(6, newBacklog.getTasksAsArray().length);
		assertEquals("WolfScheduler", actualProducts[1]);
		newBacklog.loadProduct("WolfScheduler");
		assertEquals(3, newBacklog.getTasksAsArray().length);
	}
	
	/**
	 * Test method for BacklogManager.loadFromFile(String) with an invalid test case
	 */
	@Test
	void testLoadInvalidDataFromFile() {
		BacklogManager newBacklog = BacklogManager.getInstance();
		newBacklog.resetManager();
		
		assertThrows(IllegalArgumentException.class, () ->
						ProductsReader.readProductsFile("notafile"));
		assertEquals(0, newBacklog.getProductList().length);
	}

	/**
	 * Test method for BacklogManager.loadProduct(String)
	 */
	@Test
	void testLoadProduct() {
		BacklogManager newBacklog = BacklogManager.getInstance();
		newBacklog.resetManager();
		
		assertNull(newBacklog.getProductName());
		newBacklog.addProduct("First Product");
		assertEquals("First Product", newBacklog.getProductName());
		newBacklog.addProduct("Second Product");
		assertEquals("Second Product", newBacklog.getProductName());
		
		newBacklog.loadProduct("First Product");
		assertEquals("First Product", newBacklog.getProductName());
		newBacklog.deleteProduct();
		assertEquals("Second Product", newBacklog.getProductName());
		newBacklog.deleteProduct();
		assertNull(newBacklog.getProductName());
	}

	/**
	 * Test method for BacklogManager.addProduct(String) and BacklogManager.deleteProduct()
	 */
	@Test
	void testAddAndDeleteProduct() {		
		BacklogManager newBacklog = BacklogManager.getInstance();
		newBacklog.resetManager();
		
		assertEquals(0, newBacklog.getProductList().length);
		assertNull(newBacklog.getProductName());
		newBacklog.addProduct("First Product");
		assertEquals("First Product", newBacklog.getProductName());
		assertEquals(1, newBacklog.getProductList().length);
		newBacklog.addProduct("Second Product  ");
		assertEquals("Second Product", newBacklog.getProductName());
		assertEquals(2, newBacklog.getProductList().length);
		
		newBacklog.loadProduct("First Product");
		newBacklog.deleteProduct();
		assertEquals("Second Product", newBacklog.getProductName());
		assertEquals(1, newBacklog.getProductList().length);
		newBacklog.deleteProduct();
		assertNull(newBacklog.getProductName());
		assertEquals(0, newBacklog.getProductList().length);
	}

	/**
	 * Test method for BacklogManager.editProduct(String)
	 */
	@Test
	void testEditProduct() {
		BacklogManager newBacklog = BacklogManager.getInstance();
		newBacklog.resetManager();
		
		newBacklog.addProduct("First Product");
		newBacklog.addProduct("Third Product");
		assertEquals("Third Product", newBacklog.getProductName());
		assertEquals(2, newBacklog.getProductList().length);
		
		newBacklog.editProduct("Second Product");
		assertEquals("Second Product", newBacklog.getProductName());
		assertEquals(2, newBacklog.getProductList().length);
		
		Exception e301 = assertThrows(IllegalArgumentException.class, () ->
							newBacklog.editProduct("First Product"));
		assertEquals("Invalid product name.", e301.getMessage());
		assertEquals("Second Product", newBacklog.getProductName());
		assertEquals(2, newBacklog.getProductList().length);
		
		Exception e302 = assertThrows(IllegalArgumentException.class, () ->
							newBacklog.editProduct(null));
		assertEquals("Invalid product name.", e302.getMessage());
		assertEquals("Second Product", newBacklog.getProductName());
		assertEquals(2, newBacklog.getProductList().length);
		
		Exception e303 = assertThrows(IllegalArgumentException.class, () ->
							newBacklog.editProduct(""));
		assertEquals("Invalid product name.", e303.getMessage());
		assertEquals("Second Product", newBacklog.getProductName());
		assertEquals(2, newBacklog.getProductList().length);
	}

	/**
	 * Test method for BacklogManager.clearProducts()
	 */
	@Test
	void testClearProducts() {
		BacklogManager newBacklog = BacklogManager.getInstance();
		newBacklog.resetManager();
		
		newBacklog.addProduct("First Product");
		newBacklog.addProduct("Second Product");
		assertEquals("Second Product", newBacklog.getProductName());
		assertEquals(2, newBacklog.getProductList().length);
		
		newBacklog.clearProducts();
		assertEquals(null, newBacklog.getProductName());
		assertEquals(0, newBacklog.getProductList().length);
	}

	/**
	 * Test method for BacklogManager.getProductList()
	 */
	@Test
	void testGetProductList() {
		BacklogManager newBacklog = BacklogManager.getInstance();
		newBacklog.resetManager();
		
		newBacklog.addProduct("First Product");
		newBacklog.addProduct("Second Product");
		assertEquals("Second Product", newBacklog.getProductName());
		assertEquals(2, newBacklog.getProductList().length);
		
		String[] expectedList = new String[] {"First Product", "Second Product"};
		String[] actualList = newBacklog.getProductList();
		
		assertEquals(expectedList.length, actualList.length);
		for (int i = 0; i < expectedList.length; i++)	{
			assertEquals(expectedList[i], actualList[i]);
		} //End of for loop
	} //End of method

	/**
	 * Test method for BacklogManager.addTaskToProduct(String, Type, String, String) as well as
	 * BacklogManager.getTaskById(int) and BacklogManager.getTasksAsArray()
	 */
	@Test
	void testAddTaskToProductAndGetTask() {
		BacklogManager newBacklog = BacklogManager.getInstance();
		newBacklog.resetManager();
		assertEquals(null, newBacklog.getProductName());
		assertEquals(0, newBacklog.getProductList().length);
		
		newBacklog.addProduct("First Product");
		assertEquals("First Product", newBacklog.getProductName());
		assertEquals(1, newBacklog.getProductList().length);
		
		newBacklog.addTaskToProduct("Task 1-1", Type.FEATURE, "kkalani",
										"The quick brown fox jumps over the lazy dog!");
		assertEquals("First Product", newBacklog.getProductName());
		assertEquals(1, newBacklog.getProductList().length);
		
		Task actualTask = newBacklog.getTaskById(1);
		assertEquals("Task 1-1", actualTask.getTitle());
		assertEquals(Type.FEATURE, actualTask.getType());
		assertEquals("kkalani", actualTask.getCreator());
		assertEquals("- [Backlog] The quick brown fox jumps over the lazy dog!\n",
						actualTask.getNotesList());
		
		Task notATask1 = newBacklog.getTaskById(2);
		assertNull(notATask1);
		Task notATask2 = newBacklog.getTaskById(0);
		assertNull(notATask2);
		
		newBacklog.addTaskToProduct("Task 1-2", Type.BUG, "kkalani",
										"The quick brown fox jumps over the lazy dog!");
		assertEquals("First Product", newBacklog.getProductName());
		assertEquals(1, newBacklog.getProductList().length);
		
		newBacklog.addTaskToProduct("Task 1-3", Type.TECHNICAL_WORK, "kkalani",
										"The quick brown fox jumps over the lazy dog!");
		assertEquals("First Product", newBacklog.getProductName());
		assertEquals(1, newBacklog.getProductList().length);

		newBacklog.addTaskToProduct("Task 1-4", Type.KNOWLEDGE_ACQUISITION, "kkalani",
										"The quick brown fox jumps over the lazy dog!");
		assertEquals("First Product", newBacklog.getProductName());
		assertEquals(1, newBacklog.getProductList().length);
		
		String[][] expectedTaskArray = new String[][] {{"1", "Backlog", "Feature", "Task 1-1"},
														{"2", "Backlog", "Bug", "Task 1-2"},
														{"3", "Backlog", "Technical Work", "Task 1-3"},
														{"4", "Backlog", "Knowledge Acquisition", "Task 1-4"}};
		String[][] actualTaskArray = newBacklog.getTasksAsArray();
		
		assertEquals(expectedTaskArray.length, actualTaskArray.length);
		for (int i = 0; i < expectedTaskArray.length; i++)	{
			assertEquals(expectedTaskArray[i].length, actualTaskArray[i].length);
			for (int j = 0; j < expectedTaskArray[i].length; j++)	{
				assertEquals(expectedTaskArray[i][j], actualTaskArray[i][j]);
			} //End of inner for loop
		} //End of outer for loop
		
		Exception e311 = assertThrows(IllegalArgumentException.class, () ->
										newBacklog.addTaskToProduct(null, Type.FEATURE,
										"kkalani", "The quick brown fox jumps over the lazy dog!"));
		assertEquals("Invalid task information.", e311.getMessage());
		
		Exception e312 = assertThrows(IllegalArgumentException.class, () ->
										newBacklog.addTaskToProduct("Task 1-1", null,
										"kkalani", "The quick brown fox jumps over the lazy dog!"));
		assertEquals("Invalid task information.", e312.getMessage());
		
		Exception e313 = assertThrows(IllegalArgumentException.class, () ->
										newBacklog.addTaskToProduct("Task 1-1", Type.FEATURE,
										null, "The quick brown fox jumps over the lazy dog!"));
		assertEquals("Invalid task information.", e313.getMessage());
		
		Exception e314 = assertThrows(IllegalArgumentException.class, () ->
										newBacklog.addTaskToProduct("Task 1-1", Type.FEATURE,
										"kkalani", null));
		assertEquals("Invalid task information.", e314.getMessage());
	}

	/**
	 * Test method for BacklogManager.executeCommand(int, Command)
	 */
	@Test
	void testExecuteCommand() {
		BacklogManager newBacklog = BacklogManager.getInstance();
		newBacklog.resetManager();
		assertEquals(null, newBacklog.getProductName());
		assertEquals(0, newBacklog.getProductList().length);
		
		newBacklog.addProduct("First Product");
		assertEquals("First Product", newBacklog.getProductName());
		assertEquals(1, newBacklog.getProductList().length);
		
		newBacklog.addTaskToProduct("Task 1-1", Type.FEATURE, "kkalani",
										"The quick brown fox jumps over the lazy dog!");
		assertEquals("First Product", newBacklog.getProductName());
		assertEquals(1, newBacklog.getProductList().length);
		
		newBacklog.addTaskToProduct("Task 1-2", Type.KNOWLEDGE_ACQUISITION, "kkalani",
										"The quick brown fox jumps over the lazy dog!");
		assertEquals("First Product", newBacklog.getProductName());
		assertEquals(1, newBacklog.getProductList().length);
		
		newBacklog.executeCommand(2, new Command(CommandValue.CLAIM, "dname", "Dummy claims task."));
		newBacklog.executeCommand(0, new Command(CommandValue.CLAIM, "dname", "Dummy claims task."));
		newBacklog.executeCommand(-28, new Command(CommandValue.CLAIM, "dname", "Dummy claims task."));
		
		String[][] expectedTaskArray = new String[][] {{"1", "Backlog", "Feature", "Task 1-1"},
														{"2", "Owned", "Knowledge Acquisition",
															"Task 1-2"}};
		String[][] actualTaskArray = newBacklog.getTasksAsArray();

		assertEquals(expectedTaskArray.length, actualTaskArray.length);
		for (int i = 0; i < expectedTaskArray.length; i++)	{
		assertEquals(expectedTaskArray[i].length, actualTaskArray[i].length);
			for (int j = 0; j < expectedTaskArray[i].length; j++)	{
				assertEquals(expectedTaskArray[i][j], actualTaskArray[i][j]);
			} //End of inner for loop
		} //End of outer for loop
	} //End of method

	/**
	 * Test method for BacklogManager.deleteTaskById(int)
	 */
	@Test
	void testDeleteTaskById() {
		BacklogManager newBacklog = BacklogManager.getInstance();
		newBacklog.resetManager();
		assertEquals(null, newBacklog.getProductName());
		assertEquals(0, newBacklog.getProductList().length);
		
		newBacklog.addProduct("First Product");
		assertEquals("First Product", newBacklog.getProductName());
		assertEquals(1, newBacklog.getProductList().length);
		
		newBacklog.addTaskToProduct("Task 1-1", Type.FEATURE, "kkalani",
										"The quick brown fox jumps over the lazy dog!");
		assertEquals("First Product", newBacklog.getProductName());
		assertEquals(1, newBacklog.getProductList().length);
		
		newBacklog.addTaskToProduct("Task 1-2", Type.BUG, "kkalani",
										"The quick brown fox jumps over the lazy dog!");
		assertEquals("First Product", newBacklog.getProductName());
		assertEquals(1, newBacklog.getProductList().length);

		newBacklog.addTaskToProduct("Task 1-3", Type.TECHNICAL_WORK, "kkalani",
										"The quick brown fox jumps over the lazy dog!");
		assertEquals("First Product", newBacklog.getProductName());
		assertEquals(1, newBacklog.getProductList().length);

		newBacklog.addTaskToProduct("Task 1-4", Type.KNOWLEDGE_ACQUISITION, "kkalani",
										"The quick brown fox jumps over the lazy dog!");
		assertEquals("First Product", newBacklog.getProductName());
		assertEquals(1, newBacklog.getProductList().length);
		
		newBacklog.deleteTaskById(3);
		newBacklog.deleteTaskById(0);
		newBacklog.deleteTaskById(-5);
		
		String[][] expectedTaskArray = new String[][] {{"1", "Backlog", "Feature", "Task 1-1"},
														{"2", "Backlog", "Bug", "Task 1-2"},
														{"4", "Backlog", "Knowledge Acquisition", "Task 1-4"}};
		String[][] actualTaskArray = newBacklog.getTasksAsArray();

		assertEquals(expectedTaskArray.length, actualTaskArray.length);
		for (int i = 0; i < expectedTaskArray.length; i++)	{
			assertEquals(expectedTaskArray[i].length, actualTaskArray[i].length);
			for (int j = 0; j < expectedTaskArray[i].length; j++)	{
				assertEquals(expectedTaskArray[i][j], actualTaskArray[i][j]);
			} //End of inner for loop
		} //End of outer for loop
		
		newBacklog.deleteTaskById(1);
		newBacklog.deleteTaskById(4);
		newBacklog.deleteTaskById(2);
		
		assertEquals(0, newBacklog.getTasksAsArray().length);
	}

	/**
	 * Test method for BacklogManager.saveToFile(String)
	 * 
	 * (This is not an extensive test method since the io package is well tested)
	 */
	@Test
	void testSaveToFile() {
		BacklogManager newBacklog = BacklogManager.getInstance();
		newBacklog.resetManager();
		
		newBacklog.addProduct("Product");
		newBacklog.addTaskToProduct("title1", Type.BUG, "creator1", "note1");
		newBacklog.addTaskToProduct("title2", Type.FEATURE, "creator2", "note2");
		newBacklog.addTaskToProduct("title3", Type.KNOWLEDGE_ACQUISITION, "creator3", "note3");
		
		newBacklog.addProduct("A Product");
		newBacklog.addTaskToProduct("title01", Type.TECHNICAL_WORK, "creator01", "note01");
		newBacklog.addTaskToProduct("title02", Type.FEATURE, "creator02", "note02");
		
		assertEquals(2, newBacklog.getProductList().length);
		newBacklog.saveToFile("test-files/act_task_backlog.txt");
		checkFiles("test-files/exp_task_backlog.txt", "test-files/act_task_backlog.txt");
		
		newBacklog.resetManager();
		Exception exn1 = assertThrows(IllegalArgumentException.class, () ->
							newBacklog.saveToFile("does_not_compute_roger_roger.txt"));
		assertEquals("Unable to save file.", exn1.getMessage());
		
		BacklogManager backlog2 = BacklogManager.getInstance();
		Exception exn2 = assertThrows(IllegalArgumentException.class, () ->
		backlog2.saveToFile("does_not_compute_roger_roger.txt"));
		assertEquals("Unable to save file.", exn2.getMessage());
		
		backlog2.addProduct("Don't save this");
		Exception exn3 = assertThrows(IllegalArgumentException.class, () ->
		backlog2.saveToFile("does_not_compute_roger_roger.txt"));
		assertEquals("Unable to save file.", exn3.getMessage());
	}
	
	/**
	 * Helper method to compare two files for the same contents
	 * @param expFile expected output
	 * @param actFile actual output
	 */
	private void checkFiles(String expFile, String actFile) {
		try (Scanner expScanner = new Scanner(new File(expFile));
			 Scanner actScanner = new Scanner(new File(actFile));) {
			
			while (expScanner.hasNextLine()) {
				assertEquals(expScanner.nextLine(), actScanner.nextLine());
			}
			
			expScanner.close();
			actScanner.close();
		}
		catch (IOException e) {
			fail("Error reading files.");
		} //End of catch block
	} //End of method
} //End of class