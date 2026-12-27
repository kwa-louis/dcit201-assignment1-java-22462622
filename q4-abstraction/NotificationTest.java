// Name: Louis Kwakye
// Student ID: 22462622
// Question 4: Abstraction (Student Notification Service) - test program

public class NotificationTest {

    public static void main(String[] args) {
        String longMessage = "Dear student, the end of semester examination timetable has been published. "
                + "Please check your exam dates, times and venues on the student portal. "
                + "Report any clash to the examinations office before Friday.";
        System.out.println("Long SMS has " + longMessage.length() + " characters");

        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "Lecture moved to 2pm"));
        service.add(new SmsNotification("0209876543", longMessage));
        service.add(new EmailNotification("ama@st.ug.edu.gh", "Your assignment has been marked. Check Sakai."));
        service.add(new PushNotification("tok_abc12345", "Library closes at 10pm"));

        // these ones have invalid recipients
        service.add(new SmsNotification("12345", "This should fail"));
        service.add(new EmailNotification("ama.gmail", "This should fail"));
        service.add(new PushNotification("tok_1", "This should fail"));

        System.out.println("--- Send all ---");
        double total = service.sendAll();
        System.out.println("Total cost: GHS " + String.format("%.2f", total));

        System.out.println("--- Schedule all ---");
        service.scheduleAll("2027-01-15 08:00");
    }
}
