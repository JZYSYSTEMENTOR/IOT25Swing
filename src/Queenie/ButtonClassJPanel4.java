package Queenie;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

//GUI 4 *****************
//Byt namn på de två knapparna du skapat, skriv in två nya valfria nummer.
//När du klickar på en av knapparna nu så ska det i textrutan dyka upp vilket av dessa två nummer som är högst.

// This class creates a simple window with two buttons using Swing
public class ButtonClassJPanel4 implements ActionListener {
    // Två valfria nummer för de två första knapparna
    private final int number1 = 88;
    private final int number2 = 44;

    // This is the main method.
    public static void main(String[] args) {
        new ButtonClassJPanel4(); // Create an object of this class to show the window *****
    }

    private JFrame frame; // The main window
    private JButton button; // The first button
    private JButton button2; // The second button ***********************
    private JButton button3; // The third button ***********************
    private JPanel panel; // A panel to hold the buttons
    private javax.swing.JTextField textField;

    // Constructor: sets up the window and buttons
    public ButtonClassJPanel4() {
        frame = new JFrame("Button"); // Create the window with a title
    button = new JButton("Number 1"); // Bytt namn på första knappen
    button2 = new JButton("Number 2"); // Bytt namn på andra knappen
        button3 = new JButton("Compare"); // ************************* Create the third button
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
            textField.setText("♥♥♥♥♥♥♥♥♥♥♥♥");
            textField.setForeground(java.awt.Color.RED);
           button.setText(Integer.toString(number1));
            button.setForeground(java.awt.Color.RED);
        } else if (source == button2) {
            button2.setText(Integer.toString(number2));

            textField.setText("♥♥♥♥♥♥♥♥♥♥♥♥");
            textField.setForeground(java.awt.Color.RED);
            button2.setForeground(java.awt.Color.RED);
        } else if (source == button3) {
            button3.setText("♥♥♥♥♥♥");
            button3.setForeground(java.awt.Color.RED);
            int max = Math.max(number1, number2);
            textField.setText( "The larger number is " + Integer.toString(max));
            textField.setForeground(java.awt.Color.RED);
            textField.setBackground(java.awt.Color.PINK);
        }
    }
}