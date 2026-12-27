// Name: Louis Kwakye
// Student ID: 22462622
// Question 2: Inheritance (Transport Fares)

public class Taxi extends Vehicle {

    private boolean airConditioned;

    public Taxi(String reg, double baseFare, boolean airConditioned) {
        super(reg, 4, baseFare); // a taxi always has 4 seats
        this.airConditioned = airConditioned;
    }

    @Override
    public double calculateFare(double km) {
        double fare = super.calculateFare(km);
        if (airConditioned) {
            fare = fare * 1.20; // add 20%
        }
        return fare;
    }

    @Override
    public String getDetails() {
        if (airConditioned) {
            return super.getDetails() + " | A/C: Yes";
        } else {
            return super.getDetails() + " | A/C: No";
        }
    }
}
