import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.LinkedList;
import java.util.Scanner;
import java.io.PrintWriter;
import java.util.Date;
import java.text.SimpleDateFormat;

/**
 * The Class FileHandler.
 */
public class FileHandler {
	
	
	/**
	 * writes the workOrder arraylist to a csv file
	 *
	 * @param workOrderFileName the file name for the new csv file
	 */
	public static void writeData(String workOrderFileName)
	{
		System.out.println("Writing Work Order Data to File");
		logger("Writing Work Order Data to File");
		
		try {
			PrintWriter out = new PrintWriter(new FileWriter(workOrderFileName));
			
			//print header
			out.println("customer_id,customer_first_name,customer_last_name,ticket_id,ticket_createdAt,workorder_createdAt,employee_id,employee_first_name,employee_last_name,clocked_in,certification");
			
			//this loop prints every work order to a csv file
			for(int i=0;i<Project3.workOrderList.size();i++)
			{
				out.println(Project3.workOrderList.get(i).getFileData());
				logger(Project3.workOrderList.get(i).getFileData());
			}

			//always close streams
			out.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		System.out.println("Work Orders created. Program Exiting");
		logger("Work Orders created. Program Exiting");
	}
	
	/**
	 * Reads employee data from a csv file.
	 *
	 * @param employeeFileName the employee file name
	 */
	public static void readEmployeeData(String employeeFileName)
	{
		System.out.println("Loading Employee Data");
		logger("Loading Employee Data");
		
		try 
		{
			Scanner scanFile = new Scanner(new File(employeeFileName));
			String delimitedLine[];
			String line = "";
			//ignore header of employee file
			scanFile.nextLine();
			
			while(scanFile.hasNextLine())
			{
				//each line is split on its commas and then each piece can be individually ordered in the object
				line = scanFile.nextLine();
				delimitedLine = line.split(",");
				
				//we determine whether an employee is tier1 or 2 by checking 8th delimited section here because in the original employee file it just tells us what kind of employee they are
				if(delimitedLine[8].equals("tier2"))
				{
					//when the type of employee is identified the correct object can be created and subsequently loaded with all the data in the right order
					Tier2Employee tier2Employee =  new Tier2Employee(delimitedLine[1], delimitedLine[2], delimitedLine[4], delimitedLine[5], delimitedLine[3], delimitedLine[0], delimitedLine[6], delimitedLine[7], delimitedLine[9]);
					Project3.employeeList.add(tier2Employee);
				}
				else
				{
					Employee employee =  new Employee(delimitedLine[1], delimitedLine[2], delimitedLine[4], delimitedLine[5], delimitedLine[3], delimitedLine[0], delimitedLine[6], delimitedLine[7]);
					Project3.employeeList.add(employee);
				}

			}
		}catch(Exception e)
		{
			System.out.println("File not found");
		}
	}
	
	/**
	 * Read ticket data from a csv file and loads it into objects 
	 *
	 * @param ticketFileName the ticket file name
	 * @return the linked list of ticket objects
	 */
	public static LinkedList<Ticket> readTicketData(String ticketFileName)
	{
		LinkedList<Ticket> tickets = new LinkedList<Ticket>();
		System.out.println("Loading Ticket Data");
		logger("Loading Ticket Data");
		
		try 
		{
			Scanner scanFile = new Scanner(new File(ticketFileName));
			String delimitedLine[];
			String line = "";
			scanFile.nextLine();
			
			while(scanFile.hasNextLine())
			{
				//each line is split on its commas and then each piece can be individually added to the proper array
				line = scanFile.nextLine();
				delimitedLine = line.split(",");

					//first a customer object is created, then a ticket object is created using that customer object
					Customer customer =  new Customer(delimitedLine[1], delimitedLine[2], delimitedLine[4], delimitedLine[5], delimitedLine[3], delimitedLine[0], delimitedLine[6]);
					Ticket ticket = new Ticket(customer,delimitedLine[8],delimitedLine[7]);
					tickets.add(ticket);
			}
			
		}catch(Exception e)
		{
			System.out.println("File not found");
		}
		
		return tickets;
	}
	
	/**
	 * Logger.
	 *
	 * @param log the string to be recorded in the log
	 */
	private static void logger(String log)
	{
		try {
			PrintWriter out = new PrintWriter(new FileWriter("LogFile.txt",true));
			SimpleDateFormat formatter = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");
			Date date = new Date();
			
			out.printf("Log: %s %s %n",formatter.format(date),log);
			out.close();
		}catch(IOException e)
		{
			e.printStackTrace();
			System.out.print("An Error occured while creating your file");
		}
	}
}
