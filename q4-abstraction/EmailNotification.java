// Name: Louis Kwakye
// Student ID: 22462622
// Question 4: Abstraction (Student Notification Service)

public class EmailNotification extends Notification implements Schedulable {

    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {
        int at = getRecipient().indexOf("@");
        if (at == -1) {
            return false; // there is no @
        }
        // look for a . starting from the @
        int dot = getRecipient().indexOf(".", at);
        return dot != -1;
    }

    @Override
    public double getCost() {
        return 0;
    }

    @Override
    public String schedule(String dateTime) {
        return "Email to " + getRecipient() + " scheduled for " + dateTime;
    }
}
