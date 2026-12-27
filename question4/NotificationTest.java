public class NotificationTest {

    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        // SMS: valid short, invalid number, 400 characters, exactly 160 characters
        service.add(new SmsNotification("0241234567", "Exam timetable is out. Check the portal."));
        service.add(new SmsNotification("12345", "This SMS has an invalid number."));
        service.add(new SmsNotification("0201234567", "Reminder: ".repeat(40)));
        service.add(new SmsNotification("0551234567", "A".repeat(160)));

        // Email: valid and invalid
        service.add(new EmailNotification("ama@university.edu.gh", "Your fee statement is attached."));
        service.add(new EmailNotification("kofi.university.edu.gh", "This email has no @."));

        // Push: valid and invalid
        service.add(new PushNotification("tok_a1b2c3d4e5f6", "Library closes at 9pm today."));
        service.add(new PushNotification("tok_123", "This token is too short."));

        System.out.println("--- sendAll() ---");
        double total = service.sendAll();
        System.out.printf("%nTotal cost of valid notifications: GHS %.2f%n", total);

        System.out.println("\n--- scheduleAll() ---");
        service.scheduleAll("2026-12-21 08:00");
    }
}
