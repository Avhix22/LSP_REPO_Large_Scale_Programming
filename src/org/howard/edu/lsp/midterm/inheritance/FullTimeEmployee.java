package org.howard.edu.lsp.midterm.inheritance;

/**
 * A full-time employee. Hours up to 40 are paid at the hourly rate, and
 * hours beyond 40 are paid at 1.5 times the hourly rate.
 *
 * @author Avion Hicks
 */
public class FullTimeEmployee extends Employee {

    /** Hours per week paid at the regular rate before overtime starts. */
    private static final double REGULAR_HOURS = 40.0;

    /** Multiplier applied to the hourly rate for overtime hours. */
    private static final double OVERTIME_MULTIPLIER = 1.5;

    /**
     * Creates a full-time employee.
     *
     * @param hoursWorked the hours worked in the week
     * @param hourlyRate the pay per hour
     */
    public FullTimeEmployee(double hoursWorked, double hourlyRate) {
        super(hoursWorked, hourlyRate);
    }

    /**
     * Calculates pay with overtime: regular pay for the first 40 hours plus
     * 1.5 times the hourly rate for each hour beyond 40.
     *
     * @return the amount to pay
     */
    @Override
    public double calculatePay() {
        double regularHours = Math.min(getHoursWorked(), REGULAR_HOURS);
        double overtimeHours = Math.max(getHoursWorked() - REGULAR_HOURS, 0.0);
        return regularHours * getHourlyRate()
                + overtimeHours * getHourlyRate() * OVERTIME_MULTIPLIER;
    }
}
