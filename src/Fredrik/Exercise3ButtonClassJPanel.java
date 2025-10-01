package Fredrik;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class Exercise3ButtonClassJPanel implements ActionListener {

    private JFrame frame;
    private JButton button;
    private JButton button2;
    private JPanel panel;
    private JTextField textField;
    private JButton button3;
    
    public Exercise3ButtonClassJPanel () {
        frame = new JFrame("Button");
        button = new JButton("Button");
        button2 = new JButton("Button 2");
        button3 = new JButton("Button3");
        textField = new JTextField(8);
        panel = new JPanel();

        createButtonGUI();
    }

    private void createButtonGUI () {
        
        
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 500);
        frame.setLocationRelativeTo(null);

        panel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 5));

        button.addActionListener(this);
        button2.addActionListener(this);
        button3.addActionListener(this);

        panel.add(button);
        panel.add(button2);
        panel.add(button3);
        panel.add(textField);

        frame.add(panel, BorderLayout.CENTER);
        frame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
          Object source = e.getSource();
          if (source == button) {
              button.setText("Clicked");
              button3.setText("Den ändrades också!");

              Random rand = new Random();
              int r = rand.nextInt(256);
              int g = rand.nextInt(256);
              int b = rand.nextInt(256);

              panel.setBackground(new java.awt.Color(r, g, b));
          }
          else if (source == button2) {
              button2.setText("Hurra det funkar!");
              textField.setText("Hello World!");
          }
          else if (source == button3) {
              button3.setText("Den ändrades!");
          }
        }
    }
    