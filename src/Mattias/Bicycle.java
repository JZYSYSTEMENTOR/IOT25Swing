package Mattias;

public class Bicycle implements Vehicle {

    public void start() {
        System.out.println("Cyklen startar");
    }

    public void brake() {
        System.out.println("Cyceln bromsar in");
    }

    public void stop() {
        System.out.println("Cykeln stannar");
    }

    public void accelerate(double speed) {
        System.out.printf("Cyceln accelerer till %.2f %s\n", (speed * speed), "m/s2");
    }

}