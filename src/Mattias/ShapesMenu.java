package Mattias;

import java.util.ArrayList;
import java.util.Dictionary;
import java.util.Scanner;

public class ShapesMenu {

    Scanner scanner;

    public ShapesMenu() {
        scanner = new Scanner(System.in);
    }

    public Shape AskUserForShape() {

        System.out.println("Välj figur:");
        System.out.println("1. Rektangel");
        System.out.println("2. Cirkel");
        int choice = scanner.nextInt();

        switch (choice) {

            case 1:
                System.out.println("Ange bredd:");
                int b = scanner.nextInt();
                System.out.println("Ange höjd:");
                int h = scanner.nextInt();
                return new Rectangle(b, h);

            case 2:
                System.out.println("Skriv radie:");
                double r = scanner.nextDouble();
                return new Circle(r);

            default:
                System.out.println("Ogiltigt val");
                return null;
        }

    }

}
