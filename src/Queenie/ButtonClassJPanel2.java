package Queenie;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

//GUI 2*************
//Lägg till ett textfält bredvid din knapp (tips, JTextField), 
//när man klickar på knappen du skapade i övning 1 så ska textfältet uppdateras med texten “Hello World!”.


// This class creates a simple window with two buttons using Swing
public class ButtonClassJPanel2 implements ActionListener {

    // This is the main method. The program starts here.
    public static void main(String[] args) {
        new ButtonClassJPanel2(); // Create an object of this class to show the window
    }

    private JFrame frame;      // The main window
    private JButton button;    // The first button
    private JButton button2;   // The second button
    private JPanel panel;      // A panel to hold the buttons
    private javax.swing.JTextField textField; // Textfält bredvid knappen *****************
    
    // Constructor: sets up the window and buttons
    public ButtonClassJPanel2() {
        frame = new JFrame("Button"); // Create the window with a title
        button = new JButton("Button"); // Create the first button
        button2 = new JButton("Button 2"); // Create the second button
        panel = new JPanel(); // Create a panel to hold the buttons
        textField = new javax.swing.JTextField(15); // Skapa textfältet med 15 kolumner. *************
        textField.setHorizontalAlignment(javax.swing.JTextField.CENTER); // Centrera texten i rutan ***********

        createButtonGUI(); // Call the method to set up the GUI
    }

    // This method sets up the window and adds the buttons
    private void createButtonGUI () {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Close the program when window is closed
        frame.setSize(800, 500); // Set the window size
        frame.setLocationRelativeTo(null); // Center the window on the screen
        panel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 5)); // Set layout for the panel
        button.addActionListener(this); // Add an action listener to the first button
        frame.add(panel, BorderLayout.CENTER); // Add the panel to the window
        panel.add(button); // Add the first button to the panel
        panel.add(textField); // Lägg till textfältet bredvid knappen *****************
        panel.add(button2); // Add the second button to the panel
        // Add an action listener to the second button using a lambda expression
        button2.addActionListener( event -> button2.setText("Clicked 2")); // The 'e' here wasn't used so I used '_' instead.
        frame.setVisible(true); // Show the window
    }

    // This method is called when the first button is clicked
    public void actionPerformed(ActionEvent e) {
        button.setText("Clicked"); // Change the text of the first button
        textField.setText("Hello World!"); // Uppdatera textfältet **************
    }
}

