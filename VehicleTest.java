/*
 * * Name:        AKAFARI TOUFIQ SIA
 * Student ID:  11336088
 * Question:    2 (Inheritance) - test program
 */

public class VehicleTest {

    public static void main(String[] args) {
        System.out.println("=== Question 2: Inheritance (Transport Fares) ===\n");

        // One array of the PARENT type holds every kind of vehicle.
        Vehicle[] fleet = {
                new Trotro("GR-1234-24", 15, 2.00, "Circle - Madina"),
                new Taxi("GT-5678-24", 10.00, true),
                new IntercityBus("AS-4321-24", 60, 30.00, "OA Travel"),
                new VipBus("GW-8765-24", 45, 30.00, "VIP Jeoun", true),
        };

        double km = 20;
        System.out.println("Fares for a " + km + " km trip:\n");
        for (Vehicle v : fleet) {
            System.out.println(v.getDetails());
            System.out.printf("   Fare: GHS %.2f%n%n", v.calculateFare(km));
        }

        System.out.println("Extra checks");
        Taxi plainTaxi = new Taxi("GT-1111-24", 10.00, false);
        System.out.println("   " + plainTaxi.getDetails());
        System.out.printf("   Taxi without A/C, %.0f km: GHS %.2f (no 20%% extra)%n", km, plainTaxi.calculateFare(km));

        Vehicle basic = new Vehicle("GE-9999-24", 8, 5.00);
        System.out.printf("   Plain Vehicle, %.0f km: GHS %.2f (base + 1.50 x km)%n", km, basic.calculateFare(km));

        Vehicle vip = fleet[3];
        System.out.println("   VIP bus is an IntercityBus? " + (vip instanceof IntercityBus));
        System.out.println("   Registration via final getter: " + vip.getRegistrationNumber());

        try {
            fleet[0].calculateFare(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("   Negative distance rejected: " + e.getMessage());
        }
        try {
            new Vehicle("", 10, 5.0);
        } catch (IllegalArgumentException e) {
            System.out.println("   Empty registration rejected: " + e.getMessage());
        }
    }
}
