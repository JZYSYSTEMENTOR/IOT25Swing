package Mattias;

public class CalculateArea {

    public void Run() {
        System.out.println("Welcome to the calculator");
        ShapesMenu menu = new ShapesMenu();
        Shape shape = menu.AskUserForShape();

        if (shape != null) {
            System.out.printf("Arean är: %.2\n", shape.calculateArea());
        }

    }

}
