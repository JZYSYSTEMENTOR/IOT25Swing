package Mattias;

import java.util.Scanner;
import java.text.Collator;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class HundRegister {

    private ArrayList<Hund> hundar;
    private Scanner scanner = new Scanner(System.in);

    public HundRegister() {
        hundar = new ArrayList<>();
    }

    public void Starta() {

        boolean running = true;

        while (running) {
            System.out.println("1.Registrera\n2.Lista\n3.TaBort\n4.Avsluta");
            String input = "";
            boolean success = false;

            while (!success) {
                input = scanner.nextLine();
                try {
                    int intInput = Integer.parseInt(input);
                    if (intInput > 0 && intInput < 5) {
                        success = true;
                    }

                } catch (NumberFormatException e) {
                    System.out.println("Måste vara ett heltal!");
                }
            }

            switch (input) {
                case "1" -> Registrera();
                case "2" -> Lista();
                case "3" -> TaBortHund();
                case "4" -> running = false;
                default -> System.out.println("Ogiltigt val (1-3)");
            }
        }
    }

    public void Registrera() {

        System.out.println("Skriv namn:");
        String namn = scanner.nextLine();
        System.out.println("Skriv ras:");
        String ras = scanner.nextLine();
        System.out.println("Skriv ålder:");
        String alder = scanner.next();
        System.out.println("Skriv vikt:");
        String vikt = scanner.next();
        scanner.nextLine();
        Hund hund = new Hund(); //
        hund.namn = namn;
        hund.ras = ras;
        hund.alder = Integer.parseInt(alder); // bör egentligen ha try-catch
        hund.setVikt(Double.parseDouble(vikt)); // och den här med
        hundar.add(hund);

    }

    public void Lista() {
        System.out.println("Minsta svanslängd?");
        String svanslangd = scanner.nextLine();

        ArrayList<Hund> hundarResult = hundar.stream()
                .filter(h -> BeraknaSvansLangd(h) > Double.parseDouble(svanslangd))
                .collect(Collectors.toCollection(ArrayList::new));

        for (Hund hund : hundarResult) {
            System.out.println("namn:" + hund.namn);
            System.out.println("alder:" + hund.alder);
            System.out.println("ras:" + hund.ras);
            System.out.println("ras:" + hund.getVikt());
            System.out.printf("svanslangd: %.1f\n", BeraknaSvansLangd(hund));

        }

    }

    public void TaBortHund() {

        System.out.println("vad heter hunden du vill ta bort?");
        String namn = scanner.nextLine();
        ArrayList<Hund> modifiedList = new ArrayList<>();
        boolean found = false;

        for (Hund hund : hundar) {
            if (hund.namn != namn) {
                modifiedList.add(hund);
            } else if (hund.namn == namn) {
                found = true;
                break;
            }
        }
        if (found) {
            hundar.clear();
            hundar.addAll(modifiedList);
            System.out.println("hunden med namnet: " + namn + "är borttagen");

        }
        if (!found) {
            System.out.println("hunden med namnet: " + namn + "fanns ej i registret");
        }

    }

    public static double BeraknaSvansLangd(Hund hund) {
        return (hund.alder * hund.getVikt()) / 10;
    }

}
