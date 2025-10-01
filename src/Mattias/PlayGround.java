package Mattias;

import java.util.Scanner;

public class PlayGround {

    public static void main(String[] args) {
        System.out.println("hello");

        String stringorint = System.console().readLine("type an int or string");
        System.out.println(stringorint);
        var scanner = new Scanner(System.in);

        System.out.format("%-10s %10s", "mata", "in 1");
        System.out.println();

        if (scanner.hasNextInt()) {
            var input1 = scanner.nextInt();
            System.out.println(input1);
        } else {
            String input2 = scanner.next();
            System.out.println(input2);
        }
        // System.out.println("mata in 2");
        // var input2 = scanner.nextLine();

    }

}
