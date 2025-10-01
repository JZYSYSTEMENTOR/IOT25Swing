package Mattias;
public class Circle extends Shape {

    public final double pi = Math.PI;
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    public double calculateArea() {
        return pi * (2 * radius);
    }

}
