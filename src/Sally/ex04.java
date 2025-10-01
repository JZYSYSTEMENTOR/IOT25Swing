package Sally;

import java.awt.*;
import java.awt.event.ActionListener;

import javax.swing.*;

// Byt namn på de två knapparna du skapat, skriv in två nya valfria nummer.
// När du klickar på en av knapparna nu så ska det i textrutan dyka upp vilket av dessa två nummer som är högst.

public class ex04 extends JFrame {
    private final Font mainFont = new Font("Segoe UI", Font.BOLD, 16);

    // Vilka tal som jag ska jämföra
    private final int num1 = 8;
    private final int num2 = 14;

    public ex04() {
        super("Exercise 4");
        initUI(); // Bygger upp allt innehåll (Komponenter och layout). Den bygger gränssnitt

    }

    private void initUI() { // METOD

        // Textfält med svar
        JTextField tfResult = new JTextField(18);
        tfResult.setFont(mainFont);
        tfResult.setEditable(false);

        // Två knappar som visar talen
        JButton btnNum1 = new JButton("Number " + num1);
        btnNum1.setFont(mainFont);

        JButton btnNum2 = new JButton("Number " + num2);
        btnNum2.setFont(mainFont);

        // Samma trigger för båda knapparna: Skriv ut högsta talet i textfältet
        ActionListener showHigher = e -> {
            JButton clickedBtn = (JButton) e.getSource(); // Vilken knapp trycktes?
            String text = clickedBtn.getText(); // ex. "Number 8"

            int clickedNum = text.contains("" + num1) ? num1 : num2; // vilket tal hör till knappen
            int higher = Math.max(num1, num2);

            if (clickedNum == higher) {
                tfResult.setText(clickedNum + " is the higher number");
            } else {
                tfResult.setText(clickedNum + " is the lowest number");

            }

            // Toggla bakgrundsfärg på textfältet
            Color current = tfResult.getBackground();
            tfResult.setBackground(current.equals(Color.PINK) ? Color.BLUE : Color.PINK);

        };
        btnNum1.addActionListener(showHigher);
        btnNum2.addActionListener(showHigher);

        // Layout: Lägg knappar + textfält + textfält bredvid varandra

        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        panel.add(btnNum1);
        panel.add(btnNum2);
        panel.add(tfResult);

        setContentPane(panel);

        // Window setup

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Gör att programmet stängs av efter att en tryck x
        setSize(400, 120); // Storlek på fönstret
        setLocationRelativeTo(null); // GÖr att fönstret öppnas i mitten på skärmen. Måste vara efter setSize.
        setLocation(40, 50); // Pixlar från varsit håll för att bestämma var fönstret ska dyka upp (ex 40,
                             // 50)
        setResizable(false); // Vi kan bestämma om vi vill att det ska gå att ändra storleken på fönstret
                             // eller inte.
        setVisible(true); // Så att vi ser fönstret

    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ex04::new);

    }

}
