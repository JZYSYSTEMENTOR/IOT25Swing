package Fredrik;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class Exercise4ButtonClassJPanel implements ActionListener {

    private JFrame frame;
    private JButton button1;
    private JButton button2;
    private JPanel panel;
    private JTextField textField;
    
    public Exercise4ButtonClassJPanel () {
        frame = new JFrame("Button");
        button1 = new JButton("3");
        button2 = new JButton("7");
        textField = new JTextField(20);
        panel = new JPanel();

        createButtonGUI();
    }

    private void createButtonGUI () {
        
        
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 500);
        frame.setLocationRelativeTo(null);

        panel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 5));

        button1.addActionListener(this);
        button2.addActionListener(this);

        panel.add(button1);
        panel.add(button2);
        panel.add(textField);

        frame.add(panel, BorderLayout.CENTER);
        frame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        
        int num1 = Integer.parseInt(button1.getText());
        int num2 = Integer.parseInt(button2.getText());

        int min = Math.min(num1, num2);
        int max = Math.max(num1, num2);

        String result = String.format("Största talet är: %d och minsta talet är: %d", max, min);

        textField.setText(result);
    }
}
