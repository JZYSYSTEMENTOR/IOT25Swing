package Mattias;
//övningsuppgifter Mattias Wallerman
import java.util.Scanner;

import Mattias.ButtonClassJPanel;

import java.io.StringReader;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) throws Exception {

        Scanner inputReader = new Scanner(System.in);
        // IF#2
        // System.out.println("Mata in antal mjölkpaket som finns");
        // int antalPaket = inputReader.nextInt();

        // if (antalPaket < 10) {
        // System.out.println("Beställ 30 paket");

        // } else if (antalPaket < 21) {
        // System.out.println("Beställ 20 paket");
        // } else
        // System.out.println("Du behöver inte beställa någon mjölk");

        // IF#3
        // System.out.println("Skriv in tempen");
        // float tempuppmätt = inputReader.nextFloat();
        // if (tempuppmätt > 39.5f) {
        // System.out.println("Du behöver uppsöka länare");

        // } else if (tempuppmätt > 37.8f) {
        // System.out.println("Du har feber");
        // } else
        // System.out.println("Du har inte feber");
        // IF#4
        // System.out.print("Skriv in din ålder:");
        // var age = inputReader.nextInt();
        // if (age >= 65) {
        // System.out.println("Du är myndig och pensionär");
        // } else if (age >= 18) {
        // System.out.println("Du är myndig");
        // } else
        // System.out.println("Du är inte myndig");
        // IF#5
        // System.out.println("Mata in kategori (student, pensionär, vuxen)");
        // String category = inputReader.next().toLowerCase();
        // if (category.equals("student") || category.equals("pensionär")) {
        // System.out.println("resekostnad: 20 kr");
        // return;
        // }
        // if (category.equals("vuxen")) {
        // System.out.println("resekostnad: 30 kr");
        // return;
        // }
        // System.out.println("Du har angett en felaktig kategori");

        // IF#6
        // System.out.println("Mata in födelseår");
        // int age = inputReader.nextInt();
        // if (age > 1999 || age < 1980) {
        // System.out.println("Du är inte född på 1980 eller 1990 talet");
        // } else if (age >= 1990) {
        // System.out.println("Du är född på 1990 talet");
        // } else if (age >= 1980) {
        // System.out.println("Du är född på 1980 talet");
        // }
        // IF#7
        // System.out.println("mata in ort/land");
        // String country = inputReader.next();
        // if (country.equalsIgnoreCase("Sverige")
        // || country.equalsIgnoreCase("Norge")
        // || country.equalsIgnoreCase("Danmark")) {
        // System.out.println("Du bor i Skandinavien");
        // } else
        // System.out.println("Du bor inte i Skandinavien");

        // IF#8
        // System.out.println("mata in summa kontanter:");
        // int summa = inputReader.nextInt();
        // System.out.println("har du rabatt ja/nej:");
        // String rabatt = inputReader.next();
        // boolean hasDiscount = rabatt.equalsIgnoreCase("ja")
        // ? true
        // : false;

        // if (summa >= 15 || summa <= 25) {
        // if (hasDiscount)
        // System.out.println("Du kan köpa en liten hamburgare och pommesfrites");
        // if (!hasDiscount)
        // System.out.println("Du kan köpa en liten hamburgare");

        // }

        // else if ((summa > 25 || summa <= 50)) {
        // if (hasDiscount)
        // System.out.println("Du kan köpa en stor hamburgare och pommesfrites");
        // if (!hasDiscount)
        // System.out.println("Du kan köpa en stor hamburgare");

        // }
        // if (summa > 60 || ((summa == 50 || summa == 60) && hasDiscount)) {

        // System.out.println("Du kan köpa ett meal med dryck");
        // }
        // loop#1
        // for (int i = 0; i <= 10; i++) {
        // System.out.println(i);
        // }
        // loop#2
        // System.out.println("mata in två tal:");
        // System.out.println("mata in tal1:");
        // int tal1 = inputReader.nextInt();
        // System.out.println("mata in tal2:");
        // int tal2 = inputReader.nextInt();

        // for (int i = Math.min(tal1, tal2); i <= Math.max(tal1, tal2); i++) {
        // System.out.println(i);
        // }
        // loop#3
        // boolean programisRunning = false;

        // do {
        // System.out.println("skriv tal 1:");
        // int tal1 = inputReader.nextInt();
        // System.out.println("skriv tal 2:");
        // int tal2 = inputReader.nextInt();
        // System.out.println("Summan är: " + (tal1 + tal2));
        // String quit = inputReader.next();
        // System.out.println("vill du avsluta ja/nej?");

        // if (quit.equalsIgnoreCase("ja")) {
        // programisRunning = true;
        // } else if (quit.equalsIgnoreCase("nej")) {
        // programisRunning = false;
        // }

        // } while (programisRunning);
        // loop#4
        // int value = 0;

        // for (int i = 0; i < 10; i++) {
        // System.out.println("skriv nästa tal att addera:");

        // value += inputReader.nextInt();
        // }
        // System.out.println("Summan är: " + value);
        // loop#5
        // System.out.println("skriv ett tal:");
        // int value = inputReader.nextInt();
        // for (int i = 1; i < value; i++) {
        // System.out.println(i);
        // }
        // List#1
        // int[] list = new int[4];

        // for (int i = 0; i < 4; i++) {

        // list[i] = inputReader.nextInt();
        // }

        // for (int i = 0; i < list.length; i++) {
        // System.out.println(list[i]);
        // }

        // List#2
        // List#3
        // int currentMax = 0;
        // System.out.println("Hur många tal vill du mata in?");
        // int n = inputReader.nextInt();
        // ArrayList<Integer> list = new ArrayList<>();
        // // int[] list = new int[n];

        // for (int i = 0; i < n; i++) {
        // System.out.println("Skriv in ett nummer");
        // list.add(inputReader.nextInt());
        // }

        // for (int i = 0; i < list.size(); i++) {
        // currentMax = list.get(i) > currentMax
        // ? list.get(i)
        // : currentMax;
        // }
        // System.out.println(currentMax);
        // System.out.println("skriv in nummer 1 av 2");
        // int tal1 = inputReader.nextInt();

        // System.out.println("skriv in nummer 2 av 2");
        // int tal2 = inputReader.nextInt();

        // int n_start = Math.min(tal1, tal2) + 1;
        // int n_slut = Math.max(tal1, tal2) - 1;

        // int antaljämna = 0;

        // for (int i = n_start; i <= n_slut; i++) {
        // if (i % 2 == 0) {
        // antaljämna++;
        // }
        // }

        // int[] tal = new int[antaljämna];

        // int index = 0;

        // for (int i = n_start; i <= n_slut; i++) {
        // if (i % 2 == 0) {
        // tal[index] = i;
        // index++;
        // }
        // }
        // for (int jämntnummer : tal) {
        // System.out.println(jämntnummer);
        //
        // }
        // String#1
        // StringBuilder builder = new StringBuilder();

        // System.out.println("Mata in 3 strängar");

        // for (int i = 0; i < 3; i++) {
        // builder.append(inputReader.nextLine() + "\n");
        // }
        // String output = builder.toString();
        // System.out.println(output);
        // String#2
        // System.out.println("skriv två namn");
        // String namn1 = inputReader.nextLine();
        // String namn2 = inputReader.nextLine();

        // System.out.println("is namn1 and namn2 same?:" + namn1.equals(namn2));
        // String#5
        // String i = "1532";

        // for (char n : i.toCharArray()) {
        // if (Character.isDigit(n)) {
        // System.out.println("strängen innehåller siffror");
        // break;
        // }

        // }
        // String#3
        // String text = "Hello world";
        // System.out.println(text.indexOf("w"));

        // String namn = "kurt andersson";
        // // var namnUppercase1 = Character.toUpperCase(namn.charAt(0)) +
        // // namn.substring(1, namn.length());
        // // System.out.println(namnUppercase1);
        // String[] dividedString = namn.split(" ");
        // StringBuilder builder = new StringBuilder();

        // String concatenated = "";
        // for (String namepart : dividedString) {

        // builder.append(namepart);
        // builder.setCharAt(0, Character.toUpperCase(namepart.charAt(0)));
        // concatenated += " " + builder.toString();
        // builder.setLength(0);
        // }

        // System.out.println(concatenated.trim());
        // String namUppcase2 = namnUppercase1
        // String#6
        // Print("Skriv in en mening");
        // String input = inputReader.nextLine();

        // int nWords = 1;
        // for (char c : input.toCharArray()) {

        // if (Character.toString(c).equals(" ")) {
        // nWords++;
        // }
        // ;

        // }
        // alt 1
        // var strings = input.split(" ");
        // Print("antal ord:" + Integer.toString(strings.length));
        // Print("antal ord:" + nWords);
        // Metoder#2
        // Print(AddStrings("Hello", " World"));
        // Metoder#3
        // int sum = 200;
        // Print(GetMomsValue(sum));
        // // Metoder#4
        // Print(hittaLangstaOrdet(new String[] { "hej", "låda", "lo", "NötSkrika",
        // "himmel" }));

        // Klasser#1
        // ArrayList<Matratt> meny = new ArrayList<>();
        // meny.add(new Matratt("spaghetti", Typ.Kött, 120.0d, 800));
        // meny.add(new Matratt("wok", Typ.Vegetarisk, 115.0d, 700));
        // meny.add(new Matratt("stroganoff", Typ.Kött, 125.0d, 900));

        // for (Matratt mat : meny) {
        // System.out.println(mat.Namn + " Pris:" + mat.pris);
        // }

        // MatApplication MenuApp = new MatApplication();
        // MenuApp.Run();

        // Klasser#2 #3
        // Student student = new Student("Kalle", "Karlsson", 25, "Kvickenskolan");

        // print(student.getNamn() + "\n" + student.getAlder() + " år" + "\n" +
        // student.getSkola());
        // Klasser#5
        // Calculator calculator = new Calculator();
        // calculator.startMenu();
        // HundRegister register = new HundRegister();
        // register.Starta();

        // Klasser extra övning
        // CalculateArea calculateArea = new CalculateArea();
        // calculateArea.Run();
        // Klasser #15
        // Vehicle car = new Car();
        // car.start();
        // car.accelerate(20);
        // car.brake();
        // car.stop();

        // Vehicle bicycle = new Bicycle();
        // bicycle.start();
        // bicycle.accelerate(10);
        // bicycle.brake();

        // GUI#1 - GUI#4 (swing/ButtonClassPanel.java)
        ButtonClassJPanel jpanel = new ButtonClassJPanel();

    }

    public static void print(String message) {
        System.out.println(message);
    }

}