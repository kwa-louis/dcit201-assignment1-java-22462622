// Name: Louis Kwakye
// Student ID: 22462622
// Question 2: Inheritance (Transport Fares)

public class IntercityBus extends Vehicle {

    private String company;

    public IntercityBus(String reg, int capacity, double baseFare, String company) {
        super(reg, capacity, baseFare);
        this.company = company;
    }

    public String getCompany() {
        return company;
    }

    // calculateFare() is not overridden, so the one in Vehicle is used

    @Override
    public String getDetails() {
        return super.getDetails() + " | Company: " + company;
    }
}
