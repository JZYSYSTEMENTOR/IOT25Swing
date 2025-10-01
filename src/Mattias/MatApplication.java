package Mattias;

import java.util.Scanner;

public class MatApplication {

    public static Scanner scanner = new Scanner(System.in);
    private static boolean isRunning = true;

    public static void Run() {

        RegistreraMat Register = new RegistreraMat();

        while (isRunning) {

            String input = "";
            int choice = 2;
            boolean isValidInput = false;

            System.out.println("välj ett alternativ");
            System.out.println("1. Addera Maträtt");
            System.out.println("2. Skriv ut Dagens Meny");
            System.out.println("3. Avsluta" + System.lineSeparator());

            while (!isValidInput) {
                input = scanner.nextLine();

                if (input.trim().isEmpty()) {
                    System.out.println("Input får inte vara tom. Försök igen:");
                    continue;

                }

                try {
                    choice = Integer.parseInt(input);
                    if (choice == 1 || choice == 2 || choice == 3) {
                        isValidInput = true;
                    } else {
                        System.out.println("Input ska vara 1, 2 eller 3. Försök igen:");
                        continue;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Input ska vara ett heltal (1-3). Försök igen:");
                }
            }

            switch (choice) {
                case 1 -> Register.Addera();
                case 2 -> Register.Lista();
                case 3 -> isRunning = false;
            }

        }
        scanner.close();
    }
}
