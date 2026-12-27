// Name: Louis Kwakye
// Student ID: 22462622
// Question 3: Polymorphism (Staff Payroll) - test program

public class PayrollTest {

    public static void main(String[] args) {
        Employee[] staff = new Employee[4];
        staff[0] = new Employee("Akosua Owusu", "S001", 4500);
        staff[1] = new HourlyEmployee("Kwame Asante", "S002", 20, 170);
        staff[2] = new CommissionEmployee("Efua Addo", "S003", 2000, 15000, 0.05);
        staff[3] = new Intern("Yaw Darko", "S004");

        System.out.println("--- All staff ---");
        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.println("--- Total payroll ---");
        System.out.println("GHS " + String.format("%.2f", Payroll.totalPayroll(staff)));

        System.out.println("--- Bonus for " + staff[0].getName() + " ---");
        System.out.println("Default 10%: GHS " + String.format("%.2f", Payroll.calculateBonus(staff[0])));
        System.out.println("With 15%: GHS " + String.format("%.2f", Payroll.calculateBonus(staff[0], 15)));

        System.out.println("--- Descriptions ---");
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}
