/*
 ** Name:        AKAFARI TOUFIQ SIA
 * Student ID:  11336088
 * Question:    4 (Abstraction) - test program
 */

public class NotificationTest {

    public static void main(String[] args) {
        System.out.println("=== Question 4: Abstraction (Student Notification Service) ===\n");

        // A message of 184 characters, so it needs 2 SMS parts.
        String longText = "Dear student, registration closes on Friday. ".repeat(4).trim();

        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "Your DCIT 201 lab is moved to Friday."));
        service.add(new SmsNotification("0551234567", longText));
        service.add(new SmsNotification("12345", "This SMS has a bad phone number."));
        service.add(new EmailNotification("ama.mensah@st.ug.edu.gh", "Your results are ready."));
        service.add(new EmailNotification("kofi.at.ug.edu.gh", "This email has no @ sign."));
        service.add(new PushNotification("tok_abc123def456", "The library closes at 8pm today."));
        service.add(new PushNotification("tok_123", "This token is too short."));

        System.out.println("1) sendAll()");
        double total = service.sendAll();
        System.out.printf("%n2) Total cost of the valid notifications: GHS %.2f%n", total);

        System.out.println("\n3) scheduleAll(\"2026-12-20 09:00\")  (push is not Schedulable)");
        int count = service.scheduleAll("2026-12-20 09:00");
        System.out.println("   " + count + " notifications scheduled");

        System.out.println("\n4) SMS cost at the 160-character boundaries");
        int[] lengths = {1, 160, 161, 320, 321};
        for (int n : lengths) {
            SmsNotification sms = new SmsNotification("0241234567", "a".repeat(n));
            System.out.printf("   %3d chars -> GHS %.2f%n", n, sms.getCost());
        }

        System.out.println("\n5) Email address rules");
        String[] emails = {"a@b.com", "a@b", "@b.com", "a@.com", "a@b.", "a@@b.com"};
        for (String address : emails) {
            boolean ok = new EmailNotification(address, "Hi").isValidRecipient();
            System.out.printf("   %-10s -> %s%n", address, ok ? "valid" : "invalid");
        }

        System.out.println("\n6) Things that must FAIL");
        try {
            new SmsNotification("0241234567", "   ");
        } catch (IllegalArgumentException e) {
            System.out.println("   Empty message : " + e.getMessage());
        }
        try {
            service.add(null);
        } catch (IllegalArgumentException e) {
            System.out.println("   Null added    : " + e.getMessage());
        }

        // This line would NOT compile, because Notification is abstract.
        // Remove the // to see the compiler error:
        //   Notification n = new Notification("0241234567", "Hello");
    }
}
