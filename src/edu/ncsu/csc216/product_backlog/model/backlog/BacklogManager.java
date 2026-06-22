package edu.ncsu.csc216.product_backlog.model.backlog;

import java.util.ArrayList;

import edu.ncsu.csc216.product_backlog.model.command.Command;
import edu.ncsu.csc216.product_backlog.model.io.ProductsReader;
import edu.ncsu.csc216.product_backlog.model.io.ProductsWriter;
import edu.ncsu.csc216.product_backlog.model.product.Product;
import edu.ncsu.csc216.product_backlog.model.task.Task;
import edu.ncsu.csc216.product_backlog.model.task.Task.Type;

/**
 * The BacklogManager class represents a BacklogManager that manages the entire system. An important
 * characteristic of it is that it implements the Singleton Design Pattern, meaning that there is only
 * one BacklogManager object in the system at any given time.
 * 
 * A BacklogManager has a singleton variable to keep track of the BacklogManager, an ArrayList of
 * Products called products, and a currentProduct being worked with (there is only one at any given
 * time).
 * 
 * The class has one private constructor that sets the singleton to a new BacklogManager. Its privacy
 * means that the only way to access the BacklogManager is to call the static getInstance() method,
 * which calls the constructor if the singleton is null and returns the singleton. The protected
 * resetManager() method sets the singleton to null.
 * 
 * This class has the standard public getter for the productName. The getProductList() method returns
 * the names of the Products in the products variable in an array. The getTaskById() method searches
 * through the currentProduct's tasks and returns the Task with an id matching the int parameter, if
 * found. The getTasksAsArray() method returns a four columned 2D array with the data for the
 * currentProduct's tasks.
 * 
 * The loadFromFile() method delegates to the ProductsReader class to get and translate data from a
 * file with the name of the String parameter. The saveToFile() method makes use of the
 * ProductsWriter class to write all the BacklogManager data to a file. The loadProduct() method
 * searches for a Product with a name matching the String parameter and it makes that Product the
 * currentProduct if found.
 * 
 * The addProduct() method takes in a String and delegates to the Product class to add a new Product
 * to the system with the specified name. The editProduct() method takes in a String and delegates to
 * the Product class to change the currentProduct's name to the specified name. Both of these methods
 * use a private helper to check the existing Products for duplicate names.
 * 
 * The deleteProduct() method deletes the currentProduct. The clearProducts() method deletes every
 * Product in products.
 * 
 * The addTaskToProduct() method takes in Task fields and delegates to the Product class to add a new
 * Task to the currentProduct. The executeCommand() method takes in an int and a Command and executes
 * on the currentProduct by searching for a Task with the desired id and changing its state. The
 * deleteTaskById() method takes in an int and deletes the Task in the currentProduct's tasks with a
 * matching id number, if found.
 * 
 * @author Kesav Kalanidhi
 */
public class BacklogManager {
	/**
	 * Instance of the class representing the one and only BacklogManager in the system, which can
	 * either be a BacklogManager object or null at any given time
	 */
	private static BacklogManager singleton;
	/** Running list of Products in the BacklogManager*/
	private ArrayList<Product> products;
	/** The current Product being worked with in the BacklogManager*/
	private Product currentProduct;
	
	/**
	 * The constructor is only called in getInstance if the singleton variable needs to be created.
	 * The only action here is that the products variable is set to a new ArrayList of Products.
	 * The currentProduct variable remains null.
	 */
	private BacklogManager()	{
		clearProducts();
		singleton = this;
	}
	
	/**
	 * First, the getInstance method checks if the singleton variable is null. If null, the
	 * BacklogManager constructor is called to give the singleton a non-null state. Otherwise, no
	 * action is taken. The method ends by returning singleton.
	 * 
	 * Note that is method is static and is thus called as BacklogManager.getInstance().
	 * 
	 * @return singleton the variable representing the only instance of BacklogManager
	 */
	public static BacklogManager getInstance()	{
		if (singleton == null)	{
			singleton = new BacklogManager();
		}
		
		return singleton;
	}
	
	/**
	 * Resets the BacklogManager by clearing all data, thus eliminating the only instance of
	 * BacklogManager. Data includes the singleton, the ArrayList of Products, and the current
	 * Product.
	 */
	protected void resetManager()	{
		singleton.clearProducts();
		currentProduct = null;
		singleton = null;
	}
	
	/**
	 * Takes in a String parameter representing the name of a file and reads data from the file.
	 * Adds any Products in their proper format found in the file to the BacklogManager. If a problem
	 * arises, the reading is suspended with an IllegalArgumentException.
	 * 
	 * @param fileName the name of the file being read
	 * @throws IllegalArgumentException if anything goes wrong with the reading
	 */
	public void loadFromFile(String fileName)	{
		ArrayList<Product> loadedProducts = ProductsReader.readProductsFile(fileName);
		
		for (Product product : loadedProducts)	{
			products.add(product);
		}
		
		if (loadedProducts.size() > 0)	{
			currentProduct = loadedProducts.get(0);
		}
		singleton = this;
	}
	
	/**
	 * Takes in a String parameter representing a Product name and searches the products for a match.
	 * If a match is found, the currentProduct is set to the found Product. An IllegalArgumentException
	 * is thrown if nothing is found with the specified productName.
	 * 
	 * @param productName the name of the Product being searched for
	 * @throws IllegalArgumentException if no Product in products has the name of the parameter
	 */
	public void loadProduct(String productName)	{
		boolean loaded = false;
		for (Product product : products)	{
			if (product.getProductName().equals(productName))	{
				currentProduct = product;
				loaded = true;
			} //End of if statement
		} //End of for loop
		
		if (!loaded)	{throw new IllegalArgumentException("Product not available."); }
		
		singleton = this;
	}
	
	/**
	 * Adds a Product to the products ArrayList by creating a Product with the String parameter as
	 * the name, and adding the Product to the back of products. Before the Product is created, the
	 * name is checked to ensure that there is not already a Product with the same name as the
	 * parameter. If there is a duplicate name, an IllegalArgumentException is thrown. That type of
	 * exception is also thrown for a null or empty String parameter.
	 * 
	 * If added to products, the new Product also becomes the currentProduct in the BacklogManager.
	 * 
	 * @param newName the proposed name of the new Product
	 * @throws IllegalArgumentException if the new name is a duplicate of an existing Product's name
	 * or the name is null or empty
	 */
	public void addProduct(String newName)	{
		if (newName == null || "".equals(newName))	{throw new IllegalArgumentException("Invalid product name."); }
		for (Product product : products)	{
			if (product.getProductName().toUpperCase().equals(newName.toUpperCase()))	{
				throw new IllegalArgumentException("Invalid product name.");
			} //End of if statement
		} //End of for loop
		
		Product newProduct = new Product(newName.trim());
		products.add(newProduct);
		loadProduct(newName.trim());
		singleton = this;
	}
	
	/**
	 * Edits the currentProduct by changing its name to the String parameter. Before the change is
	 * made, the name is checked to ensure that there is not already a Product with the same name as
	 * the parameter. If there is a duplicate name, an IllegalArgumentException is thrown. That
	 * exception is also thrown for a null or empty parameter.
	 * 
	 * @param newName the proposed new name of the Product
	 * @throws IllegalArgumentException if the new name is a duplicate of an existing Product's name
	 * or the name is null or empty
	 */
	public void editProduct(String newName)	{
		if (newName == null || "".equals(newName))	{
			throw new IllegalArgumentException("Invalid product name.");
		}
		for (Product product : products)	{
			if (product.getProductName().toUpperCase().equals(newName.toUpperCase()))	{
				throw new IllegalArgumentException("Invalid product name.");
			} //End of if statement
		} //End of for loop
		
		if (currentProduct != null)	{currentProduct.setProductName(newName.trim()); }
		else	{throw new IllegalArgumentException("No product selected."); }
		
		singleton = this;
	}
	
	/**
	 * Deletes the currentProduct, unless there is no currentProduct, in which case an
	 * IllegalArgumentException is thrown. After deletion, the new currentProduct is the first one
	 * in products or null if the deleted Product was the only one in products.
	 * 
	 * @throws IllegalArgumentException if the currentProduct is null
	 */
	public void deleteProduct() {		
		if (currentProduct != null)	{products.remove(currentProduct); }
		else	{throw new IllegalArgumentException("No product selected."); }
		
		if (products.size() < 1)	{currentProduct = null; }
		else	{currentProduct = products.get(0); }
		
		singleton = this;
	}
	
	/**
	 * Makes products an empty list and sets the currentProduct to null.
	 */
	public void clearProducts() {
		products = new ArrayList<Product>();
		currentProduct = null;
		singleton = this;
	}
	
	/**
	 * Returns the name of the currentProduct or null if there is no currentProduct.
	 * 
	 * @return currentName the name of the currentProduct
	 */
	public String getProductName()	{
		if (currentProduct == null)	{
			return null;
		}
		
		String currentName = currentProduct.getProductName();
		return currentName;
	}
	
	/**
	 * Returns the names of all the Products in the ArrayList of Products, listed in an array of
	 * Strings. The listing orders in the ArrayList and the array are the same.
	 * 
	 * @return names an array containing all the names of the Products in the BacklogManager
	 */
	public String[] getProductList()	{
		String[] names = new String[products.size()];
		for (int i = 0; i < names.length; i++)	{
			names[i] = products.get(i).getProductName();
		}
		return names;
	}
	
	/**
	 * Takes in the Task fields of its title, type, creator, and an original note. Creates and adds
	 * a Task with the specified parameters to the currentProduct.
	 * 
	 * @param title the title of the new Task
	 * @param type the Type of the new Task
	 * @param creator the creator of the new Task
	 * @param note the original note of the new Task
	 */
	public void addTaskToProduct(String title, Type type, String creator, String note)	{
		if (currentProduct != null)	{
			currentProduct.addTask(title, type, creator, note);
		}
		
		singleton = this;
	}
	
	/**
	 * Takes in an int parameter specifying a Task id and searches the currentProduct's list of
	 * Tasks for that id. If the id is found, the Task in the Product that had it is updated due to
	 * the other parameter, a Command. Otherwise, no changes are made.
	 * 
	 * @param id the id being searched for in the Product's list of Tasks
	 * @param c the Command that will be passed to the Task if a Task with the id is found
	 */
	public void executeCommand(int id, Command c)	{
		if (currentProduct != null)	{
			currentProduct.executeCommand(id, c);
		}
		
		singleton = this;
	}
	
	/**
	 * Takes in an int parameter specifying a Task id and searches the currentProduct's list of
	 * Tasks for that id. If the id is found, the Task that had it is deleted from the list of Tasks.
	 * Otherwise, no changes are made to the list of Tasks.
	 * 
	 * @param id the id being searched for in the Product's list of Tasks
	 */
	public void deleteTaskById(int id)	{
		if (currentProduct != null)	{
			currentProduct.deleteTaskById(id);
		}
		
		singleton = this;
	}
	
	/**
	 * Takes in an int parameter specifying a Task id and searches the Product's list of Tasks for
	 * that id. If the id is found, the Task that had it is returned. If the id is not found, null
	 * is returned.
	 * 
	 * @param id the id being searched for in the Product's list of Tasks
	 * @return t the Task with the specified id in currentProduct or null if currentProduct is null
	 */
	public Task getTaskById(int id)	{
		if (currentProduct != null)	{
			Task t = currentProduct.getTaskById(id);
			return t;
		}
		
		return null;
	}
	
	/**
	 * First, this method checks if the currentProduct is null. If it is null, then null is returned.
	 * 
	 * Otherwise, the method proceeds to return a 2D array of Strings with four columns and as many
	 * rows as there are in the currentProduct's Task list. The first column holds Task ids, the
	 * second holds Task state names, the third holds Task Types, and the fourth holds Task titles.
	 * 
	 * @return taskArray the 2D String array containing information about each Task in the
	 * currentProduct
	 */
	public String[][] getTasksAsArray()	{
		if (currentProduct != null)	{
			String[][] taskArray = new String[currentProduct.getTasks().size()][4];
			
			for (int i = 0; i < taskArray.length; i++)	{
				Task t = currentProduct.getTasks().get(i);
				
				taskArray[i][0] = String.valueOf(t.getTaskId());
				taskArray[i][1] = t.getStateName();
				taskArray[i][2] = t.getTypeLongName();
				taskArray[i][3] = t.getTitle();
			}
			
			return taskArray;
		}
		
		return null;
	}
	
	/**
	 * This method, with the help of the ProductWriter class, writes the Products to a file
	 * specified by the fileName parameter. However, if the singleton is null, there is a Product that
	 * does not have any Tasks, or the products list is empty, an IllegalArgumentException is thrown.
	 * Any I/O issues will also result in an IllegalArgumentException. 
	 * 
	 * @param fileName the name of the file where the data is being saved
	 * @throws IllegalArgumentException if the BacklogManager is null, it has no Products, it has a
	 * Product with no Tasks, or there are any I/O issues.
	 */
	public void saveToFile(String fileName)	{
		if (singleton == null || products.size() == 0)	{
			throw new IllegalArgumentException("Unable to save file.");
		}
		ProductsWriter.writeProductsToFile(fileName, products);
	} //End of method
} //End of class