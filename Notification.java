/*
 * Name:        AKAFARI TOUFIQ SIA
 * Student ID:  11336088
 * Question:    4 (Abstraction) - Notification
 */

import java.util.Locale;

public abstract class Notification {

    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        if (recipient == null) {
            throw new IllegalArgumentException("Recipient cannot be null.");
        }
        if (message == null || message.trim().isEmpty()) {
            throw new IllegalArgumentException("Message cannot be empty.");
        }
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    // Each channel (SMS, email, push) must answer these in its own way.
    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    /**
     * The sending steps are the same for every channel, so they are written
     * once, here. "final" stops any subclass from changing them.
     */
    public final String send() {
        if (!isValidRecipient()) {
            return "FAILED  [" + getChannel() + "] Invalid recipient: " + recipient;
        }

        // Show at most the first 30 characters, then ... if there is more.
        String preview = message.length() > 30
                ? message.substring(0, 30) + "..."
                : message;

        return String.format(Locale.US, "SENT    [%s] to %s | \"%s\" | Cost: GHS %.2f",
                getChannel(), recipient, preview, getCost());
    }
}
