// Name: Louis Kwakye
// Student ID: 22462622
// Question 4: Abstraction (Student Notification Service)

public class SmsNotification extends Notification implements Schedulable {

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        // 10 digits starting with 0
        return getRecipient().matches("0[0-9]{9}");
    }

    @Override
    public double getCost() {
        int length = getMessage().length();
        int parts = length / 160;
        if (length % 160 != 0) {
            parts++; // the left over characters count as one more part
        }
        return parts * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return "SMS to " + getRecipient() + " scheduled for " + dateTime;
    }
}
