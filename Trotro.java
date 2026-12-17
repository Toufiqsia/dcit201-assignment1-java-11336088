/*
 * Name:        AKAFARI TOUFIQ SIA
 * Student ID:  11336088
 * Question:    2 (Inheritance) - Trotro
 */

public class Trotro extends Vehicle {

    private final String route;

    public Trotro(String registrationNumber, int capacity, double baseFare, String route) {
        super(registrationNumber, capacity, baseFare);   // the parent sets up the shared parts
        this.route = route;
    }

    public String getRoute() {
        return route;
    }

    @Override
    public double calculateFare(double km) {
        checkDistance(km);
        return baseFare + 0.80 * km;   // trotros are cheaper per km
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Route: " + route;
    }
}
