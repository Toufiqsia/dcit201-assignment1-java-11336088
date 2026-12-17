/*
* Name:        AKAFARI TOUFIQ SIA
 * Student ID:  11336088
 * Question:    3 (Polymorphism) - CommissionEmployee
 */

public class CommissionEmployee extends Employee {

    private final double salesTotal;
    private final double commissionRate;   // a fraction: 0.05 means 5%

    public CommissionEmployee(String name, String staffId, double baseSalary,
                              double salesTotal, double commissionRate) {
        super(name, staffId, baseSalary);
        if (salesTotal < 0) {
            throw new IllegalArgumentException("Sales cannot be negative.");
        }
        if (commissionRate < 0 || commissionRate > 1) {
            throw new IllegalArgumentException("Commission rate must be between 0 and 1 (0.05 = 5%).");
        }
        this.salesTotal = salesTotal;
        this.commissionRate = commissionRate;
    }

    public double getSalesTotal() {
        return salesTotal;
    }

    public double getCommissionRate() {
        return commissionRate;
    }

    @Override
    public double calculatePay() {
        return super.calculatePay() + salesTotal * commissionRate;   // base + commission
    }

    @Override
    public String getRole() {
        return "Commission";
    }
}
