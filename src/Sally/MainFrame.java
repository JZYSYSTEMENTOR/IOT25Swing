package Sally; // filen ligger i paketet Swing(Mappen måste så).

// Behövs du jag använder AWT/Swing.klassesr (GUI)
import java.awt.*; 
import javax.swing.*;

// Jag har skapat en separat classfil
// Jag behöver inte skriva window. då jag har sparat allt i main. Det hämtas därifrån till min class.

public class MainFrame extends JFrame { // extends JFrame = Din klass är ett fönster. Jag slipper skapa ett separat JFrame i main.
    private final Font mainFont = new Font("Segoe UI", Font.BOLD, 16); // en font som används för att få jämn stil

    private JTextField tfFirstName, tfLastName; // textfält där användaren skriver in namn
    private JLabel lbWelcome; // en etiket som visar "Hello <NAMN>".

    // Konstruktor
    public MainFrame() {
        super("Welcome"); // Sätter fönstrets titel på ramen
        initUI(); // Bygger upp allt innehåll (Komponenter och layout). Den bygger gränssnitt
        // När jag kör new MainFrame() kallas konstruktorn -> den kör initUI() som skapar UI:t

    }

    private void initUI() {

        // Skapar labels + textfält
        JLabel lbFirstName = new JLabel("Sally");
        lbFirstName.setFont(mainFont);
        tfFirstName = new JTextField();
        tfFirstName.setFont(mainFont);

        JLabel lbLastName = new JLabel("Altaie");
        lbLastName.setFont(mainFont);
        tfLastName = new JTextField();
        tfLastName.setFont(mainFont);

        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(4, 1, 5, 5)); // Betyder = ett rutnät: 2 rader x 2 komumner + mellanrum
        formPanel.add(lbFirstName);
        formPanel.add(lbFirstName);
        formPanel.add(lbLastName);
        formPanel.add(lbLastName);

        // Välkomsttext // Startar tom. Visas i mitten. Uppdateras när jag klickar OK.
        lbWelcome = new JLabel("", SwingConstants.CENTER);
        lbWelcome.setFont(mainFont);

        // Knappar och händelser
        JButton btnOK = new JButton("OK"); // Läser text från fälten och uppdaterar sedan lbWelcome
        btnOK.setFont(mainFont);
        btnOK.addActionListener(e -> {
            String first = tfFirstName.getText().trim();
            String last = tfLastName.getText().trim();
            lbWelcome.setText("Hello " + first + " " + last + "!");

        });

        JButton btnClear = new JButton("Clear"); // Tömmer fälten och uppdaterar sedan lbWelcome
        btnClear.setFont(mainFont);
        btnClear.addActionListener(e -> {
            tfFirstName.setText("");
            tfLastName.setText("");
            lbWelcome.setText("");

        });

        JPanel buttonsPanel = new JPanel(new GridLayout(1, 2, 8, 8));
        buttonsPanel.add(btnOK);
        buttonsPanel.add(btnClear);

        // Huvudpanel + layout

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        mainPanel.setBackground(new Color(128, 128, 255));

        // BorderLayout har fem zoner. NORTH; SOUTH, CENTER; EAST, WEST
        mainPanel.add(formPanel, BorderLayout.NORTH);
        mainPanel.add(lbWelcome, BorderLayout.CENTER);
        mainPanel.add(buttonsPanel, BorderLayout.SOUTH);

        setContentPane(mainPanel); // Gör mainPanel till själva innehållet i fönstret

        // Window setup
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Gör att programmet stängs av efter att en tryck x
        setSize(400, 400); // Storlek på fönstret
        setLocationRelativeTo(null); // GÖr att fönstret öppnas i mitten på skärmen. Måste vara efter setSize.
        setLocation(40, 50); // Pixlar från varsit håll för att bestämma var fönstret ska dyka upp (ex 40,
                             // 50)
        setResizable(false); // Vi kan bestämma om vi vill att det ska gå att ändra storleken på fönstret
                             // eller inte.
        setVisible(true); // Så att vi ser fönstret

    }

    public static void main(String[] args) {
        // Kör Swing på EDT
        SwingUtilities.invokeLater(MainFrame::new);; // Skapar fönstret (new MainFrame()).

        // Flöde när jag kör
        // 1. main -> invokeLater -> new MainFrame()
        // 2. Konstruktor -> iinitUI().
        // 3. initUI bygger panels, lägger in komponenter, sätter layout, visar fönstret.
        // 4. När du klickar OK:
            // Läst texten från fälten
            // skriv "Hello <first> <last>!" i lbWelcone
        // 5. När jag klickar Clear:
            // töm fälten och labeln

        // Bra att komma ihåg
            // Skapa alla komponenter innan jag lägger dom i panelen.
            // Lägg en komponent bara i en plats i layouten (inte CENTER och SOUTH samtidigt)
            // Intiera lbWelcome innan jag använder den

    }
}
