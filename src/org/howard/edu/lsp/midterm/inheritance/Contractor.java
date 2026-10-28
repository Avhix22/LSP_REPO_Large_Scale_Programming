package org.howard.edu.lsp.midterm.inheritance;

/**
 * A contractor, paid the hourly rate plus a 15% premium on every hour
 * worked.
 *
 * @author Avion Hicks
 */
public class Contractor extends Employee {

    /** Multiplier that adds the 15% contractor premium. */
    private static final double PREMIUM_MULTIPLIER = 1.15;

    /**
     * Creates a contractor.
     *
     * @param hoursWorked the hours worked in the pay period
     * @param hourlyRate the pay per hour
     */
    public Contractor(double hoursWorked, double hourlyRate) {
        super(hoursWorked, hourlyRate);
    }

    /**
     * Calculates pay with the 15% premium: hours worked times the hourly rate
     * times 1.15.
     *
     * @return the amount to pay
     */
    @Override
    public double calculatePay() {
        return getHoursWorked() * getHourlyRate() * PREMIUM_MULTIPLIER;
    }
}
