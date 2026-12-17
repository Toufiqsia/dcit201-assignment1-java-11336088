/*
 * Name:        AKAFARI TOUFIQ SIA
 * Student ID:  11336088
 * Question:    2 (Inheritance) - Taxi
 */

public class Taxi extends Vehicle {

    private final boolean airConditioned;

    // A taxi always seats 4, so the constructor does not ask for capacity.
    public Taxi(String reg, double baseFare, boolean airConditioned) {
        super(reg, 4, baseFare);
        this.airConditioned = airConditioned;
    }

    public boolean isAirConditioned() {
        return airConditioned;
    }

    @Override
    public double calculateFare(double km) {
        double normalFare = super.calculateFare(km);   // the usual Vehicle fare
        return airConditioned ? normalFare * 1.20 : normalFare;   // +20% for A/C
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | A/C: " + (airConditioned ? "Yes" : "No");
    }
}
