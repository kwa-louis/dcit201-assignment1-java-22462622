// Name: Louis Kwakye
// Student ID: 22462622
// Question 3: Polymorphism (Staff Payroll)

public class Payroll {

    public static double totalPayroll(Employee[] staff) {
        double total = 0;
        for (Employee e : staff) {
            total = total + e.calculatePay();
        }
        return total;
    }

    // bonus of 10%
    public static double calculateBonus(Employee e) {
        return calculateBonus(e, 10);
    }

    // same method name but with a second parameter (overloading)
    // percent is a number like 15 for 15%
    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100;
    }

    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee h) {
            return h.getName() + " worked " + h.getHoursWorked() + " hours";
        } else if (e instanceof CommissionEmployee c) {
            return c.getName() + " sold goods worth GHS " + String.format("%.2f", c.getSales());
        } else {
            return e.getName() + " is on a fixed amount";
        }
    }
}
