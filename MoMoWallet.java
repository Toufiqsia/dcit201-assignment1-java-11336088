/*
* Name:        AKAFARI TOUFIQ SIA
 * Student ID:  11336088
 * Question:    1 (Encapsulation) - MoMoWallet
 */

import java.util.Locale;

public class MoMoWallet {

    // The most a wallet can send out in one day (withdrawals + transfers).
    public static final double DAILY_LIMIT = 5000.0;

    // PRIVATE fields: code outside this class cannot read or change them.
    private String ownerName;
    private final String phoneNumber;   // final: set once, never changes
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        if (ownerName == null || ownerName.trim().isEmpty()) {
            throw new IllegalArgumentException("Owner name cannot be empty.");
        }
        if (!isValidPhone(phoneNumber)) {
            throw new IllegalArgumentException(
                    "Phone number must be 10 digits starting with 0, got: " + phoneNumber);
        }
        if (!isValidPin(pin)) {
            throw new IllegalArgumentException("PIN must be exactly 4 digits.");
        }
        this.ownerName = ownerName.trim();
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0.0;
    }

    // ---------- Validation helpers (private: only used inside this class) ----------

    private static boolean isValidPhone(String phone) {
        // "0" followed by exactly 9 digits. (\\d only matches 0-9 in Java.)
        return phone != null && phone.matches("0\\d{9}");
    }

    private static boolean isValidPin(String pin) {
        return pin != null && pin.matches("\\d{4}");
    }

    private static boolean isValidAmount(double amount) {
        // "!(amount > 0)" is also true for NaN, so NaN is rejected too.
        return amount > 0 && !Double.isInfinite(amount);
    }

    private boolean pinMatches(String attempt) {
        return pin.equals(attempt);   // safe even if attempt is null
    }

    // ---------- Actions: every change to the wallet goes through these ----------

    public boolean deposit(double amount) {
        if (!isValidAmount(amount)) {
            return false;
        }
        balance += amount;
        transactionCount++;
        return true;
    }

    public boolean withdraw(double amount, String pin) {
        if (!pinMatches(pin)) {
            return false;                                  // wrong PIN
        }
        if (!isValidAmount(amount)) {
            return false;                                  // 0 or negative
        }
        if (amount > balance) {
            return false;                                  // not enough money
        }
        if (withdrawnToday + amount > DAILY_LIMIT) {
            return false;                                  // would pass the daily limit
        }
        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;
        return true;
    }

    public boolean transfer(MoMoWallet to, double amount, String pin) {
        if (to == null || to == this) {
            return false;                                  // nobody, or ourselves
        }
        // Reuse our own withdraw() so the PIN, balance and daily-limit rules
        // are checked in ONE place only.
        if (!withdraw(amount, pin)) {
            return false;
        }
        // The amount was already validated by withdraw(), so deposit() will accept it.
        return to.deposit(amount);
    }

    public boolean changePin(String oldPin, String newPin) {
        if (!pinMatches(oldPin) || !isValidPin(newPin)) {
            return false;
        }
        this.pin = newPin;
        return true;
    }

    // ---------- Getters only (no setBalance, no getPin) ----------

    public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    /** 0241234567 becomes 024****567 (first 3 digits, 4 stars, last 3 digits). */
    public String getMaskedPhone() {
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
    }

    @Override
    public String toString() {
        // Locale.US makes sure the decimal separator is always a dot.
        return String.format(Locale.US, "%s (%s): GHS %.2f",
                ownerName, getMaskedPhone(), balance);
    }
}
