package edu.ncsu.csc216.product_backlog.model.product;

import java.util.ArrayList;

import edu.ncsu.csc216.product_backlog.model.command.Command;
import edu.ncsu.csc216.product_backlog.model.task.Task;
import edu.ncsu.csc216.product_backlog.model.task.Task.Type;

/**
 * The Product class represents a Product that is being developed and has Tasks to be done.
 * 
 * A Product has a productName, an ArrayList of Tasks called tasks, and a counter to keep track of
 * ids and ensure there are no duplicates.
 * 
 * The class has one constructor that takes in a String, sets the ProductName to that String, sets the
 * counter to 1, and sets the tasks to a new ArrayList.
 * 
 * This class has the standard public getter and public setter for the productName. There is a tasks
 * getter that returns the ArrayList and getTaskById(), which takes in an id and returns the
 * corresponding Task if found in tasks. The setTaskCounter() method is private and it is called to
 * update the counter to the highest id number in tasks plus one. It is used after anything is added
 * to tasks.
 * 
 * The addTask() method takes in either a Task or Task parameters and adds the Task represented to the
 * tasks. The emptyList() method is private and it clears tasks. The executeCommand() method takes in
 * an int and a Command and searches tasks for a Task with an id that matches the int parameter. It
 * then delegates to the Task class/state pattern to change the Task's state. The deleteTaskById()
 * method takes in an int and deletes the Task in tasks with a matching id number, if found.
 * 
 * @author Kesav Kalanidhi
 */
public class Product {
	/** Name of the Product*/
	private String productName;
	/** Running ArrayList of Tasks related to the Product*/
	private ArrayList<Task> tasks;
	/** Counter to keep track of which id to assign to a new Task*/
	private int counter;
	
	/**
	 * Creates a Product object by taking in a String parameter. The productName is set to the
	 * parameter, the counter for ids is set to 1, and a new ArrayList is created for the tasks. The
	 * proposed productName must be valid or an IllegalArgumentException will be thrown.
	 * 
	 * @param productName the name of the new Product
	 * @throws IllegalArgumentException if the new productName is null or empty
	 * 
	 */
	public Product(String productName)	{
		setProductName(productName);
		counter = 1;
		emptyList();
	}

	/**
	 * Returns the name of the Product.
	 * 
	 * @return the productName
	 */
	public String getProductName() {
		return productName;
	}

	/**
	 * Returns the ArrayList of Tasks for the Product.
	 * 
	 * @return the tasks
	 */
	public ArrayList<Task> getTasks() {
		return tasks;
	}

	/**
	 * Sets the product name to the String parameter. An IllegalArgumentException is thrown if the
	 * parameter doesn't contain any text.
	 * 
	 * @param productName the productName to set
	 * @throws IllegalArgumentException if the new productName is null or empty
	 */
	public void setProductName(String productName) {
		if (productName == null || "".equals(productName))	{
			throw new IllegalArgumentException("Invalid product name.");
		}
		this.productName = productName;
	}

	/**
	 * Keeps Task ids in check by going through tasks, finding the largest existing id, and adding 1
	 * to it. The next new Task will go by this id.
	 */
	private void setTaskCounter() {
		int taskMax = 0;
		for (Task task : tasks)	{
			if (task.getTaskId() > taskMax)	{
				taskMax = task.getTaskId();
			}
		}
		this.counter = taskMax + 1;
	}
	
	/**
	 * Clears all Tasks from the tasks for the Product.
	 */
	private void emptyList()	{
		tasks = new ArrayList<Task>();
	}
	
	/**
	 * Adds the Task specified by the Task parameter to the ArrayList of Tasks for the Product. If
	 * the proposed id for the new Task is already taken by another Task in the Product's list of
	 * Tasks, then an IllegalArgumentException is thrown and the new Task is not added. The list
	 * of Tasks for the Product is kept in a sorted order of increasing Task ids.
	 * 
	 * @param newTask the task being added to the list
	 * @throws IllegalArgumentException if the Task's id matches the id of a Task already in tasks
	 */
	public void addTask(Task newTask) throws IllegalArgumentException	{		
		int index = 0;
		
		while (index < tasks.size())	{
			if (newTask.getTaskId() < tasks.get(index).getTaskId())	{
				break;
			}
			else if (tasks.get(index).getTaskId() == newTask.getTaskId())	{
				throw new IllegalArgumentException("Task cannot be added.");
			}
			else	{index++; }
		}
		
		tasks.add(index, newTask);
		setTaskCounter();
	}
	
	/**
	 * Creates and adds a Task specified by the parameters to the ArrayList of Tasks for the Product.
	 * The parameters include a String for the title, a Type for the type, a String for the creator,
	 * and a String for the note. The Task's id is set to the Product's counter. If any of the
	 * parameters are invalid, an IllegalArgumentException is thrown.
	 * 
	 * @param title the title of the new Task
	 * @param type the type of the new Task
	 * @param creator the creator of the new Task
	 * @param note the original note of the new Task
	 * @throws IllegalArgumentException if any of the four parameters are not valid according to their
	 * own guidelines
	 */
	public void addTask(String title, Type type, String creator, String note)	{
		Task newTask = new Task(counter, title, type, creator, note);
		addTask(newTask);
	}
	
	/**
	 * Takes in an int parameter specifying a Task id and searches through tasks for that id. If the
	 * id is found, the Task that had it is returned. If the id is not found, null is returned.
	 * 
	 * @param id the id being searched for in the Product's list of Tasks
	 * @return null
	 */
	public Task getTaskById(int id)	{
		for (Task task : tasks)	{
			if (task.getTaskId() == id)	{return task; }
		}
		
		return null;
	}
	
	/**
	 * Takes in an int parameter specifying a Task id and searches the Product's list of Tasks for
	 * that id. If the id is found, the Task that had it is deleted from the list. Otherwise, no
	 * changes are made to tasks.
	 * 
	 * @param id the id being searched for in tasks
	 */
	public void deleteTaskById(int id)	{
		Task removal = getTaskById(id);
		if (removal != null)	{
			tasks.remove(removal);
		} //End of if statement
	} //End of method
	
	/**
	 * Takes in an int parameter specifying a Task id and searches the Product's list of Tasks for
	 * that id. If the id is found, the Task that had it is updated due to the other parameter,
	 * a Command. Otherwise, no changes are made.
	 * 
	 * @param id the id being searched for in the Product's list of Tasks
	 * @param c the Command that will be executed on the Task if a Task with the id is found
	 */
	public void executeCommand(int id, Command c)	{
		Task executingTask = getTaskById(id);
		if (executingTask != null)	{executingTask.update(c); }
	} //End of method
} //End of class