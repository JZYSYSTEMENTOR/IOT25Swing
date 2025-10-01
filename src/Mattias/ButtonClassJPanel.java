package Mattias;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class ButtonClassJPanel implements ActionListener {

    private JFrame frame;
    private JButton button;
    private JPanel panel;
    private JButton button2;
    private JButton button3;
    private JTextField textfield;
    private JTextField compare1;
    private JTextField compare2;

    public ButtonClassJPanel() {
        frame = new JFrame("Button");
        button = new JButton("Button");
        // button2 = new JButton("myButton");
        // button3 = new JButton("Button3");
        button2 = new JButton("24");
        button3 = new JButton("18");
        button2.setName("24");
        button3.setName("18");
        panel = new JPanel();
        textfield = new JTextField(20);
        compare1 = new JTextField(20);
        compare1.setText("skriv in ett nummer (heltal)");
        compare2 = new JTextField(20);
        compare2.setText("skriv in ett andra nummer(heltal)");

        createGUI();
    }

    private void createGUI() {

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 500);
        frame.setLocationRelativeTo(null);
        panel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 5));
        button.addActionListener(this);
        button2.addActionListener(this);
        button3.addActionListener(this);
        frame.add(panel, BorderLayout.CENTER);
        panel.add(button);
        panel.add(button2);
        panel.add(button3);
        panel.add(textfield);
        panel.add(compare1);
        panel.add(compare2);
        frame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();
        String text = "";

        if (source.equals(button)) {
            toggleButton(button);
        }
        if (source.equals(button2)) {
            toggleButton(button2);
            textfield.setText("Max value : " + Integer
                    .toString(Math.max(Integer.parseInt(compare1.getText()), Integer.parseInt(compare2.getText()))));
            button3.setText("GUI #3");
        }

    }

    public void toggleButton(JButton button) {
        String text = "Clicked".equals(button.getText()) ? button.getName()
                : "Clicked";
        button.setText(text);
        textfield.setBackground(Color.YELLOW);
    }

}
