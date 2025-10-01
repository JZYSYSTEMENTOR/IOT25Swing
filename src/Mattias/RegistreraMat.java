package Mattias;

import java.util.ArrayList;

public class RegistreraMat {

    ArrayList<Matratt> mat;

    public RegistreraMat() {
        mat = new ArrayList<>();
    }

    public void Addera() {
        // Scanner scanner = new Scanner(System.in);
        boolean isPrisFormat = false;
        System.out.print("skriv namn:");
        String namn = MatApplication.scanner.nextLine();
        System.out.print("skriv typ:");
        String typ = MatApplication.scanner.nextLine();
        double pris = 0;
        do {
            System.out.print("skriv pris:");
            try {
                pris = Double.parseDouble(MatApplication.scanner.nextLine());
                isPrisFormat = true;
            } catch (NumberFormatException e) {
                System.out.println("Måste vara en siffra (double) med eller utan punkt-decimaler");
            }
        } while (!isPrisFormat);

        int kalorier = 0;

        do {
            System.out.print("skriv kalorier:");

            try {
                kalorier = Integer.parseInt(MatApplication.scanner.nextLine());

            } catch (NumberFormatException e) {
                System.out.println("Kalorier ska vara ett heltal");
            }
        } while (kalorier == 0);

        // MatApplication.scanner.nextLine(); // behövs eftersom nextInt() ovan lämnar
        // kvar \n i bufferten, nextLine() tar
        // bort det från bufferten så att nästa nextLine() inte hoppas över (om \n
        // ligger kvar).

        Matratt matRatt = new Matratt(namn, typ, pris, kalorier);
        mat.add(matRatt);

        // scanner.close();
    }

    public void Lista() {
        System.out.println("DagensMeny:");
        int index = 0;
        for (Matratt matratt : mat) {
            System.out.println("------------------");
            System.out.printf("%d) %s%n", ++index, matratt); // Matratt.java toString override
        }
        System.out.println("------------------" + System.lineSeparator() + "Press Enter");
        MatApplication.scanner.nextLine();
    }

}
