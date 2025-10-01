package Sally;

import javax.swing.*;

// Jag har skapat en separat classfil
// Jag behöver inte skriva window. då jag har sparat allt i main. Det hämtas därifrån till min class.

public class MyClass extends JFrame {
    public MyClass(){
        super("ex01GUI");

        setTitle("Hello World"); // Titel
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Gör att programmet stängs av efter att en tryck x
        setSize(400, 400); // Storlek på fönstret
        setLocationRelativeTo(null); // GÖr att fönstret öppnas i mitten på skärmen. Måste vara efter setSize.
        setLocation(40, 50); // Pixlar från varsit håll för att bestämma var fönstret ska dyka upp (ex 40, 50)
        setResizable(false); // Vi kan bestämma om vi vill att det ska gå att ändra storleken på fönstret eller inte.
        setVisible(true); // Så att vi ser fönstret

        // Adderar component
        JButton button = new JButton("Button");
        add(button);

        // Nu har fönstret redan stängts.Jag kan placera window.setVisible(true); så att det syns men kan även göra som här nedan
    
        repaint(); // Betyder refresh the window
        revalidate(); // Uppdatera the layout
        
    }
}

