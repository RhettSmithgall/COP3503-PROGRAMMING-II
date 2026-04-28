/*
* Author: RHETT ALAN SMITHGALL
* Course: COP3503
* Project #: 3
* Title : Project 3 objects and classes
* Due Date: 7/13/2023
*
* reads data from 3 csv files into another csv file after a few small changes
*/

import java.util.LinkedList;
import java.util.Queue;
import java.util.ArrayList;
import java.util.Date;
import java.text.SimpleDateFormat;  

/**
 * The Class Project3.
 */
public class Project3 {
	
	/** The employee file name. */ public String employeeFileName;
	/** The tier 1 ticket file name. */ public String tier1TicketFileName;
	/** The tier 2 ticket file name. */ public String tier2TicketFileName;
	/** The work order file name. */ public String workOrderFileName;
	/** The employee list. */ public static ArrayList<Employee> employeeList = new ArrayList<Employee>();
	/** The work order list. */ public static ArrayList<WorkOrder> workOrderList = new ArrayList<WorkOrder>();
	/** The tier 1 ticket list. */ public static Queue<Ticket> tier1TicketList = new LinkedList<Ticket>();
	/** The tier 2 ticket list. */ public static Queue<Ticket> tier2TicketList = new LinkedList<Ticket>();

	/**
	 * The main method.
	 * @param args command line arguments
	 */
	public static void main(String[] args) {
		//welcomes user
		System.out.printf("Project 3 - Work Order Generator %n %n");
		
		//read employees into the employeeList arraylist
		FileHandler.readEmployeeData("employee_data.csv");
		
		//read the two ticket files into the 2 ticket queues
		tier1TicketList.addAll(FileHandler.readTicketData("tier1_ticket_data.csv"));
		tier2TicketList.addAll(FileHandler.readTicketData("tier2_ticket_data.csv"));
		
		//combine files into createWorkOrder, load work orders into workOrder array
		createWorkOrders();
		
		//send work orders to filehandler to be printed into a csv file
		FileHandler.writeData("workorder_data.csv");
		
		//say goodbye to the user
		goodbyeUser();
	}
	
	/**
	 * says goodbye to the user, displays autograph
	 */
	public static void goodbyeUser()
	{
		System.out.println("author:");
		System.out.printf("%n"
				+ "    ____  __         __  __     _____           _ __  __                ____      %n"
				+ "   / __ \\/ /_  ___  / /_/ /_   / ___/____ ___  (_) /_/ /_  ____ _____ _/ / /     %n"
				+ "  / /_/ / __ \\/ _ \\/ __/ __/   \\__ \\/ __ `__ \\/ / __/ __ \\/ __ `/ __ `/ / / %n"
				+ " / _, _/ / / /  __/ /_/ /_    ___/ / / / / / / / /_/ / / / /_/ / /_/ / / /        %n"
				+ "/_/ |_/_/ /_/\\___/\\__/\\__/   /____/_/ /_/ /_/_/\\__/_/ /_/\\__, /\\__,_/_/_/   %n"
				+ "                                                        /____/                    %n"
				+ "");
	}
	
	/**
	 * assigns tier2tickets and tier1tickets to employees and loads the combined data into the workOrder arraylist
	 */
	public static void createWorkOrders()
	{
		System.out.println("Creating Work Orders");
		int i = 0;
	    SimpleDateFormat formatter = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");  
	    Date date = new Date();  
	    
	    //this loop will go through the tier2 tickets and 1 by 1 assign them to tier 1 employees
	    //when a viable employee is found the ticket is assigned and removed until there are no more tier 1 tickets
		while(!tier2TicketList.isEmpty())
		{
			//we check to see whether an employee is tier1 or tier2 by checking (first letter of) the object name, tier1 employees are just employee objects
			//but tier2 employees are called tier2employees
			if(employeeList.get(i).toString().charAt(0)=='T')
			{
				WorkOrder workOrder = new WorkOrder(employeeList.get(i),tier2TicketList.peek(),formatter.format(date));
				workOrderList.add(workOrder);
				tier2TicketList.remove();
				i++;
			}
			else
			{
				i++;
			}
			
			if(i>=employeeList.size())
			{
				i = 0;
			}
		}
		
		//same as the previous loop but with tier 1 tickets instead
		while(!tier1TicketList.isEmpty())
		{

			
			if(employeeList.get(i).toString().charAt(0)=='E')
			{
				WorkOrder workOrder = new WorkOrder(employeeList.get(i),tier1TicketList.peek(),formatter.format(date));
				workOrderList.add(workOrder);
				tier1TicketList.remove();
				i++;
			}
			else
			{
				i++;
			}
			
			if(i>=employeeList.size())
			{
				i = 0;
			}
		}
	}

}
