/*
 * Name:        AKAFARI TOUFIQ SIA
 * Student ID:  11336088
 * Question:    4 (Abstraction) - PushNotification
 */

// Not Schedulable on purpose: push notifications are sent straight away.
public class PushNotification extends Notification {

    public PushNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "PUSH";
    }

    @Override
    public boolean isValidRecipient() {
        String token = getRecipient();
        return token.startsWith("tok_") && token.length() >= 12;
    }

    @Override
    public double getCost() {
        return 0.0;   // push is free
    }
}
