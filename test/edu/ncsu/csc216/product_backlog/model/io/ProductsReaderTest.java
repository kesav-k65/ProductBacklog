package edu.ncsu.csc216.product_backlog.model.io;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;

import edu.ncsu.csc216.product_backlog.model.product.Product;
import edu.ncsu.csc216.product_backlog.model.task.Task;

/**
 * Tests the ProductsReader class.
 * 
 * @author Kesav Kalanidhi
 */
class ProductsReaderTest {
	/** Name of a valid test file with properly filed Products*/
	public static final String VALID_TEST_FILE_1 = "test-files/tasks1.txt";
	/** Name of a valid test file with a properly filed but disorganized Product*/
	public static final String VALID_TEST_FILE_2 = "test-files/tasks2.txt";
	
	/**
	 * Test method for ProductsReader.readProductsFile(String) with valid cases
	 */
	@Test
	void testReadValidProductsFile() {
		ArrayList<Product> eps = new ArrayList<Product>();
		
		Product ep1 = new Product("Shopping Cart Simulation");
		Product ep2 = new Product("WolfScheduler");
		
		ArrayList<String> et11Notes = new ArrayList<String>();
		et11Notes.add("[Backlog] Express carts always choose the shortest line. If there are multiple shortest lines, an express cart chooses the one with the smallest index.");
		
		ArrayList<String> et12Notes = new ArrayList<String>();
		et12Notes.add("[Backlog] Regular carts always choose the shortest line excluding the express register line (at index 0). If there are multiple shortest lines, a regular cart chooses one with the smallest index.");
		et12Notes.add("[Owned] Adding to sesmith5 backlog.");
		
		ArrayList<String> et13Notes = new ArrayList<String>();
		et13Notes.add("[Backlog] Learn more about Swing to debug GUI.");
		et13Notes.add("[Owned] Adding to sesmith5 backlog.");
		et13Notes.add("[Processing] Found Swing tutorials at http://docs.oracle.com/javase/tutorial/uiswing/start/.");
		
		ArrayList<String> et14Notes = new ArrayList<String>();
		et14Notes.add("[Backlog] Special carts are failing system tests associated with wait time.");
		et14Notes.add("[Owned] Adding to sesmith5 backlog.");
		et14Notes.add("[Processing] Replicated failure locally in unit test.");
		et14Notes.add("[Verifying] Implementation complete. Requires peer inspection.");
		
		ArrayList<String> et15Notes = new ArrayList<String>();
		et15Notes.add("[Backlog] Special carts always choose the shortest special register line. If there are multiple shortest special register lines, a special cart chooses one with the smallest index.");
		et15Notes.add("[Owned] Adding to sesmith5 backlog.");
		et15Notes.add("[Processing] Created hierarchy to prepare for other cart types.");
		et15Notes.add("[Verifying] Implementation complete. Requires peer inspection.");
		et15Notes.add("[Done] No problems found during inspection.");
		
		ArrayList<String> et16Notes = new ArrayList<String>();
		et16Notes.add("[Backlog] Add flatbed carts to simulation.");
		et16Notes.add("[Owned] Rejected. Flatbed carts won't fit through physical register stations.");
		
		ArrayList<String> et21Notes = new ArrayList<String>();
		et21Notes.add("[Backlog] Events should have a weekly repeat of every 1, 2, 3, or 4 weeks.");
		et21Notes.add("[Owned] Weekly repeat is unnecessary when creating ideal week.");
		
		ArrayList<String> et22Notes = new ArrayList<String>();
		et22Notes.add("[Backlog] Users can create events to identify places during their week where they have scheduled activities other than class.");
		
		ArrayList<String> et23Notes = new ArrayList<String>();
		et23Notes.add("[Backlog] Users can add courses to their schedule.");
		et23Notes.add("[Owned] Assigning to jctetter.");
		et23Notes.add("[Processing] Creating Course class.");
		et23Notes.add("[Processing] Adding error checking on course name.");
		et23Notes.add("[Processing] Adding tests for Course.");
		et23Notes.add("[Verifying] Request peer review.");
		et23Notes.add("[Done] Updates meet requirements and test pass.");
		
		Task et11 = new Task(1, "Backlog", "Express Carts", "F", "jep", "unowned", "false", et11Notes);
		Task et12 = new Task(2, "Owned", "Regular Carts", "F", "jep", "sesmith5", "false", et12Notes);
		Task et13 = new Task(3, "Processing", "Java Swing", "KA", "sesmith5", "sesmith5", "false",
								et13Notes);
		Task et14 = new Task(5, "Verifying", "Calculating Wait Time", "B", "jdyoung2", "sesmith5",
								"false", et14Notes);
		Task et15 = new Task(8, "Done", "Special Carts", "F", "jep", "sesmith5", "true", et15Notes);
		Task et16 = new Task(10, "Rejected", "Flatbed carts", "F", "jep", "unowned", "false",
								et16Notes);
		ep1.addTask(et11);
		ep1.addTask(et12);
		ep1.addTask(et13);
		ep1.addTask(et14);
		ep1.addTask(et15);
		ep1.addTask(et16);
		
		Task et21 = new Task(2, "Rejected", "Weekly Repeat", "F", "sesmith5", "unowned", "false",
								et21Notes);
		Task et22 = new Task(5, "Backlog", "Add Event", "F", "sesmith5", "unowned", "false", et22Notes);
		Task et23 = new Task(6, "Done", "Add Course", "F", "sesmith5", "jctetter", "true", et23Notes);
		ep2.addTask(et21);
		ep2.addTask(et22);
		ep2.addTask(et23);
		
		eps.add(ep1);
		eps.add(ep2);
		
		ArrayList<Product> actualProducts = ProductsReader.readProductsFile(VALID_TEST_FILE_1);
		assertEquals(2, actualProducts.size());
			
		for (int i = 0; i < 2; i++)	{
			assertEquals(eps.get(i).getProductName(), actualProducts.get(i).getProductName());
			for (Task task : eps.get(i).getTasks())	{
				int taskId = task.getTaskId();
				Task actualTask = actualProducts.get(i).getTaskById(taskId);
				
				assertEquals(taskId, actualTask.getTaskId());
				assertEquals(task.getStateName(), actualTask.getStateName());
				assertEquals(task.getType(), actualTask.getType());
				assertEquals(task.getTitle(), actualTask.getTitle());
				assertEquals(task.getOwner(), actualTask.getOwner());
				assertEquals(task.getCreator(), actualTask.getCreator());
				assertEquals(task.isVerified(), actualTask.isVerified());
				for (int j = 0; j < task.getNotes().size(); j++)	{
					assertEquals(task.getNotes().get(j).trim().length(),
									actualTask.getNotes().get(j).trim().length());
					for (int k = 0; k < task.getNotes().get(j).trim().length(); k++)	{
						if (task.getNotes().get(j).trim().charAt(k) != ' ' ||
								actualTask.getNotes().get(j).trim().charAt(k) != '\n')	{
							assertEquals(task.getNotes().get(j).trim().charAt(k),
											actualTask.getNotes().get(j).trim().charAt(k));
						}
					} //End of third nested for loop
				} //End of second nested for loop
			} //End of first nested for loop
		} //End of for loop
		
		ArrayList<Product> actualProducts2 = ProductsReader.readProductsFile(VALID_TEST_FILE_2);
		assertEquals(1, actualProducts2.size());
			
		for (int i = 0; i < 1; i++)	{
			assertEquals(eps.get(i).getProductName(), actualProducts2.get(i).getProductName());
			for (Task task : eps.get(i).getTasks())	{
				int taskId = task.getTaskId();
				Task actualTask = actualProducts2.get(i).getTaskById(taskId);
				
				assertEquals(taskId, actualTask.getTaskId());
				assertEquals(task.getStateName(), actualTask.getStateName());
				assertEquals(task.getType(), actualTask.getType());
				assertEquals(task.getTitle(), actualTask.getTitle());
				assertEquals(task.getOwner(), actualTask.getOwner());
				assertEquals(task.getCreator(), actualTask.getCreator());
				assertEquals(task.isVerified(), actualTask.isVerified());
				for (int j = 0; j < task.getNotes().size(); j++)	{
					assertEquals(task.getNotes().get(j).trim().length(),
									actualTask.getNotes().get(j).trim().length());
					for (int k = 0; k < task.getNotes().get(j).trim().length(); k++)	{
						if (task.getNotes().get(j).trim().charAt(k) != ' ' ||
								actualTask.getNotes().get(j).trim().charAt(k) != '\n')	{
							assertEquals(task.getNotes().get(j).trim().charAt(k),
											actualTask.getNotes().get(j).trim().charAt(k));
						} //End of if statement
					} //End of third nested for loop
				} //End of second nested for loop
			} //End of first nested for loop
		} //End of for loop
	} //End of method
	
	/**
	 * Test method for ProductsReader.readProductsFile(String) with invalid cases
	 */
	@Test
	void testReadInvalidProductsFile() {
		ArrayList<Product> noProducts = new ArrayList<Product>();
		
		try	{
			for (int fileNum = 3; fileNum < 26; fileNum++)	{
				noProducts = ProductsReader.readProductsFile("test-files/tasks" + fileNum + ".txt");
				assertEquals(0, noProducts.size());
			}
		}
		catch (Exception e) {
			fail("Unexpected Exception");
		}
		
		Exception e201 = assertThrows(IllegalArgumentException.class, () ->
							ProductsReader.readProductsFile("test-files/tasks0.txt"));
		assertEquals("Unable to load file.", e201.getMessage());
	} //End of method
} //End of class