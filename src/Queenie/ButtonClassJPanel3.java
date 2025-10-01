package Queenie;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

//GUI 3 ******************
//Använd föregående kod och lägg till ytterligare en knapp, när man klickar på den första knappen ska texten ändras på den nya knappen.

// Simple window with three buttons and a text field using Swing
public class ButtonClassJPanel3 implements ActionListener {

    // This is the main method, where the program starts.
    public static void main(String[] args) {
        new ButtonClassJPanel3(); // Create an object of this class to show the window
    }

    private JFrame frame; // The main window
    private JButton button; // The first button
    private JButton button2; // The second button
    private JButton button3; // The third button
    private JPanel panel; // A panel to hold the buttons
    private javax.swing.JTextField textField; // Textfield beside the button

    // Constructor: sets up the window and buttons
    public ButtonClassJPanel3() {
        frame = new JFrame("Button"); // Create the window with a title
        button = new JButton("Button"); // Create the first button
        button2 = new JButton("Button 2"); // Create the second button
        button3 = new JButton("Button 3"); // Create the third button
        panel = new JPanel(); // Create a panel to hold the buttons
        textField = new javax.swing.JTextField(12); // Create the text field with 15 columns
        textField.setHorizontalAlignment(javax.swing.JTextField.CENTER); // Center the text

        createButtonGUI(); // Call the method to set up the GUI
    }

    // This method sets up the window and adds the buttons
    private void createButtonGUI() {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Close the program when window is closed
        frame.setSize(800, 500); // Set the window size
        frame.setLocationRelativeTo(null); // Center the window on the screen
        panel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 5)); // Set layout for the panel
        button.addActionListener(this); // Add an action listener to the first button
        button.setForeground(java.awt.Color.PINK); // Set text color for button 1
        button.setBackground(java.awt.Color.PINK);
        button.setOpaque(true);
        button.setContentAreaFilled(true);
        frame.add(panel, BorderLayout.CENTER); // Add the panel to the window
        panel.add(button); // Add the first button to the panel
        panel.add(textField); // Lägg till textfältet bredvid knappen GUI 2
        panel.add(button2); // Add the second button to the panel
        panel.add(button3);
        button3.setForeground(java.awt.Color.PINK); // Set text color for button 3

        // Set color and action for button 2
        button2.setForeground(java.awt.Color.PINK);
        button2.setBackground(java.awt.Color.PINK);
        button2.setOpaque(true);
        button2.setContentAreaFilled(true);
        button2.addActionListener(event -> button2.setText("Clicked 2"));

        // Set color and action for button 3
        button3.setBackground(java.awt.Color.PINK);
        button3.setOpaque(true);
        button3.setContentAreaFilled(true);
        button3.addActionListener(event -> {
            button3.setText("I DID IT!");
            textField.setBackground(java.awt.Color.WHITE); // Change text field background
        });
        frame.setVisible(true); // Show the window
    }

    // This method is called when the first button is clicked
    public void actionPerformed(ActionEvent e) {
        button.setText("Clicked");
        textField.setText("Hello World!");
        textField.setBackground(java.awt.Color.PINK);
        textField.setForeground(java.awt.Color.RED);
        button.setBackground(java.awt.Color.PINK);
        button.setOpaque(true);
        button.setContentAreaFilled(true);
    }
}
