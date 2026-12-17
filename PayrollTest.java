/*
* Name:        AKAFARI TOUFIQ SIA
 * Student ID:  11336088
 * Question:    3 (Polymorphism) - test program
 */

public class PayrollTest {

    public static void main(String[] args) {
        System.out.println("=== Question 3: Polymorphism (Staff Payroll) ===\n");

        // ONE array of the parent type holds all four kinds of staff.
        Employee[] staff = {
                new Employee("Efua Addo", "EMP001", 4500.00),
                new HourlyEmployee("Kojo Danso", "EMP002", 20.00, 170),
                new CommissionEmployee("Abena Owusu", "EMP003", 2000.00, 50000.00, 0.05),
                new Intern("Yaw Mensah", "EMP004"),
        };

        System.out.println("1) Every employee (same loop, different pay rules)");
        for (Employee e : staff) {
            System.out.println("   " + e);
        }

        System.out.printf("%n2) Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));

        Employee chosen = staff[2];
        System.out.println("\n3) Bonus for " + chosen.getName() + " (pay GHS " + chosen.calculatePay() + ")");
        System.out.printf("   calculateBonus(e)        -> GHS %.2f  (default 10%%)%n", Payroll.calculateBonus(chosen));
        System.out.printf("   calculateBonus(e, 15.0)  -> GHS %.2f%n", Payroll.calculateBonus(chosen, 15.0));

        System.out.println("\n4) describe() for every employee");
        for (Employee e : staff) {
            System.out.println("   " + Payroll.describe(e));
        }

        System.out.println("\n5) Overtime edge cases (rate GHS 20/hour)");
        int[] hours = {100, 160, 161, 200};
        for (int h : hours) {
            HourlyEmployee worker = new HourlyEmployee("Test Worker", "TST", 20.00, h);
            System.out.printf("   %3d hours -> GHS %.2f%n", h, worker.calculatePay());
        }

        System.out.println("\n6) Bad input is rejected");
        try {
            new HourlyEmployee("Bad Worker", "BAD1", 20.00, -5);
        } catch (IllegalArgumentException e) {
            System.out.println("   Negative hours : " + e.getMessage());
        }
        try {
            new CommissionEmployee("Bad Seller", "BAD2", 1000, 5000, 5);
        } catch (IllegalArgumentException e) {
            System.out.println("   Rate of 5 (500%): " + e.getMessage());
        }
    }
}
