/*
 * Name:        AKAFARI TOUFIQ SIA
 * Student ID:  11336088
 * Question:    4 (Abstraction) - NotificationService
 */

import java.util.ArrayList;
import java.util.List;

public class NotificationService {

    // The list is typed as the general idea (Notification), not SMS or Email.
    private final List<Notification> notifications = new ArrayList<>();

    public void add(Notification notification) {
        if (notification == null) {
            throw new IllegalArgumentException("Notification cannot be null.");
        }
        notifications.add(notification);
    }

    /** Sends everything, prints each result, and returns the cost of the VALID ones. */
    public double sendAll() {
        double totalCost = 0;
        for (Notification n : notifications) {
            System.out.println("   " + n.send());
            if (n.isValidRecipient()) {
                totalCost += n.getCost();
            }
        }
        return totalCost;
    }

    /** Schedules the valid notifications that CAN be scheduled. Returns how many were. */
    public int scheduleAll(String dateTime) {
        int count = 0;
        for (Notification n : notifications) {
            // Is it Schedulable? If yes, "s" is ready to use as a Schedulable.
            if (n instanceof Schedulable s && n.isValidRecipient()) {
                System.out.println("   " + s.schedule(dateTime));
                count++;
            }
        }
        return count;
    }
}
