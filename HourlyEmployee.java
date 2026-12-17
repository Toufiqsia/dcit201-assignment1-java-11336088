/*
 * Name:        AKAFARI TOUFIQ SIA
 * Student ID:  11336088
 * Question:    3 (Polymorphism) - HourlyEmployee
 */

public class HourlyEmployee extends Employee {

    private static final double NORMAL_HOURS = 160;      // paid at the normal rate
    private static final double OVERTIME_FACTOR = 1.5;   // extra hours pay 1.5 times

    private final double hourlyRate;
    private final double hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
        super(name, staffId, 0.0);   // an hourly worker has no fixed monthly salary
        if (hourlyRate < 0 || hoursWorked < 0) {
            throw new IllegalArgumentException("Rate and hours cannot be negative.");
        }
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    @Override
    public double calculatePay() {
        double normalHours = Math.min(hoursWorked, NORMAL_HOURS);
        double extraHours = Math.max(0, hoursWorked - NORMAL_HOURS);
        return normalHours * hourlyRate + extraHours * hourlyRate * OVERTIME_FACTOR;
    }

    @Override
    public String getRole() {
        return "Hourly";
    }
}
