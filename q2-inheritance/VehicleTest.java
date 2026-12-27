// Name: Louis Kwakye
// Student ID: 22462622
// Question 2: Inheritance (Transport Fares) - test program

public class VehicleTest {

    public static void main(String[] args) {
        Vehicle[] vehicles = new Vehicle[6];
        vehicles[0] = new Vehicle("GR-1234-24", 15, 5.0);
        vehicles[1] = new Trotro("GT-2020-23", 15, 3.0, "Madina - Circle");
        vehicles[2] = new Taxi("GW-4545-22", 10.0, true);
        vehicles[3] = new Taxi("GE-7878-21", 10.0, false);
        vehicles[4] = new IntercityBus("AS-9090-24", 50, 40.0, "STC");
        vehicles[5] = new VipBus("GN-1111-25", 30, 40.0, "VIP Jeoun", true);

        double km = 20;

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.println("Fare for " + km + " km: GHS " + String.format("%.2f", v.calculateFare(km)));
            System.out.println();
        }
    }
}
