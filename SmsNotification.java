/*
* Name:        AKAFARI TOUFIQ SIA
 * Student ID:  11336088
 * Question:    4 (Abstraction) - SmsNotification
 */

import java.util.Locale;

public class SmsNotification extends Notification implements Schedulable {

    private static final int CHARACTERS_PER_SMS = 160;
    private static final double COST_PER_SMS = 0.05;

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        return getRecipient().matches("0\\d{9}");   // 10 digits starting with 0
    }

    @Override
    public double getCost() {
        int length = getMessage().length();
        // Round UP: 1-160 chars = 1 SMS, 161-320 = 2 SMS, and so on.
        int parts = (length + CHARACTERS_PER_SMS - 1) / CHARACTERS_PER_SMS;
        return parts * COST_PER_SMS;
    }

    @Override
    public String schedule(String dateTime) {
        return String.format(Locale.US, "SMS to %s scheduled for %s", getRecipient(), dateTime);
    }
}
