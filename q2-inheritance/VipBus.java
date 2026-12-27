// Name: Louis Kwakye
// Student ID: 22462622
// Question 2: Inheritance (Transport Fares)

public class VipBus extends IntercityBus {

    private boolean hasWifi;

    public VipBus(String reg, int capacity, double baseFare, String company, boolean hasWifi) {
        super(reg, capacity, baseFare, company);
        this.hasWifi = hasWifi;
    }

    @Override
    public double calculateFare(double km) {
        return 1.5 * super.calculateFare(km);
    }

    @Override
    public String getDetails() {
        if (hasWifi) {
            return super.getDetails() + " | Wi-Fi: Yes";
        } else {
            return super.getDetails() + " | Wi-Fi: No";
        }
    }
}
