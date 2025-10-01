package Queenie;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

//GUI 3 ***********
//Använd föregående kod och lägg till ytterligare en knapp, när man klickar på den första knappen ska texten ändras på den nya knappen.


// This class creates a simple window with two buttons using Swing
public class ButtonClassJPanel03 implements ActionListener {

    // This is the main method.
    public static void main(String[] args) {
        new ButtonClassJPanel03(); // Create an object of this class to show the window *****
    }

    private JFrame frame; // The main window
    private JButton button; // The first button
    private JButton button2; // The second button ***********************
    private JButton button3; // The third button ***********************
    // Removed button4
    private JPanel panel; // A panel to hold the buttons
    private javax.swing.JTextField textField;

    // Constructor: sets up the window and buttons
    public ButtonClassJPanel03() {
        frame = new JFrame("Button"); // Create the window with a title
        button = new JButton("Button"); // Create the first button
        button2 = new JButton("Button 2"); // *********************** Create the second button
        button3 = new JButton("Button 3"); // ************************* Create the third button
    // Removed button4
        panel = new JPanel(); // Create a panel to hold the buttons
        textField = new javax.swing.JTextField(15); // Skapa textfältet med 15 kolumner. *************
        textField.setHorizontalAlignment(javax.swing.JTextField.CENTER); // Centrera texten i rutan ***********


        createButtonGUI(); // Call the method to set up the GUI
    }

    // This method sets up the window and adds the buttons
    private void createButtonGUI() {

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Close the program when window is closed
        frame.setSize(800, 500); // Set the window size
        frame.setLocationRelativeTo(null); // Center the window on the screen
        panel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 5)); // Set layout for the panel
        button.addActionListener(this); // Add an action listener to the first button
        button.setBackground(java.awt.Color.PINK);
        button.setOpaque(true);
        button.setContentAreaFilled(true);
        button2.addActionListener(this);
        button2.setBackground(java.awt.Color.PINK);
        button2.setOpaque(true);
        button2.setContentAreaFilled(true);
        button3.addActionListener(this);
        button3.setBackground(java.awt.Color.PINK);
        button3.setOpaque(true);
        button3.setContentAreaFilled(true);
        textField.setBackground(java.awt.Color.PINK);
        frame.add(panel, BorderLayout.CENTER); // Add the panel to the window
        panel.add(button); // Add the first button to the panel
        panel.add(button2); // Add the second button to the panel ***********************
        panel.add(button3); // ***************************
        panel.add(textField);
        frame.setVisible(true); // Show the window
    }

    // This method is called when the button is clicked
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();
        if (source == button) {
            button.setText("THIS");
            button.setForeground(java.awt.Color.RED);
            textField.setText("Hello World!");
            textField.setForeground(java.awt.Color.RED);
        } else if (source == button2) {
            button2.setText("IS");
            button2.setForeground(java.awt.Color.RED);
            textField.setText("♥♥♥♥♥♥♥♥♥♥");
            textField.setForeground(java.awt.Color.RED);
        } else if (source == button3) {
            button3.setText("FUN!");
            button3.setForeground(java.awt.Color.RED);
            textField.setText("Hello World!");
            textField.setBackground(java.awt.Color.PINK);
           
        
            // --- Sparkle effect: make the text field background flash in different colors --- //copied from youtube tutorial.
            // Create a timer that fires every 80 milliseconds
            javax.swing.Timer sparkleTimer = new javax.swing.Timer(80, null);
            final int[] count = {0}; // Counter to track the number of color changes
            // Array of colors to cycle through for the sparkle effect
            java.awt.Color[] sparkleColors = new java.awt.Color[] {
                java.awt.Color.YELLOW, java.awt.Color.WHITE, java.awt.Color.PINK, java.awt.Color.ORANGE, java.awt.Color.CYAN
            };
            // Add an ActionListener to the timer to change the background color
            sparkleTimer.addActionListener(event -> { 
                textField.setBackground(sparkleColors[count[0] % sparkleColors.length]); // Change color
                count[0]++;
                // After 30 color changes,the timer stop and reset to original color
                if (count[0] > 30) {
                    sparkleTimer.stop();
                    textField.setBackground(java.awt.Color.PINK); // Reset to original
                }
            });
            sparkleTimer.start(); // Start the sparkle effect
        }
    }
}
