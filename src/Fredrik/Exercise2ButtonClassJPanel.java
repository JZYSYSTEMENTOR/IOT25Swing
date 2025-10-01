package Fredrik;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class Exercise2ButtonClassJPanel implements ActionListener {

    private JFrame frame;
    private JButton button;
    private JButton button2; //Min kod
    private JPanel panel;
    private JTextField textField;//Min kod
    
    public Exercise2ButtonClassJPanel () {
        frame = new JFrame("Button");
        button = new JButton("Button");
        button2 = new JButton("Button 2"); //Min kod
        textField = new JTextField(8);//Min kod
        panel = new JPanel();

        createButtonGUI();
    }

    private void createButtonGUI () {
        
        
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 500);
        frame.setLocationRelativeTo(null);

        panel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 5));

        button.addActionListener(this);
        button2.addActionListener(this); //Min kod

        panel.add(button);
        panel.add(button2); //Min kod
        panel.add(textField);//Min kod

        frame.add(panel, BorderLayout.CENTER);
        frame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
          Object source = e.getSource();
          
          if (source == button){
            button.setText("Clicked");
        }
        else if (source == button2) {
            button2.setText("Hurra det funkar!");
            textField.setText("Hello World!");
        }
    }
}
