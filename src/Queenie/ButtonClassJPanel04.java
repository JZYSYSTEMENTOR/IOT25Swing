package Queenie;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class ButtonClassJPanel04 implements ActionListener {
    private int number1 = 0;
    private int number2 = 0;

    private JFrame frame;
    // Removed button1 and button2
    private JButton compareButton;
    private JPanel panel;
    private javax.swing.JTextField textField;
    private javax.swing.JTextField inputField1;
    private javax.swing.JTextField inputField2;

    public static void main(String[] args) {
        new ButtonClassJPanel04();
    }

    public ButtonClassJPanel04() {
       frame = new JFrame("Compare Numbers");
        compareButton = new JButton("Compare");
        compareButton.setForeground(java.awt.Color.PINK);
        compareButton.setBackground(java.awt.Color.PINK);
        compareButton.setOpaque(true);
        panel = new JPanel();
        textField = new javax.swing.JTextField(15);
        textField.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        inputField1 = new javax.swing.JTextField(5);
        inputField2 = new javax.swing.JTextField(5);
        createButtonGUI();
    }

    private void createButtonGUI() {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 200);
        frame.setLocationRelativeTo(null);
        panel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 5));

        panel.add(new javax.swing.JLabel("Number 1:"));
        panel.add(inputField1);
        panel.add(new javax.swing.JLabel("Number 2:"));
        panel.add(inputField2);

        compareButton.addActionListener(this);
        panel.add(compareButton);

        textField.setBackground(java.awt.Color.PINK);
        panel.add(textField);

        frame.add(panel, BorderLayout.CENTER);
        frame.setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == compareButton) {
            try {
                number1 = Integer.parseInt(inputField1.getText().trim());
                number2 = Integer.parseInt(inputField2.getText().trim());
                if (number1 > number2) {
                    textField.setText(number1 + " is the larger number.");
                } else if (number2 > number1) {
                    textField.setText(number2 + " is the larger number.");
                } else {
                    textField.setText("Both are equal");
                }
            
            } catch (NumberFormatException ex) {
                textField.setText("Enter valid numbers!");
                textField.setBackground(java.awt.Color.RED);
            }
            // --- Sparkle effect: make the text field background flash in different colors --- //got ideas from youtube tutorial and google.
            javax.swing.Timer sparkleTimer = new javax.swing.Timer(80, null); // Create a timer that fires every 80 milliseconds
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

        