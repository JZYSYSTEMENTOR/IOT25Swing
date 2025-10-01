package Queenie;


import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

//GUI 1**********
//Lägg till en till knapp som du lägger till en ActionListener till, när man klickar på knappen så ska texten ändras på knappen.

// This class creates a simple window with two buttons using Swing
public class ButtonClassJPanel1 implements ActionListener {

    // This is the main method. The program starts here.
    public static void main(String[] args) {
        new ButtonClassJPanel1(); // Create an object of this class to show the window *****
    }

    private JFrame frame; // The main window
    private JButton button; // The first button
    private JButton button2; // The second button ***********************
    private JPanel panel; // A panel to hold the buttons

    // Constructor: sets up the window and buttons
    public ButtonClassJPanel1() {
        frame = new JFrame("Button"); // Create the window with a title
        button = new JButton("Button"); // Create the first button
        button2 = new JButton("Button 2"); // *********************** Create the second button
        panel = new JPanel(); // Create a panel to hold the buttons

        createButtonGUI(); // Call the method to set up the GUI
    }

    // This method sets up the window and adds the buttons
    private void createButtonGUI() {

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Close the program when window is closed
        frame.setSize(800, 500); // Set the window size
        frame.setLocationRelativeTo(null); // Center the window on the screen
        panel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 5)); // Set layout for the panel
        button.addActionListener(this); // Add an action listener to the first button
        frame.add(panel, BorderLayout.CENTER); // Add the panel to the window
        panel.add(button); // Add the first button to the panel
        panel.add(button2); // Add the second button to the panel ***********************
        button2.addActionListener(this);
        frame.setVisible(true); // Show the window
    }

    // This method is called when the first button is clicked
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();
        if (source == button) {
            button.setText("♥♥♥♥♥♥"); // Change the text of the first button
        } else if (source == button2) {
            button2.setText("I DID IT");
    }
}
}
