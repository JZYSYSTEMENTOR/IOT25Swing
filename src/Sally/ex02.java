package Sally;

// Lägg till ett textfält bredvid din knapp (tips, JTextField), när man klickar på knappen du skapade i övning 1,
// så ska textfältet uppdateras med texten “Hello World!”.


import java.awt.*;
import javax.swing.*;

public class ex02 extends JFrame {
    private final Font mainFont = new Font("Segoe UI", Font.BOLD, 16);

    public ex02() {
        super("Exercise 2");
        initUI(); // Bygger upp allt innehåll (Komponenter och layout). Den bygger gränssnitt

    }

    private void initUI() { // METOD
        // Skapa knapp och textfält
        JButton btnHello = new JButton("Click me");
        btnHello.setFont(mainFont);

        JTextField tfHello = new JTextField(15); // 15 koumner bred
        tfHello.setFont(mainFont);

        // ActionListener - När man klickar, uppdatera textfält
        btnHello.addActionListener(e -> tfHello.setText("Hello World"));

        // Lägg knapp och text bredvid varandra
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        panel.add(btnHello);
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
        SwingUtilities.invokeLater(ex02::new);
    
    }

}
