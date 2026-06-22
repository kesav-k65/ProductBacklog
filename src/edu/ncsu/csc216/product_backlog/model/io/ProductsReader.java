package edu.ncsu.csc216.product_backlog.model.io;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.Scanner;
import java.io.FileInputStream;
import edu.ncsu.csc216.product_backlog.model.product.Product;
import edu.ncsu.csc216.product_backlog.model.task.Task;
import edu.ncsu.csc216.product_backlog.model.task.Task.Type;

/**
 * The ProductsReader class is used for I/O in the ProductBacklog system and it only contains one
 * static method for other classes to use.
 * 
 * The method is called readProductsFile() and it takes in a String, searches for a file named with
 * that String, and translates the data in the file to Products. It makes use of some private helper
 * methods to do this. It returns all the valid Products it finds in the file or throws an
 * IllegalArgumentException if no file with the specified name can be found.
 * 
 * @author Kesav Kalanidhi
 */
public class ProductsReader {
	/**
	 * Takes in a file with Products formatted as Strings and reads the file to get the state of
	 * those Products. Returns an ArrayList containing all the properly filed Products found. Throws
	 * an IllegalArgumentException by catching a FileNotFoundException if the file name does not
	 * refer to any file.
	 * 
	 * @param fileName the name of the file being read
	 * @return productList an ArrayList containing the valid Products in the file or an empty list
	 * if there are no properly filed Products
	 * @throws IllegalArgumentException if a file with the fileName parameter as its name can't be
	 * found
	 */
	public static ArrayList<Product> readProductsFile(String fileName)	{
		try	{
			Scanner input = new Scanner(new FileInputStream(fileName));
			if (input.next().charAt(0) == '*')	{return new ArrayList<Product>(); }
			input.useDelimiter("\\r?\\n?[#]");
			ArrayList<Product> productList = new ArrayList<Product>();
			
			while (input.hasNext())	{				
				Product currentProduct = readProduct(input.next());
				
				if (currentProduct != null && currentProduct.getTasks().size() != 0)	{
					productList.add(currentProduct);
				} //End of if statement
			} //End of while loop
			
			return productList;
		}
		catch (FileNotFoundException fnfe)	{
			throw new IllegalArgumentException("Unable to load file.");
		}
		catch (NoSuchElementException exd)	{
			return new ArrayList<Product>();
		} //End of catch block
	} //End of method
	
	/**
	 * Takes in a String that has a Product toString and reads the String to get the state of
	 * the Product it represents. If the String is not properly formatted, null is returned.
	 * 
	 * @param productString the name of the file being read
	 * @return translation the Product represented by the String input or null
	 */
	private static Product readProduct(String productString)	{
		Scanner input = new Scanner(productString);
		input.useDelimiter("\\r?\\n?[*]");
		
		try	{			
			String productName = input.nextLine().trim();
			Product translation = new Product(productName);
			
			while (input.hasNext())	{
				Task currentTask = readTask(input.next());
				
				if (currentTask != null)	{
					boolean newId = true;
					
					for (Task task : translation.getTasks())	{
						if (currentTask.getTaskId() == task.getTaskId())	{
							newId = false;
						} //End of if statement
					} //End of for loop
					if (newId)	{translation.addTask(currentTask); }
				} //End of if statement
			} //End of while loop
			
			ArrayList<Integer> taskIdArray = new ArrayList<Integer>();
			for (Task task : translation.getTasks())	{
				taskIdArray.add(task.getTaskId());
			}
			
			for (int i = 0; i < taskIdArray.size(); i++)	{
				for (int j = i + 1; j < taskIdArray.size(); j++)	{
					if (taskIdArray.get(i) >= taskIdArray.get(j))	{
						input.close();
						return null;
					} //End of if statement
				} //End of inner for loop
			} //End of outer for loop
			
			input.close();
			return translation;
		}
		catch (NoSuchElementException exr)	{
			input.close();
			return null;
		} //End of catch block
	} //End of method
	
	/**
	 * Takes in a String that has a Task toString and reads the String to get the data of the Task
	 * it represents. If the String is not properly formatted, null is returned.
	 * 
	 * @param taskString the name of the file being read
	 * @return translation the Task represented by the String input or null
	 */
	private static Task readTask(String taskString)	{
		Scanner input = new Scanner(taskString);
		input.useDelimiter("\\r?\\n?[-]");
		String notNotes = input.next().trim();
		Scanner subInput = new Scanner(notNotes);
		subInput.useDelimiter(",");
		
		try	{						
			int taskId = subInput.nextInt();
			String stateName = subInput.next();
			String title = subInput.next();
			String typeName = subInput.next();
			String creator = subInput.next();
			String owner = subInput.next();
			String isVerified = subInput.next();
			
			if (subInput.hasNext())	{
				subInput.close();
				input.close();
				return null;
			}
			
			subInput.close();
			ArrayList<String> taskNotes = new ArrayList<String>();
			
			while (input.hasNext())	{
				taskNotes.add(input.next().trim().replaceAll("\r\n", " "));
			}
			
			if (taskNotes.size() < 1)	{
				input.close();
				return null;
			}
			
			Task translation = new Task(taskId, stateName, title, typeName, creator, owner,
											isVerified, taskNotes);
			
			if ((translation.getStateName().equals(Task.BACKLOG_NAME) ||
					translation.getStateName().equals(Task.REJECTED_NAME)) &&
					!translation.getOwner().equals(Task.UNOWNED))	{
					input.close();
					return null;
			}
			
			if (!translation.getStateName().equals(Task.BACKLOG_NAME) &&
					!translation.getStateName().equals(Task.REJECTED_NAME) &&
					translation.getOwner().equals(Task.UNOWNED))	{
					input.close();
					return null;
			}
			
			if (translation.getStateName().equals(Task.DONE_NAME) &&
					(translation.getType() == Type.KNOWLEDGE_ACQUISITION &&
					translation.isVerified() ||
					translation.getType() != Type.KNOWLEDGE_ACQUISITION &&
					!translation.isVerified()))	{
					input.close();
					return null;
			}
			
			input.close();
			return translation;
		}
		catch (NoSuchElementException | IllegalArgumentException exr)	{
			input.close();
			return null;
		} //End of catch block
	} //End of method
} //End of class