/*
* Name:        AKAFARI TOUFIQ SIA
 * Student ID:  11336088
 * Question:    2 (Inheritance) - Vehicle
 */

public class Vehicle {

    public static final double RATE_PER_KM = 1.50;

    // private: ONLY Vehicle can touch these. Subclasses use the getters.
    private final String registrationNumber;
    private final int capacity;

    // protected: Vehicle AND its subclasses can read this directly.
    protected double baseFare;

    public Vehicle(String registrationNumber, int capacity, double baseFare) {
        if (registrationNumber == null || registrationNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Registration number cannot be empty.");
        }
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be more than 0.");
        }
        if (baseFare < 0) {
            throw new IllegalArgumentException("Base fare cannot be negative.");
        }
        this.registrationNumber = registrationNumber;
        this.capacity = capacity;
        this.baseFare = baseFare;
    }

    // "final" = no subclass is allowed to override this method.
    public final String getRegistrationNumber() {
        return registrationNumber;
    }

    public int getCapacity() {
        return capacity;
    }

    public double calculateFare(double km) {
        checkDistance(km);
        return baseFare + RATE_PER_KM * km;
    }

    public String getDetails() {
        return "Reg: " + registrationNumber + " | Capacity: " + capacity;
    }

    // Shared by all fare calculations so the distance rule is written once.
    protected static void checkDistance(double km) {
        if (km < 0 || Double.isNaN(km)) {
            throw new IllegalArgumentException("Distance cannot be negative.");
        }
    }
}
