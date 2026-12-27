// Name: Louis Kwakye
// Student ID: 22462622
// Question 4: Abstraction (Student Notification Service)

// this one is not Schedulable
public class PushNotification extends Notification {

    public PushNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Push";
    }

    @Override
    public boolean isValidRecipient() {
        return getRecipient().startsWith("tok_") && getRecipient().length() >= 12;
    }

    @Override
    public double getCost() {
        return 0;
    }
}
