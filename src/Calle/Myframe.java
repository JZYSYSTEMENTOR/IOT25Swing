package Calle;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class Myframe extends JFrame implements ActionListener {
    JButton button;
    JButton button2;
    JLabel label;
    Myframe(){
    
    
    
    button = new JButton();
    button.setBounds(0, 50, 150, 75);
    button.addActionListener(this);
    button.setText("Tryck på mig");
    button.setFocusable(false);
    button.setHorizontalTextPosition(JButton.CENTER);
    button.setVerticalTextPosition(JButton.TOP);


    button2 = new JButton();
    button2.setBounds(200, 50, 150, 75);
    button2.addActionListener(this);
    button2.setText("");
    button2.setFocusable(false);
    button2.setHorizontalTextPosition(JButton.CENTER);
    button2.setVerticalTextPosition(JButton.TOP);


    label = new JLabel();
    label.setBounds(0, 0, 200, 50);
    label.setText("Hej");
    label.setForeground(Color.WHITE);
    label.setHorizontalTextPosition(JLabel.CENTER);
    label.setVerticalTextPosition(JLabel.TOP);
    label.setVisible(true);

    
    this.setTitle("Frames & knappar");
    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    this.setLayout(null);
    this.setResizable(false);
    this.setSize(500,500);
    this.getContentPane().setBackground(Color.DARK_GRAY);
    this.add(button);
    this.add(button2);
    this.add(label);
    this.setLocationRelativeTo(null);
    this.setVisible(true);
    }

    boolean knappEttTryckt = true;
    boolean knappTvåTryckt = true;
    @Override
    public void actionPerformed(ActionEvent e) {
        if (knappEttTryckt) {
            if (e.getSource()==button) {
                label.setText("Hello World");
                button.setText("");
                button2.setText("Tryck på mig nu");
                button.setBackground(Color.CYAN);
                button2.setBackground(Color.CYAN);
                knappEttTryckt = false;
            }
        }
        else{
            if (e.getSource()==button) {
            label.setText("Nej, 20 är störst");
            label.setForeground(Color.RED);
            }
        }


        if (knappTvåTryckt) {
            if (e.getSource()==button2) {
                label.setText("Tryck på det största talet");
                button.setText("10");
                button2.setText("20");
                knappTvåTryckt = false;
            }
        }
        else{
            if (e.getSource()==button2){
                label.setText("Ja! 20 är störst");
                label.setForeground(Color.GREEN);
            }
        }
    }
}
