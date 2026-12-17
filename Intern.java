/*
 * Name:        AKAFARI TOUFIQ SIA
 * Student ID:  11336088
 * Question:    3 (Polymorphism) - Intern
 */

public class Intern extends Employee {

    public static final double STIPEND = 1200.0;

    public Intern(String name, String staffId) {
        super(name, staffId, STIPEND);   // the stipend goes to the parent as the "salary"
    }

    // calculatePay() is inherited as it is. Only the role changes.
    @Override
    public String getRole() {
        return "Intern";
    }
}
