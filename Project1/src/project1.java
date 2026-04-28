import java.util.Scanner;

public class project1 {
	
	//allows for a pause at some points of the program without having to import scanner everwhere
	public static void pressAnyKeytoContinue()
	{
		Scanner in = new Scanner(System.in);
		System.out.println("Press [Enter] to continue...");
		in.nextLine();
		in.close();
	}
	
	//Welcomes user
	public static void welcomeUser()
	{
		System.out.println("Welcome to Word list statistics Program!!!");
	}
	
	//Enter New Word List
	public static String[] enterNewWordList()
	{
		//initialize scanner
		Scanner in = new Scanner(System.in);
		
		//Initialize while loop flag
		boolean wordListVerify = false;
		
		//setup a few user input variables
		//userConfirm is used to verify that the user input all the numbers they wanted
		String userConfirm;
		//this array holds all the words after some light processing 
		String[] wordList;
		//this variable holds the entire line the user enters as a string
		String userEntryWordLine;
		
		//this loop allows the user to enter the list again if they entered it wrong the first time
		do
		{
			//prompt user for word list
			System.out.println("please enter your list of words");
			
			//sort user input into separate words 
			userEntryWordLine = in.nextLine();
			
			//the raw string entry is unusable, so the string is split based on spaces into individual words
			wordList = userEntryWordLine.split(" ",-1);
			
			//print the word list so the user can see and verify their entry
			System.out.print("You entered:");
			for(int i=0;i<wordList.length;i++)
			{
				System.out.print(wordList[i] + " ");
			}
			System.out.println();
			System.out.println("is this correct? (y/n)");
			
			//collect input from the user
			userConfirm = in.nextLine();
			
			//if y for yes the loop exits, if no the user has to enter words again
			if(userConfirm.charAt(0) == 'y')
			{
				wordListVerify = true;
			}
		}while(wordListVerify == false);
		
		return wordList;
	}
	
	//case 1:  Display Word List Ordered A-Z
	public static void wordsAZ(String[] wordlist)
	{
		//initialize testing variables
		//these 2 variables hold the word we're comparing to the rest of the array
		String testString;
		//int testIndex holds the place of the testing variable for later
		int testIndex = 0;
		
		
		//this loop functions by grabbing the first word in the array and then testing it verses ever other item
		//if the loop finds something larger than test then it is made the new test variable and the comparing continues from there
		// at the end of each loop the starting test variable and the newer larger test variable (if one could be found) swap places in the array
		
		System.out.println("words listed in order from A to Z:");
		for(int i=0;i<wordlist.length;i++)
		{
			//select a value to test
			testString = wordlist[i];
			testIndex = i;
			
			//this loop will skip all the completed entries as they are sorted
			for(int j=i;j<wordlist.length;j++)
			{
				//one by one compare it to all other values in the array
				if(testString.toLowerCase().charAt(0) > wordlist[j].toLowerCase().charAt(0))
				{
					//if a larger value is found, test with that one instead
					testString = wordlist[j];
					testIndex = j;
				}
			}
			
			//replace the original word with our newest largest found word
			wordlist[testIndex] = wordlist[i];
			//replace the empty spot left from moving new word with old word
			wordlist[i] = testString;	
		}
		
		//then simply print the array
		for(int i=0;i<wordlist.length;i++)
		{
			System.out.print(wordlist[i] + " ");
		}
		System.out.println();
		
		pressAnyKeytoContinue();
	}
				
	//case 2: Display Length of each Word in the List
	public static void wordsLength(String[] wordlist)
	{
		//then simply print the array
		for(int i=0;i<wordlist.length;i++)
		{
			System.out.println(wordlist[i] + " length is " + wordlist[i].length());
		}
		System.out.println();
		
		pressAnyKeytoContinue();
	}//end wordsLength method
	
	//case 3 Display Word List Statistics
	public static void wordsStats(String[] wordlist)
	{
		String testWord;
		int mostMatching = 0;
		double charCount = 0;
		int nounCount = 0;
		int matchingWord = 0;
		String mostFrequentWord = "No word appears more than once :(";
		
		
		System.out.println("words statistics:");
		
		//minimum word length
		testWord = wordlist[0];
		for(int j=0;j<wordlist.length;j++)
		{
			//one by one compare it to all other values in the array
			if(testWord.length() > wordlist[j].length())
			{
				//if a larger value is found, test with that one instead
				testWord = wordlist[j];
			}
		}
		System.out.println("Min word length:" + testWord.length());
		
		//maximum word length
		testWord = wordlist[0];
		for(int j=0;j<wordlist.length;j++)
		{
			//one by one compare it to all other values in the array
			if(testWord.length() < wordlist[j].length())
			{
				//if a larger value is found, test with that one instead
				testWord = wordlist[j];
			}
		}
		System.out.println("Max word length:" + testWord.length());
		
		//total number of characters
		for(int j=0;j<wordlist.length;j++)
		{
			charCount += wordlist[j].length();
		}
		System.out.printf("Total number of Characters:%.0f%n",charCount);
		
		//number of nouns
		for(int j=0;j<wordlist.length;j++)
		{
			if(Character.isUpperCase(wordlist[j].charAt(0)))
			{
			nounCount++;
			}
		}
		System.out.println("number of Nouns:" + nounCount);
		
		//averageWords = (charCount/wordlist.length);
		System.out.printf("Average Word Length: %.2f%n",(charCount/wordlist.length));
		
		//most frequent word
		for(int i=0;i<wordlist.length;i++)
		{
			matchingWord = 0;
			testWord = wordlist[i];
			for(int j=0;j<wordlist.length;j++)
			{
				
				if(wordlist[j].equals(testWord))
				{
				matchingWord++;
				}
			}
			if(matchingWord>1)
			{	
				if(matchingWord > mostMatching)
				{
				mostFrequentWord = testWord;
				}
			}
			
		}
		System.out.print("Most Frequent Word:" + mostFrequentWord);
	
		pressAnyKeytoContinue();
	}
	
	//case 4 Count Number of Words with Even/Odd Length
	public static void wordsEvenOdd(String[] wordlist)
	{
		//these 2 strings hold even and odd words respectively as they are sorted

		int even = 0;
		int odd = 0;
		
		//this loop checks whether a word can be divided by 2 without remainder, meaning even, or not, meaning odd
		for(int i=0;i<wordlist.length;i++)
		{
			if((wordlist[i].length()%2) == 0)
			{
				even++;
			}
			else
			{
				odd++;
			}
		}
		
		//print our variables
		System.out.println("Even words:" + even);
		System.out.println("Odd words:" + odd);
		
		pressAnyKeytoContinue();
	}
	
	//case 5 Count Number of Words that have a Prime Length
	public static void wordsPrime(String[] wordlist)
	{
		//initialize counter variables
		int primeNumbers = 0;
		int primeCounter = 0;

		//these loops works by taking the length of a word starting with the first to last
		//in the nested loop that number is then divided by every number from 1 to whatever that number is
		//every time it successfully divides without remainder primeCounter is incremented
		//in a true prime number this will only occur twice, with 1 and with the number itself
		//therefore, if prime counter is more than 2 the number will not be prime
		for(int i=0;i<wordlist.length;i++)
		{
			//reset primeCounter before each loop
			primeCounter = 0;
			for(int j=1;j<=wordlist[i].length();j++)
			{
				if((wordlist[i].length()%j)==0)
				{
					primeCounter++;
				}
			}
			//if a number is divisible twice it is prime, otherwise it isn't
			if(primeCounter==2)
			{
				//primeNumbers keeps track of how many prime numbers have been found
				primeNumbers++;
			}
		}
		
		//simply prints the number
		System.out.println("words with a prime length:" + primeNumbers);
		
		pressAnyKeytoContinue();
	}

	public static void main(String[] args) {
		//initialize scanner
		Scanner in = new Scanner(System.in);
		
		//display welcome message
		welcomeUser();
		
		//initialize main menu loop variable
		boolean menuDone = true;
		
		int userInputMenuSelection;
		
		//prompt user for word list
		String wordList[] = enterNewWordList();
		

		
		//begin main menu loop
		do
		{
			//main menu display
			System.out.println();
			System.out.println("|---------------------------------------------------|");
			System.out.println("| Main Menu                                         |");
			System.out.println("|---------------------------------------------------|");
			System.out.println("|[1] Display Word List Ordered A-Z                  |");
			System.out.println("|[2] Display Length of each Word in the List        |");
			System.out.println("|[3] Display Word List Statistics                   |");
			System.out.println("|[4] Count Number of Words with Even/Odd Length     |");
			System.out.println("|[5] Count Number of Words that have a Prime Length |");
			System.out.println("|[6] Enter New Word List                            |");
			System.out.println("|[7] Quit Program                                   |");
			System.out.println("|---------------------------------------------------|");
			
			userInputMenuSelection = in.nextInt();
			
			//begin switch statement
			switch(userInputMenuSelection)
			{
			case 1: 
				wordsAZ(wordList);
				break;
			case 2: 
				wordsLength(wordList);
				break;
			case 3: 
				wordsStats(wordList);
				break;
			case 4: 
				wordsEvenOdd(wordList);
				break; 
			case 5: 
				wordsPrime(wordList);
				break;
			case 6: 
				wordList = enterNewWordList();
				break;
			case 7: 
				//main menu escape flag
				menuDone = false;
				break;
			default: 
				System.out.println("Error: invalid selection");
			}//end switch statement
			
		}while(menuDone == true);
		//end while loop
		
		in.close();
		
		//goodbye user
		System.out.println("Thank you for using word statistic program!");
		System.out.println();
		//Autograph
		System.out.println("Coded by:");
		System.out.printf("  _____  _          _   _      _____           _ _   _                 _ _ \r\n"
				+ " |  __ \\| |        | | | |    / ____|         (_) | | |               | | |\r\n"
				+ " | |__) | |__   ___| |_| |_  | (___  _ __ ___  _| |_| |__   __ _  __ _| | |\r\n"
				+ " |  _  /| '_ \\ / _ \\ __| __|  \\___ \\| '_ ` _ \\| | __| '_ \\ / _` |/ _` | | |\r\n"
				+ " | | \\ \\| | | |  __/ |_| |_   ____) | | | | | | | |_| | | | (_| | (_| | | |\r\n"
				+ " |_|  \\_\\_| |_|\\___|\\__|\\__| |_____/|_| |_| |_|_|\\__|_| |_|\\__, |\\__,_|_|_|\r\n"
				+ "                                                            __/ |          \r\n"
				+ "                                                           |___/           ");
	}//end main
}//end program