/*
* Name:        AKAFARI TOUFIQ SIA
 * Student ID:  11336088
 * Question:    2 (Inheritance) - IntercityBus
 */

public class IntercityBus extends Vehicle {

    private final String company;

    public IntercityBus(String registrationNumber, int capacity, double baseFare, String company) {
        super(registrationNumber, capacity, baseFare);
        this.company = company;
    }

    public String getCompany() {
        return company;
    }

    // calculateFare() is NOT overridden: this class uses Vehicle's version as it is.

    @Override
    public String getDetails() {
        return super.getDetails() + " | Company: " + company;
    }
}
