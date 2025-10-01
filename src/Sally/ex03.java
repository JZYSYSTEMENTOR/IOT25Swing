package Sally;

// Övning 3
// Använd föregående kod och lägg till ytterligare en knapp. 
// När man klickar på den första knappen ska texten ändras på den nya knappen.

// Bonusuppigt
// Se om du kan googla och hitta hur man ändrar bakgrundsfärg.
// När man klickar på ex knapp nummer 1 så byter textfältet bakgrundsfärg.

import java.awt.*;
import javax.swing.*;

public class ex03 extends JFrame {
    private final Font mainFont = new Font("Segoe UI", Font.BOLD, 16);

    public ex03() {
        super("Exercise 2");
        initUI(); // Bygger upp allt innehåll (Komponenter och layout). Den bygger gränssnitt

    }

    private void initUI() { // METOD

        // Knapp 1 (triggar ändring)
        JButton btnChange = new JButton("Click me");
        btnChange.setFont(mainFont);
 
        // Knapp två
        JButton btnTarget = new JButton("I'm new");
        btnTarget.setFont(mainFont); // Samma font som knapp 1

        // färg ändras vid klick
        JTextField tfHello = new JTextField(15); // 15 koumner bred
        tfHello.setFont(mainFont);
        tfHello.setBackground(Color.BLUE); // Sätter bakgrundsfärg

        // När du klickar på knapp 1:
        // - ändra textfält till "Hello World!"
        // - ändra texten på knapp 2
        // - toggla bakgrundsfärgen på textfältet

        btnChange.addActionListener(e -> {
            tfHello.setText("Hello World!");
            // Byt text på knapp 2
            btnTarget.setText("Text changed!");

            // Toggla bakgrundsfärg på textfältet
            Color current = tfHello.getBackground();
            tfHello.setBackground(current.equals(Color.PINK) ? Color.BLUE : Color.PINK);
        });
      
        // Layout: Lägg knappar + textfält + textfält bredvid varandra

        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        panel.add(btnChange);
        panel.add(btnTarget);
        panel.add(tfHello);

        setContentPane(panel);

        // Window setup

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Gör att programmet stängs av efter att en tryck x
        setSize(400, 120); // Storlek på fönstret
        setLocationRelativeTo(null); // GÖr att fönstret öppnas i mitten på skärmen. Måste vara efter setSize.
        setLocation(40, 50); // Pixlar från varsit håll för att bestämma var fönstret ska dyka upp (ex 40, 50)
        setResizable(false); // Vi kan bestämma om vi vill att det ska gå att ändra storleken på fönstret eller inte.
        setVisible(true); // Så att vi ser fönstret

    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ex03::new);
    
    }

}
