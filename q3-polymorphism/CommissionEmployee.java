// Name: Louis Kwakye
// Student ID: 22462622
// Question 3: Polymorphism (Staff Payroll)

public class CommissionEmployee extends Employee {

    private double sales;
    private double rate; // for example 0.05 means 5%

    public CommissionEmployee(String name, String staffId, double baseSalary, double sales, double rate) {
        super(name, staffId, baseSalary);
        this.sales = sales;
        this.rate = rate;
    }

    public double getSales() {
        return sales;
    }

    @Override
    public double calculatePay() {
        return super.calculatePay() + sales * rate;
    }

    @Override
    public String getRole() {
        return "Commission";
    }
}
