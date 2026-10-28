package org.howard.edu.lsp.midterm.inheritance;

/**
 * A part-time employee, paid the hourly rate for every hour worked with no
 * overtime.
 *
 * @author Avion Hicks
 */
public class PartTimeEmployee extends Employee {

    /**
     * Creates a part-time employee.
     *
     * @param hoursWorked the hours worked in the pay period
     * @param hourlyRate the pay per hour
     */
    public PartTimeEmployee(double hoursWorked, double hourlyRate) {
        super(hoursWorked, hourlyRate);
    }

    /**
     * Calculates straight hourly pay: hours worked times the hourly rate.
     *
     * @return the amount to pay
     */
    @Override
    public double calculatePay() {
        return getHoursWorked() * getHourlyRate();
    }
}
