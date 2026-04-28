
/**
 * The Class WorkOrder.
 */
public class WorkOrder implements Printable {

	/** The employee. */
	private Employee employee;
	
	/** The ticket. */
	private Ticket ticket;
	
	/** The created at. */
	private String createdAt;
	
	/**
	 * Instantiates a new work order.
	 *
	 * @param employee the employee
	 * @param ticket the ticket
	 * @param createdAt the created at
	 */
	WorkOrder(Employee employee,Ticket ticket,String createdAt)
	{
		this.employee = employee;
		this.ticket = ticket;
		this.createdAt = createdAt;
	}

	/**
	 * Gets the employee.
	 *
	 * @return the employee
	 */
	public Employee getEmployee() {
		return employee;
	}

	/**
	 * Sets the employee.
	 *
	 * @param employee the new employee
	 */
	public void setEmployee(Employee employee) {
		this.employee = employee;
	}

	/**
	 * Gets the ticket.
	 *
	 * @return the ticket
	 */
	public Ticket getTicket() {
		return ticket;
	}

	/**
	 * Sets the ticket.
	 *
	 * @param ticket the new ticket
	 */
	public void setTicket(Ticket ticket) {
		this.ticket = ticket;
	}

	/**
	 * Gets the created at.
	 *
	 * @return the created at
	 */
	public String getCreatedAt() {
		return createdAt;
	}

	/**
	 * Sets the created at.
	 *
	 * @param createdAt the new created at
	 */
	public void setCreatedAt(String createdAt) {
		this.createdAt = createdAt;
	}

	/**
	 * Gets the file data.
	 *
	 * @return the file data
	 */
	@Override
	public String getFileData() {
		//this interface method by calling on getfiledata from other files that themselves call on further getfiledata from further files is able to 
		//collect data from almost every other file in the program
		//the order and commas are important for the final output and have been done with intent
		return ticket.getFileData()+","+createdAt+","+employee.getFileData();
	}
	
}
