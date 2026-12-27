// Name: Louis Kwakye
// Student ID: 22462622
// Question 3: Polymorphism (Staff Payroll)

public class HourlyEmployee extends Employee {

    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
        super(name, staffId, 0); // no monthly salary, pay depends on hours
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    @Override
    public double calculatePay() {
        if (hoursWorked <= 160) {
            return hoursWorked * hourlyRate;
        } else {
            double extraHours = hoursWorked - 160;
            return 160 * hourlyRate + extraHours * hourlyRate * 1.5;
        }
    }

    @Override
    public String getRole() {
        return "Hourly";
    }
}
