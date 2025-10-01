package Fredrik;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class Exercise1ButtonClassJPanel{

    private JFrame frame;
    private JButton button;
    private JPanel panel;
    private JButton button2;
    
    public Exercise1ButtonClassJPanel () {
        frame = new JFrame("Button");
        button = new JButton("Button");
        panel = new JPanel();
        button2 = new JButton("Button 2");

        createButtonGUI();
    }

    private void createButtonGUI () {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 500);
        frame.setLocationRelativeTo(null);
        frame.add(panel, BorderLayout.CENTER);
        frame.setVisible(true);

        panel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 5));
        panel.add(button);
        panel.add(button2);

        button.addActionListener(e -> {
            button.setText("Clicked");
        });

        button2.addActionListener(e -> {
            button2.setText("Hurra det funkar!");
        });
        
        
    }

    //@Override
    //public void actionPerformed(ActionEvent e) {
          //Object source = e.getSource();
          //button.setText("Clicked");
          //button2.setText("Hurra det funkar!");
    //}
}