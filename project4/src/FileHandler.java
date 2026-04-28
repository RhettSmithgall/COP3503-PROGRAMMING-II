import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * The Class FileHandler.
 */
public class FileHandler{

	
	/** the string containing all the information from the form */ private String surveyFile;
	/** FileWriter */ private FileWriter file;
	/** PrintWriter */ private PrintWriter out;
	
	
	/**
	 * Instantiates a new file handler.
	 */
	public FileHandler()
	{
		//this does 2 important things
		//first it creates or clears survey_results.csv, 
		//second, it prints header
		try {
			out = new PrintWriter(file = new FileWriter("survey_results.csv"));
			out.printf("DateTime,FirstName,LastName,PhoneNumber,Email,Sex,Water,Meals,Wheat,Sugar,Dairy,Miles,Weight%n");
			out.close();
		} catch (IOException e) {
			System.out.println("There was a problem creating your file :(");
		}
	}
	
	/**
	 * Write results.
	 *
	 * @param surveyData the survey data
	 */
	public void writeResults(String surveyData)
	{
		try {
			//new filewriter created to append instead of overwrite
			out = new PrintWriter(file = new FileWriter("survey_results.csv",true));
			//this gets and formats the current date and time
			SimpleDateFormat formatter = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");
			Date date = new Date();
			
			//takes all the information from the form and prints it to survey_results.csv along with the current date and time
			out.printf("%s: %s%n",formatter.format(date),surveyData);
			
			//always close your streams!
			out.close();
		} catch (IOException e) {
			System.out.println("There was a problem creating your file :(");
		}
	}

	/**
	 * Gets the out.
	 *
	 * @return the out
	 */
	public PrintWriter getOut() {
		return out;
	}

	/**
	 * Sets the out.
	 *
	 * @param out the new out
	 */
	public void setOut(PrintWriter out) {
		this.out = out;
	}

	/**
	 * Gets the file.
	 *
	 * @return the file
	 */
	public FileWriter getFile() {
		return file;
	}

	/**
	 * Sets the file.
	 *
	 * @param file the file
	 * @return the file writer
	 */
	public FileWriter setFile(FileWriter file) {
		this.file = file;
		return file;
	}

	/**
	 * Gets the survey file.
	 *
	 * @return the survey file
	 */
	public String getSurveyFile() {
		return surveyFile;
	}

	/**
	 * Sets the survey file.
	 *
	 * @param surveyFile the new survey file
	 */
	public void setSurveyFile(String surveyFile) {
		this.surveyFile = surveyFile;
	}
	
	
}

