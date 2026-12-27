// Name: Louis Kwakye
// Student ID: 22462622
// Question 3: Polymorphism (Staff Payroll)

public class Intern extends Employee {

    public Intern(String name, String staffId) {
        super(name, staffId, 1200); // fixed stipend
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}
