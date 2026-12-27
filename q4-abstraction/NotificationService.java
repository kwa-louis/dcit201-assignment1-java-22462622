// Name: Louis Kwakye
// Student ID: 22462622
// Question 4: Abstraction (Student Notification Service)

import java.util.ArrayList;
import java.util.List;

public class NotificationService {

    private List<Notification> notifications = new ArrayList<>();

    public void add(Notification n) {
        notifications.add(n);
    }

    // prints each result and returns the total cost of the valid ones
    public double sendAll() {
        double total = 0;
        for (Notification n : notifications) {
            System.out.println(n.send());
            if (n.isValidRecipient()) {
                total = total + n.getCost();
            }
        }
        return total;
    }

    // only valid notifications that are Schedulable
    public void scheduleAll(String dateTime) {
        for (Notification n : notifications) {
            if (n.isValidRecipient() && n instanceof Schedulable s) {
                System.out.println(s.schedule(dateTime));
            }
        }
    }
}
