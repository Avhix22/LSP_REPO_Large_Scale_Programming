package org.howard.edu.lsp.midterm.inheritance;

/**
 * An employee who is paid by the hour. Each kind of employee is a subclass
 * that overrides {@link #calculatePay()} with its own pay rule, so callers can
 * compute pay for any employee without checking its type.
 *
 * @author Avion Hicks
 */
public abstract class Employee {

    /** Hours worked in the pay period; assumed nonnegative. */
    private final double hoursWorked;

    /** Pay per hour; assumed nonnegative. */
    private final double hourlyRate;

    /**
     * Creates an employee with the given hours and hourly rate.
     *
     * @param hoursWorked the hours worked in the pay period
     * @param hourlyRate the pay per hour
     */
    protected Employee(double hoursWorked, double hourlyRate) {
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    /**
     * Returns the hours worked in the pay period.
     *
     * @return the hours worked
     */
    public double getHoursWorked() {
        return hoursWorked;
    }

    /**
     * Returns the pay per hour.
     *
     * @return the hourly rate
     */
    public double getHourlyRate() {
        return hourlyRate;
    }

    /**
     * Calculates this employee's pay for the pay period.
     *
     * @return the amount to pay
     */
    public abstract double calculatePay();
}
