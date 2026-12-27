import java.util.ArrayList;
import java.util.List;

public class NotificationService {

    private final List<Notification> notifications = new ArrayList<>();

    public void add(Notification n) {
        if (n != null) {
            notifications.add(n);
        }
    }

    // Prints every result, returns the cost of the valid notifications only
    public double sendAll() {
        double total = 0;
        for (Notification n : notifications) {
            System.out.println(n.send());
            if (n.isValidRecipient()) {
                total += n.getCost();
            }
        }
        return total;
    }

    // Schedules only valid notifications that are also Schedulable
    public void scheduleAll(String dateTime) {
        for (Notification n : notifications) {
            if (n.isValidRecipient() && n instanceof Schedulable s) {
                System.out.println(s.schedule(dateTime));
            }
        }
    }
}
