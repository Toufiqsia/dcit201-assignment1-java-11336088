/*
 * Name:        AKAFARI TOUFIQ SIA
 * Student ID:  11336088
 * Question:    4 (Abstraction) - EmailNotification
 */

public class EmailNotification extends Notification implements Schedulable {

    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "EMAIL";
    }

    @Override
    public boolean isValidRecipient() {
        String address = getRecipient();
        int at = address.indexOf('@');

        if (at <= 0 || at != address.lastIndexOf('@')) {
            return false;                      // need exactly one @, with text before it
        }
        int dot = address.indexOf('.', at + 1);   // a "." somewhere AFTER the @
        // The dot must have some text between it and the @, and some text after it.
        return dot > at + 1 && dot < address.length() - 1;
    }

    @Override
    public double getCost() {
        return 0.0;   // email is free
    }

    @Override
    public String schedule(String dateTime) {
        return "Email to " + getRecipient() + " scheduled for " + dateTime;
    }
}
