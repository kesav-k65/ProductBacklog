package edu.ncsu.csc216.product_backlog.model.io;

import java.io.File;
import java.io.IOException;
import java.io.PrintStream;
import java.util.ArrayList;
import edu.ncsu.csc216.product_backlog.model.product.Product;
import edu.ncsu.csc216.product_backlog.model.task.Task;

/**
 * This class provides the service of writing Products to the BacklogManager class.
 * 
 * Only one static method exists in this class, namely writeProductsToFile(). The method is
 * responsible for taking a specified ArrayList of Products and writing the Products in proper format
 * to a file with a specified String as its file name.
 * 
 * @author Kesav Kalanidhi
 */
public class ProductsWriter {
	/**
	 * Writes a given ArrayList of Products to a file specified by the fileName parameter. The
	 * Products are documented in proper format. The writing process is suspended with an
	 * IllegalArgumentException if any of the Products in the BacklogManager have zero Tasks.
	 * 
	 * @param fileName the name of the file we would like to save the Products to
	 * @param productList the list of Products we are writing up to the file 
	 * @throws IllegalArgumentException if any problems arise in the file writing process or if any
	 * Products do not have any Tasks under them
	 */
	public static void writeProductsToFile(String fileName, ArrayList<Product> productList)	{		
		try	{
			for (Product product : productList)	{
				if (product.getTasks().size() == 0)	{
					throw new IllegalArgumentException("Unable to save file.");
				} //End of if statement
			} //End of for loop
			
			PrintStream fileWriter = new PrintStream(new File(fileName));
			
			for (Product product : productList)	{
				fileWriter.println("# " + product.getProductName());
				
				for (Task task : product.getTasks())	{
					fileWriter.print(task);
				} //End of inner for loop
			} //End of outer for loop
			
			fileWriter.close();
		}
		catch (IOException exw)	{
			throw new IllegalArgumentException("Unable to save file.");
		} //End of catch block
	} //End of method
} //End of class