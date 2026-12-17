/*
 * Name:        AKAFARI TOUFIQ SIA
 * Student ID:  11336088
 * Question:    3 (Polymorphism) - Payroll
 */

public class Payroll {

    private Payroll() {
        // A utility class: it only has static methods, so nobody should create one.
    }

    public static double totalPayroll(Employee[] staff) {
        double total = 0;
        for (Employee e : staff) {
            total += e.calculatePay();   // each object works out its own pay
        }
        return total;
    }

    // ---- Method OVERLOADING: same name, different parameters ----
    // The compiler picks the version by looking at the arguments you pass.

    public static double calculateBonus(Employee e) {
        return calculateBonus(e, 10);    // 10% by default
    }

    public static double calculateBonus(Employee e, double percent) {
        if (percent < 0) {
            throw new IllegalArgumentException("Bonus percent cannot be negative.");
        }
        return e.calculatePay() * percent / 100.0;
    }

    // Pattern matching with instanceof: test the type AND get a ready-to-use variable.
    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee h) {
            return e.getName() + " worked " + h.getHoursWorked() + " hours.";
        } else if (e instanceof CommissionEmployee c) {
            return e.getName() + " sold GHS " + String.format("%.2f", c.getSalesTotal()) + " worth of goods.";
        } else {
            return e.getName() + " is paid a fixed amount.";
        }
    }
}
