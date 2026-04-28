/*
* Author: RHETT ALAN SMITHGALL
* Course: COP3503
* Project #: 4
* Title : Project 4 GUIs
* Due Date: 7/13/2023
*
* creates a GUI to collect data from the user, this collected data is then stored in a new csv file
*/

import javax.swing.JFrame;

/**
 * The Class Project4.
 */
public class Project4 {

	/**
	 * The main method.
	 * @param args command line arguments
	 */
	public static void main(String[] args) 
	{
		CustomJFrame frame = new CustomJFrame();
		
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.pack();
		frame.setVisible(true);
		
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
}
