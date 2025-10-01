package Mattias;

public class Car implements Vehicle {

    double maxspeed = 220;

    public void start() {
        System.out.println("Bilen startar");
    }

    public void brake() {
        System.out.println("Bilen bromsar in");
    }

    public void stop() {
        System.out.println("Bilen stannar");
    }

    public void accelerate(double speed) {
        if (speed > maxspeed) {
            System.out.println("Omöjlig hastighet");
            return;
        }
        System.out.printf("Bilen accelerer till %.2f %s\n", (speed * speed), "m/s2");
    }

}
