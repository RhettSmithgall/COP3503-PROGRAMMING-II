import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.GridBagConstraints;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JRadioButton;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.JSpinner;
import javax.swing.JSlider;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;

// TODO: Auto-generated Javadoc
/**
 * The Class CustomJFrame.
 */
public class CustomJFrame extends JFrame{

	//this is unnessasary but eclipse gives me an error when i dont have it
	/** serialVersionUID. */ private static final long serialVersionUID = 1L;
	
	/** text */ private JLabel personalInformation = new JLabel("Personal information");
	/** text */ private JLabel lastName = new JLabel("last Name:");
	/** text */ private JLabel email = new JLabel("Email:");
	/** text */ private JLabel sex = new JLabel("Sex:");
	/** text */ private JLabel phoneNumber = new JLabel("Phone Number:");
	/** text */ private JLabel firstName = new JLabel("First Name:");
	/** text */ private JLabel dietaryQuestions = new JLabel("Dietary Questions");
	/** text */ private JLabel cupsOfWater = new JLabel("How many cups of water on average do you drink a day?");
	/** text */  private JLabel howManyMeals = new JLabel("How many meals on average do you eat in a day?");
	/** text */ private JLabel doAnyofThese = new JLabel("Do any of these meals regularly contain:");
	/** text */ private JLabel howManyMiles = new JLabel("On average how many miles do you walk in a day?");
	/** text array */ private String[] milesList = {"Less than 1 mile","More than 1 mile but less than 2 miles","More than 2 miles but less than 3 miles","More than 3 miles"};
	/** text */ private JLabel howWeigh = new JLabel("How much do you weigh?");
	/** The first name text field */ private JTextField firstNameText = new JTextField();
	/** The last name text field */ private JTextField lastNameText = new JTextField();
	/** The phone number text field */ private JTextField phoneNumberText = new JTextField();
	/** The email text field */ private JTextField emailText = new JTextField();
	/** male radio button */ private JRadioButton male = new JRadioButton("Male");
	/** female radio button */ private JRadioButton female = new JRadioButton("Female");
	/** prefer not radio button */ private JRadioButton perferNot = new JRadioButton("Perfer not to say");
	/** The sex radio button group containing male,female, and perfer not */ private ButtonGroup sexRadio = new ButtonGroup();
	/** cup number spinner */ private SpinnerNumberModel cupNumber = new SpinnerNumberModel(15,0,50,1);
	/** meal slider */ private JSlider mealSlider = new JSlider(0,0,10,3);
	/** dairy check box */ private JCheckBox dairy = new JCheckBox("Dairy");
	/** wheat check box */ private JCheckBox wheat = new JCheckBox("Wheat");
	/** sugar check box */ private JCheckBox sugar = new JCheckBox("Sugar");
	/** The miles box. */ private JComboBox<String> milesBox = new JComboBox<String>(milesList);
	/** The weight text field */ private JTextField weightText = new JTextField();
	/** The clear button */ private JButton clear = new JButton("Clear");
	/** The submit button */ private JButton submit = new JButton("Submit");
	/** fileHandler object */ private FileHandler out = new FileHandler();

		/**
		 * Instantiates a new custom J frame.
		 */
		public CustomJFrame() 
		{
			GridBagConstraints layoutManager = new GridBagConstraints();
			setTitle("project 4");
			
			setLayout(new GridBagLayout());
			//this right-aligns the radio buttons for later, and makes the preceding text look sharp
			layoutManager.anchor = GridBagConstraints.WEST;
			layoutManager.insets = new Insets(5,5,5,5);
			
			ButtonListener actionListener = new ButtonListener();
			
			//personal information label
			layoutManager.gridx = 0;
			layoutManager.gridy = 0;
			add(personalInformation,layoutManager);
			
			//first name label
			layoutManager.gridx = 0;
			layoutManager.gridy = 1;
			add(firstName,layoutManager);
			 
			//last name label
			layoutManager.gridx = 0;
			layoutManager.gridy = 2;
			add(lastName,layoutManager);
			
			//email label
			layoutManager.gridx = 0;
			layoutManager.gridy = 4;
			add(email,layoutManager);
			
			//sex label
			layoutManager.gridx = 0;
			layoutManager.gridy = 5;
			add(sex,layoutManager);
			
			//phone number label
			layoutManager.gridx = 0;
			layoutManager.gridy = 3;
			add(phoneNumber,layoutManager);
			layoutManager.gridwidth = 2;
			
			//first name text field
			layoutManager.gridx = 1;
			layoutManager.gridy = 1;
			firstNameText.setText("");
			firstNameText.setColumns(10);
			firstNameText.setEditable(true);
			add(firstNameText,layoutManager);
			
			//last name text field
			layoutManager.gridx = 1;
			layoutManager.gridy = 2;
			lastNameText.setText("");
			lastNameText.setColumns(10);
			lastNameText.setEditable(true);
			add(lastNameText,layoutManager);
			
			//phone number text field
			layoutManager.gridx = 1;
			layoutManager.gridy = 3;
			phoneNumberText.setText("");
			phoneNumberText.setColumns(10);
			phoneNumberText.setEditable(true);
			add(phoneNumberText,layoutManager);
			
			//email text field
			layoutManager.gridx = 1;
			layoutManager.gridy = 4;
			emailText.setText("");
			emailText.setColumns(10);
			emailText.setEditable(true);
			add(emailText,layoutManager);
		
			//male radio button
			layoutManager.gridx = 1;
			layoutManager.gridy = 5;
			add(male,layoutManager);
			
			//female radio button
			layoutManager.gridx = 1;
			layoutManager.gridy = 6;
			add(female,layoutManager);
			
			//perfer not to say radio button
			layoutManager.gridx = 1;
			layoutManager.gridy = 7;
			add(perferNot,layoutManager);
			
			//radio button group
			sexRadio.add(male);
			sexRadio.add(female);
			sexRadio.add(perferNot);

			layoutManager.gridwidth = 1;
			
			//dietary questions label
			layoutManager.gridx = 0;
			layoutManager.gridy = 8;
			add(dietaryQuestions,layoutManager);
			
			layoutManager.gridwidth = 3;
			
			//how many cups of water on average do you drink a day label
			layoutManager.gridx = 0;
			layoutManager.gridy = 9;
			add(cupsOfWater,layoutManager);
			
			layoutManager.anchor = GridBagConstraints.CENTER;
			
			//number of cups of water a day spinner
			layoutManager.gridx = 0;
			layoutManager.gridy = 10;
			JSpinner cupSpinner = new JSpinner(cupNumber);
			add(cupSpinner,layoutManager);
			
			//how many meals on average do you eat in a day label
			layoutManager.gridx = 0;
			layoutManager.gridy = 11;
			add(howManyMeals,layoutManager);
			
			//how many meals in a day slider
			layoutManager.gridx = 0;
			layoutManager.gridy = 12;
			mealSlider.setMinorTickSpacing(1);
			mealSlider.setMajorTickSpacing(1);
			mealSlider.setPaintLabels(true);
			mealSlider.setPaintTicks(true);
			add(mealSlider,layoutManager);
			
			//do any of these meals regularly contain: label
			layoutManager.gridx = 0;
			layoutManager.gridy = 13;
			add(doAnyofThese,layoutManager);
			
			layoutManager.gridwidth = 1;
			
			//dairy check box
			layoutManager.gridx = 0;
			layoutManager.gridy = 14;
			add(dairy,layoutManager);
			
			//wheat check box
			layoutManager.gridx = 1;
			layoutManager.gridy = 14;
			add(wheat,layoutManager);
			
			//sugar check box
			layoutManager.gridx = 2;
			layoutManager.gridy = 14;
			add(sugar,layoutManager);
			
			layoutManager.gridwidth = 3;
			
			//on average how many miles do you walk in a day? label
			layoutManager.gridx = 0;
			layoutManager.gridy = 15;
			add(howManyMiles,layoutManager);
			
			//miles combo box
			layoutManager.gridx = 0;
			layoutManager.gridy = 16;
			add(milesBox,layoutManager);
			
			//how much do you weigh label
			layoutManager.gridx = 0;
			layoutManager.gridy = 17;
			add(howWeigh,layoutManager);
			
			//weight text field
			layoutManager.gridx = 0;
			layoutManager.gridy = 18;
			weightText.setText("");
			weightText.setColumns(10);
			weightText.setEditable(true);
			add(weightText,layoutManager);
			
			layoutManager.gridwidth = 1;
			
			//clear button
			layoutManager.gridx = 0;
			layoutManager.gridy = 19;
			clear.addActionListener(actionListener);
			add(clear,layoutManager);
			
			//submit button
			layoutManager.gridx = 2;
			layoutManager.gridy = 19;
			submit.addActionListener(actionListener);
			add(submit,layoutManager);
			
		}
		
		/**
		 * The listener for receiving button events.
		 */
		public class ButtonListener implements ActionListener
		{
			
			/**
			 * Action performed, called when either button (clear/submit) is pressed
			 * @param e the object that created the event
			 */
			@Override
			public void actionPerformed(ActionEvent e) {
				
				if(e.getActionCommand().equals("Submit"))
				{
					String sex = "";
					String weight = null;
					
					//getting the selected option from a radio button group is inelegant
					//so String sex and this small block of logic has been constructed instead
					if(male.isSelected())
						sex = "male";
					else if(female.isSelected())
						sex = "female";
					else if(perferNot.isSelected())
						sex = "perfer not to say";
					else
						sex = null;

					//parseDouble throws an exception if the string recived from weightText if empty (null) or if whatever it gets 
					//cant be turned into a number, in either case, a null value is returned to to the file
					//if it can be turned into a number, then it is, no big deal
					try {
					Double.parseDouble(weightText.getText());
					weight = weightText.getText();
					}
					catch(Exception nullPointer)
					{
						weight = null;
					}

					out.writeResults(firstNameText.getText()+","+lastNameText.getText()+","+ phoneNumberText.getText()+","
									+emailText.getText()+","+sex+","+Integer.parseInt(cupNumber.getValue().toString())+","
									+mealSlider.getValue()+","+dairy.getText()+","+wheat.getText()+","+sugar.getText()+","
									+milesBox.getSelectedItem().toString()+","+weight);
					
					clearForm();
				}
				
				if(e.getActionCommand().equals("Clear"))
				{
					clearForm();
				}
			}
			
			/**
			 * Clear form.
			 * unsurprisingly, it clears the form, resetting all the values to their defaults
			 */
			private void clearForm()
			{
				firstNameText.setText("");
				lastNameText.setText("");
				phoneNumberText.setText("");
				emailText.setText("");
				sexRadio.clearSelection();
				cupNumber.setValue(15);
				mealSlider.setValue(3);
				dairy.setSelected(false);
				wheat.setSelected(false);
				sugar.setSelected(false);
				milesBox.setSelectedIndex(0);
				weightText.setText("");
			}
		}
		



}
