/*
* Name:        AKAFARI TOUFIQ SIA
 * Student ID:  11336088
 * Question:    1 (Encapsulation) - test program
 */

public class WalletTest {

    // Prints one line per test: what we tried, and whether it was accepted.
    private static void show(String what, boolean result) {
        System.out.printf("   %-52s -> %s%n", what, result ? "OK (true)" : "REJECTED (false)");
    }

    public static void main(String[] args) {
        System.out.println("=== Question 1: Encapsulation (MoMoWallet) ===\n");

        MoMoWallet ama  = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0551234567", "4321");
        System.out.println("Created:\n   " + ama + "\n   " + kofi + "\n");

        System.out.println("1) Deposits");
        show("Ama deposits 3000", ama.deposit(3000));
        show("Ama deposits 0", ama.deposit(0));
        show("Ama deposits -50", ama.deposit(-50));

        System.out.println("\n2) Withdrawals");
        show("Ama withdraws 500 with WRONG pin (9999)", ama.withdraw(500, "9999"));
        show("Ama withdraws 500 with the right pin", ama.withdraw(500, "1234"));
        show("Ama withdraws 0", ama.withdraw(0, "1234"));

        System.out.println("\n3) Transfers");
        show("Ama sends 1000 to Kofi", ama.transfer(kofi, 1000, "1234"));
        show("Ama sends to nobody (null)", ama.transfer(null, 100, "1234"));
        show("Ama sends to herself", ama.transfer(ama, 100, "1234"));
        show("Ama sends 100 to Kofi with wrong pin", ama.transfer(kofi, 100, "0000"));
        System.out.println("   After the transfer:  " + ama + "  |  " + kofi);

        System.out.println("\n4) Withdrawal larger than the balance");
        show("Ama withdraws 10000 (she has " + ama.getBalance() + ")", ama.withdraw(10000, "1234"));

        System.out.println("\n5) PIN change");
        show("Change pin with wrong old pin", ama.changePin("0000", "5678"));
        show("Change pin to '12' (not 4 digits)", ama.changePin("1234", "12"));
        show("Change pin to 'abcd'", ama.changePin("1234", "abcd"));
        show("Change pin 1234 -> 5678", ama.changePin("1234", "5678"));
        show("Ama withdraws 500 with the OLD pin (1234)", ama.withdraw(500, "1234"));
        show("Ama withdraws 500 with the NEW pin (5678)", ama.withdraw(500, "5678"));

        System.out.println("\n6) Daily limit (GHS " + MoMoWallet.DAILY_LIMIT + ")");
        ama.deposit(9000);   // give her plenty of money so only the LIMIT can stop her
        System.out.println("   Ama has sent out 2000 so far today (500 + 1000 transfer + 500).");
        show("Ama withdraws 4000 (total would be 6000)", ama.withdraw(4000, "5678"));
        show("Ama withdraws 3000 (total is exactly 5000)", ama.withdraw(3000, "5678"));
        show("Ama withdraws 1 more", ama.withdraw(1, "5678"));
        show("Ama transfers 1 to Kofi (limit also applies)", ama.transfer(kofi, 1, "5678"));

        System.out.println("\n7) Invalid wallets are caught");
        String[][] bad = {
                {"Bad Phone", "12345", "1234"},
                {"No Zero", "1234567890", "1234"},
                {"Letters", "024123456a", "1234"},
                {"Bad Pin", "0241234567", "12345"},
        };
        for (String[] b : bad) {
            try {
                new MoMoWallet(b[0], b[1], b[2]);
                System.out.println("   Accepted (this should not happen!): " + b[0]);
            } catch (IllegalArgumentException e) {
                System.out.println("   Caught: " + e.getMessage());
            }
        }

        // These lines would NOT compile, because the fields are private.
        // Remove the // to see the compiler stop you:
        //   ama.balance = 1000000;
        //   System.out.println(ama.pin);

        System.out.println("\n8) Final state");
        System.out.println("   " + ama + "   [transactions: " + ama.getTransactionCount() + "]");
        System.out.println("   " + kofi + "   [transactions: " + kofi.getTransactionCount() + "]");
    }
}
