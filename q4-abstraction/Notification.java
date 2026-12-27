// Name: Louis Kwakye
// Student ID: 22462622
// Question 4: Abstraction (Student Notification Service)

public abstract class Notification {

    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    // each type of notification must write its own version of these
    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    public final String send() {
        if (!isValidRecipient()) {
            return "FAILED: invalid " + getChannel() + " recipient " + recipient;
        }

        String shortMessage = message;
        if (message.length() > 30) {
            shortMessage = message.substring(0, 30) + "...";
        }

        return getChannel() + " to " + recipient + ": " + shortMessage
                + " (Cost: GHS " + String.format("%.2f", getCost()) + ")";
    }
}
