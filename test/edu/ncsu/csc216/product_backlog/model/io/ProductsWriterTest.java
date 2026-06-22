package edu.ncsu.csc216.product_backlog.model.io;

import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

import org.junit.jupiter.api.Test;

import edu.ncsu.csc216.product_backlog.model.product.Product;
import edu.ncsu.csc216.product_backlog.model.task.Task;
import edu.ncsu.csc216.product_backlog.model.task.Task.Type;

/**
 * Tests the ProductsWriter class.
 * 
 * @author Kesav Kalanidhi
 */
class ProductsWriterTest {
	
	/** The expected file with Tasks all in the Backlog state that we are saving*/
	public static final String EXPECTED_FILE_DEFAULT = "test-files/exp_task_backlog.txt";
	/** The expected file with Tasks in various states that we are saving*/
	public static final String EXPECTED_FILE_SET = "test-files/exp_tasks.txt";
	
	/**
	 * Test method for ProductsWriter.writeProductsToFile(String, ArrayList)
	 */
	@Test
	void testWriteProductsToFile() {
		ArrayList<Product> defaultList = new ArrayList<Product>();
		
		Product product = new Product("Product");
		product.addTask("title1", Type.BUG, "creator1", "note1");
		product.addTask("title2", Type.FEATURE, "creator2", "note2");
		product.addTask("title3", Type.KNOWLEDGE_ACQUISITION, "creator3", "note3");
		
		Product aProduct = new Product("A Product");
		aProduct.addTask("title01", Type.TECHNICAL_WORK, "creator01", "note01");
		aProduct.addTask("title02", Type.FEATURE, "creator02", "note02");
		
		defaultList.add(product);
		defaultList.add(aProduct);
		
		assertEquals(2, defaultList.size());
		ProductsWriter.writeProductsToFile("test-files/act_task_backlog.txt", defaultList);
		checkFiles(EXPECTED_FILE_DEFAULT, "test-files/act_task_backlog.txt");
		
		ArrayList<Product> setList = new ArrayList<Product>();
		
		Product testProduct = new Product("Test Product");
		
		ArrayList<String> notes1 = new ArrayList<String>();
		notes1.add("[Backlog] note 1");
		Task task1 = new Task(7, "Backlog", "Test task 1", "B", "sesmith5", "unowned", "false", notes1);
		testProduct.addTask(task1);
		
		ArrayList<String> notes2 = new ArrayList<String>();
		notes2.add("[Backlog] note 2");
		notes2.add("[Owned] note");
		Task task2 = new Task(3, "Owned", "Test task 2", "KA", "sesmith", "owner", "false", notes2);
		testProduct.addTask(task2);
		
		setList.add(testProduct);
		
		assertEquals(1, setList.size());
		ProductsWriter.writeProductsToFile("test-files/act_tasks.txt", setList);
		checkFiles(EXPECTED_FILE_SET, "test-files/act_tasks.txt");
		
		ArrayList<Product> invalidList = new ArrayList<Product>();
		
		Product goodProduct = new Product("Product");
		product.addTask("title1", Type.BUG, "creator1", "note1");
		product.addTask("title2", Type.FEATURE, "creator2", "note2");
		product.addTask("title3", Type.KNOWLEDGE_ACQUISITION, "creator3", "note3");
		
		Product badProduct = new Product("A Product");
		
		invalidList.add(goodProduct);
		invalidList.add(badProduct);
		
		assertEquals(2, invalidList.size());
		Exception noTasks = assertThrows(IllegalArgumentException.class, () ->
								ProductsWriter.writeProductsToFile("does_not_save.txt", invalidList));
		assertEquals("Unable to save file.", noTasks.getMessage());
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