
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.NoSuchElementException;
import java.util.ArrayList;

public class Project2
{
	public static ArrayList<String> dates = new ArrayList<String>();
	public static ArrayList<String> times = new ArrayList<String>();
	public static ArrayList<Double> sensor2278 = new ArrayList<Double>();
	public static ArrayList<Double> sensor3276 = new ArrayList<Double>();
	public static ArrayList<Double> sensor4689 = new ArrayList<Double>();
	public static ArrayList<Double> sensor5032 = new ArrayList<Double>();
	public static ArrayList<Double> section1Diff = new ArrayList<Double>();
	public static ArrayList<Double> section2Diff = new ArrayList<Double>();
	public static ArrayList<Double> totalAvg = new ArrayList<Double>();
	
	public static void main(String[] args) 
	{
		System.out.println("Project 2 Data Preprocessing\n");
		
		boolean fileGood = true;
		
		do
		{
			
			fileGood = true;
			
			try {
				System.out.println("Please enter the file you would like to procces:");
				Scanner in = new Scanner(System.in);
				
				String userInputFile = in.nextLine();

				Scanner scanFile = new Scanner(new File(userInputFile));
				
				String formatIndex = scanFile.nextLine();
				System.out.println(formatIndex);
				
				String line;
				String[] delimitedLine;
				
				try {
					while(scanFile.hasNextLine() && fileGood == true)
					{
						line = scanFile.nextLine();
						System.out.print(line);
			
						delimitedLine = line.split(",",0);
						
						dates.add(delimitedLine[0]);
						times.add(delimitedLine[1]);
						try {
						sensor2278.add(Double.parseDouble(delimitedLine[2]));
						sensor3276.add(Double.parseDouble(delimitedLine[3]));
						sensor4689.add(Double.parseDouble(delimitedLine[4]));
						sensor5032.add(Double.parseDouble(delimitedLine[5]));
						}catch(NumberFormatException e)
						{
							e.getMessage();
							line = "";
							fileGood = false;
						}

					}
				}catch(NoSuchElementException e)
				{
					e.getMessage();
					line = "";
					System.out.print("Wrong numbers doofus");
					fileGood = false;
				}
				
				scanFile.close();
				in.close();
			}catch(FileNotFoundException e)
			{
				System.out.println("Invalid file!");
				fileGood = false;
			}//end try/catch

		}while(fileGood == false);
		
			for(int i=0;i<dates.size();i++)
			{
				System.out.printf("%s %s %s %s %s %s %n",dates.get(i),times.get(i),sensor2278.get(i),sensor3276.get(i),sensor4689.get(i),sensor5032.get(i));
			}
			

	}//end main
}//end class
