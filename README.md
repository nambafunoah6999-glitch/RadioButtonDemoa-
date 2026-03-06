RadioButtonDemo Application Documentation

 Table of Contents
1. Overview
2. Features
3. Requirements
4. Installation
5. How to Use
6. Code Explanation
7. Troubleshooting
8. Sample Output

Overview

The RadioButtonDemo is a simple Java Swing application that demonstrates the use of radio buttons. It allows users to select their favorite pet from five options (Bird, Cat, Dog, Rabbit, Pig) and displays the selection both on the screen and in a pop-up message box.

This application is perfect for beginners learning:

· Java Swing components
· Event handling with ActionListener
· Basic GUI layout management

---

Features

✓ Five radio buttons for pet selection
✓ Radio button grouping (only one can be selected at a time)
✓ Real-time display of current selection
✓ Pop-up message box confirming your choice
✓ Simple and clean user interface
✓ Beginner-friendly code structure

---

Requirements

· Java Development Kit (JDK) 8 or higher
· Any Java IDE (NetBeans, Eclipse, IntelliJ) OR
· Text editor and Command Prompt/Terminal

---

Installation

Method 1: Using Command Prompt/Terminal

1. Save the code as RadioButtonDemo.java
2. Open Command Prompt/Terminal
3. Navigate to the folder containing your file
4. Compile the program:
   
   javac RadioButtonDemo.java
   
5. Run the program:
   
   java RadioButtonDemo
   

Method 2: Using NetBeans IDE

1. Open NetBeans
2. Create New Project → Java → Java Application
3. Name your project (e.g., RadioButtonDemo)
4. Replace the automatically generated code with the provided code
5. Click Run (green play button)

How to Use

1. Launch the application
2. A window titled "My Pet Selector" will appear
3. Click on any radio button to select a pet:
   · Bird
   · Cat
   · Dog
   · Rabbit
   · Pig
4. Watch as the label updates to show your selection
5. See a pop-up message box confirming your choice
6. Close the window when finished



Code Explanation

Import Statements

java
import javax.swing.*;     // For GUI components
import java.awt.*;        // For layout managers
import java.awt.event.*;  // For event handling


Class Declaration

java
public class RadioButtonDemo extends JFrame implements ActionListener


· extends JFrame - makes our window a frame
· implements ActionListener - allows us to handle button clicks

Variables Declaration

java
JRadioButton birdButton, catButton, dogButton, rabbitButton, pigButton;
ButtonGroup buttonGroup;
JLabel messageLabel;


Constructor - public RadioButtonDemo()

Sets up the window:

java
setTitle("My Pet Selector");
setSize(350, 300);
setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
setLayout(new FlowLayout());


Creates the radio buttons:

java
birdButton = new JRadioButton("Bird");
catButton = new JRadioButton("Cat");
// ... etc


Adds listeners to detect clicks:

java
birdButton.addActionListener(this);
catButton.addActionListener(this);
// ... etc


Groups buttons (so only one can be selected):

java
buttonGroup = new ButtonGroup();
buttonGroup.add(birdButton);
buttonGroup.add(catButton);
// ... etc


Creates panel with border:

java
JPanel panel1 = new JPanel();
panel1.setLayout(new GridLayout(5, 1));
panel1.setBorder(BorderFactory.createTitledBorder("Pick a pet please"));


Creates label to show selection:

java
messageLabel = new JLabel("No pet selected yet");


Event Handler - public void actionPerformed(ActionEvent e)

This method runs automatically when any radio button is clicked:

java
public void actionPerformed(ActionEvent e) {
    String pet = "";
    
    // Check which button was clicked
    if (e.getSource() == birdButton) {
        pet = "a Bird";
    } else if (e.getSource() == catButton) {
        pet = "a Cat";
    }
    // ... etc
    
    // Update the label
    messageLabel.setText("You picked: " + pet);
    
    // Show pop-up message
    JOptionPane.showMessageDialog(this, "Wow! You like " + pet + "!");
}


Main Method - public static void main(String[] args)

java
public static void main(String[] args) {
    new RadioButtonDemo();  // Creates and shows the application
}

If you encounter any issues:
1. Check that Java is properly installed: java -version
2. Verify your file name matches the class name
3. Make sure there are no compilation errors
4. Try copying the code exactly as provided
