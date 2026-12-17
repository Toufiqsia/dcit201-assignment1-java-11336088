# DCIT 201 – Assignment 1: Object-Oriented Programming in Java

| | |
|---|---|
| **Full name** | AKAFARI TOUFIQ SIA |
| **Student ID** | 11336088 |
| **Repository** | https://github.com/Toufiqsia/dcit201-assignment1-java-11336088 |

This project has four small Java programs, one for each pillar of object-oriented programming:

| Folder | Pillar | Idea in one line |
|---|---|---|
| `q1-encapsulation` | Encapsulation | Keep data private and let methods guard it |
| `q2-inheritance` | Inheritance | Subclasses reuse and extend a parent class |
| `q3-polymorphism` | Polymorphism | One loop, many kinds of objects, each doing its own thing |
| `q4-abstraction` | Abstraction | Depend on the general idea, not on the details |

There are no `package` statements. Each question compiles and runs on its own, and a `.gitignore` file keeps the compiled `*.class` files out of the repository.

---

## How to run

You need a **JDK 16 or newer** (Question 3 uses pattern matching for `instanceof`, which arrived in Java 16; I tested with Java 21). Check with `javac -version`.
Open a terminal in the project folder, then:

```bash
cd q1-encapsulation && javac *.java && java WalletTest       && cd ..
cd q2-inheritance   && javac *.java && java VehicleTest      && cd ..
cd q3-polymorphism  && javac *.java && java PayrollTest      && cd ..
cd q4-abstraction   && javac *.java && java NotificationTest && cd ..
```

```
.
├── .gitignore                (contains *.class)
├── README.md
├── q1-encapsulation/   MoMoWallet.java, WalletTest.java
├── q2-inheritance/     Vehicle.java, Trotro.java, Taxi.java, IntercityBus.java, VipBus.java, VehicleTest.java
├── q3-polymorphism/    Employee.java, HourlyEmployee.java, CommissionEmployee.java, Intern.java,
│                       Payroll.java, PayrollTest.java
└── q4-abstraction/     Notification.java, Schedulable.java, SmsNotification.java, EmailNotification.java,
                        PushNotification.java, NotificationService.java, NotificationTest.java
```

---

## Question 1: Encapsulation (Mobile Money Wallet)

**Run:** `cd q1-encapsulation && javac *.java && java WalletTest`

**Output**

```text
=== Question 1: Encapsulation (MoMoWallet) ===

Created:
   Ama Mensah (024****567): GHS 0.00
   Kofi Boateng (055****567): GHS 0.00

1) Deposits
   Ama deposits 3000                                    -> OK (true)
   Ama deposits 0                                       -> REJECTED (false)
   Ama deposits -50                                     -> REJECTED (false)

2) Withdrawals
   Ama withdraws 500 with WRONG pin (9999)              -> REJECTED (false)
   Ama withdraws 500 with the right pin                 -> OK (true)
   Ama withdraws 0                                      -> REJECTED (false)

3) Transfers
   Ama sends 1000 to Kofi                               -> OK (true)
   Ama sends to nobody (null)                           -> REJECTED (false)
   Ama sends to herself                                 -> REJECTED (false)
   Ama sends 100 to Kofi with wrong pin                 -> REJECTED (false)
   After the transfer:  Ama Mensah (024****567): GHS 1500.00  |  Kofi Boateng (055****567): GHS 1000.00

4) Withdrawal larger than the balance
   Ama withdraws 10000 (she has 1500.0)                 -> REJECTED (false)

5) PIN change
   Change pin with wrong old pin                        -> REJECTED (false)
   Change pin to '12' (not 4 digits)                    -> REJECTED (false)
   Change pin to 'abcd'                                 -> REJECTED (false)
   Change pin 1234 -> 5678                              -> OK (true)
   Ama withdraws 500 with the OLD pin (1234)            -> REJECTED (false)
   Ama withdraws 500 with the NEW pin (5678)            -> OK (true)

6) Daily limit (GHS 5000.0)
   Ama has sent out 2000 so far today (500 + 1000 transfer + 500).
   Ama withdraws 4000 (total would be 6000)             -> REJECTED (false)
   Ama withdraws 3000 (total is exactly 5000)           -> OK (true)
   Ama withdraws 1 more                                 -> REJECTED (false)
   Ama transfers 1 to Kofi (limit also applies)         -> REJECTED (false)

7) Invalid wallets are caught
   Caught: Phone number must be 10 digits starting with 0, got: 12345
   Caught: Phone number must be 10 digits starting with 0, got: 1234567890
   Caught: Phone number must be 10 digits starting with 0, got: 024123456a
   Caught: PIN must be exactly 4 digits.

8) Final state
   Ama Mensah (024****567): GHS 7000.00   [transactions: 6]
   Kofi Boateng (055****567): GHS 1000.00   [transactions: 1]
```

### In your README: why no `setBalance()` and no `getPin()`?

**No `setBalance()`.** A setter would let any code in the program say "the balance is now GHS 1,000,000" with no deposit, no PIN, and no rules. The balance should only change in ways that make sense, and the only such ways are `deposit()`, `withdraw()` and `transfer()`. Each of them checks the rules first (a positive amount, the right PIN, enough money, the daily limit) and updates the transaction count at the same time.

**No `getPin()`.** The PIN is a secret. If there were a getter, any part of the program (or a careless or dishonest programmer) could read everyone's PIN, print it in a log, or send it somewhere. The wallet never needs to *show* the PIN. It only needs to *check* a PIN someone types in, and it does that privately with `withdraw()` and `changePin()`.

**What could go wrong if `balance` were `public`?** Anyone could write `wallet.balance = 1000000;` and create money from nothing, or set it to a negative number. They could also skip the PIN check, the daily limit and the transaction count, so the numbers no longer match what really happened. And if I later changed how the balance is stored (for example, to a more exact type), every piece of outside code that touched it directly would break. With a private field, I can change the inside of the class freely, and the rules can never be bypassed.

*(A real payment system would store money as whole pesewas or with `BigDecimal`, because `double` can have tiny rounding errors. I used `double` because the question asks for it.)*

---

## Question 2: Inheritance (Transport Fares)

**Run:** `cd q2-inheritance && javac *.java && java VehicleTest`

**Output**

```text
=== Question 2: Inheritance (Transport Fares) ===

Fares for a 20.0 km trip:

Reg: GR-1234-24 | Capacity: 15 | Route: Circle - Madina
   Fare: GHS 18.00

Reg: GT-5678-24 | Capacity: 4 | A/C: Yes
   Fare: GHS 48.00

Reg: AS-4321-24 | Capacity: 60 | Company: OA Travel
   Fare: GHS 60.00

Reg: GW-8765-24 | Capacity: 45 | Company: VIP Jeoun | Wi-Fi: Yes
   Fare: GHS 90.00

Extra checks
   Reg: GT-1111-24 | Capacity: 4 | A/C: No
   Taxi without A/C, 20 km: GHS 40.00 (no 20% extra)
   Plain Vehicle, 20 km: GHS 35.00 (base + 1.50 x km)
   VIP bus is an IntercityBus? true
   Registration via final getter: GW-8765-24
   Negative distance rejected: Distance cannot be negative.
   Empty registration rejected: Registration number cannot be empty.
```

### In your README: class hierarchy

```text
Vehicle                      registrationNumber, capacity, baseFare, calculateFare(), getDetails()
 ├── Trotro                  + route          (fare: base + 0.80 x km)
 ├── Taxi                    + airConditioned (capacity always 4; fare +20% if A/C)
 └── IntercityBus            + company        (uses Vehicle's calculateFare unchanged)
      └── VipBus             + hasWifi        (fare: 1.5 x IntercityBus fare)
```

### In my README: overriding `getRegistrationNumber()` in `Taxi`

I added this method to `Taxi`:

```java
@Override
public String getRegistrationNumber() {
    return "hacked";
}
```

The compiler refused:

```text
Taxi.java:22: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

**Explanation:** In `Vehicle`, the method is declared `public final String getRegistrationNumber()`. The keyword `final` on a method means "this is the last version; no subclass may replace it". The compiler therefore stops `Taxi` from changing what it does. That makes sense here: a registration number identifies a vehicle, and a subclass should not be able to report a different one. (I removed the experiment afterwards, so the submitted code compiles.)

---

## Question 3: Polymorphism (Staff Payroll)

**Run:** `cd q3-polymorphism && javac *.java && java PayrollTest`

**Output**

```text
=== Question 3: Polymorphism (Staff Payroll) ===

1) Every employee (same loop, different pay rules)
   [EMP001] Efua Addo      Salaried   GHS   4500.00
   [EMP002] Kojo Danso     Hourly     GHS   3500.00
   [EMP003] Abena Owusu    Commission GHS   4500.00
   [EMP004] Yaw Mensah     Intern     GHS   1200.00

2) Total payroll: GHS 13700.00

3) Bonus for Abena Owusu (pay GHS 4500.0)
   calculateBonus(e)        -> GHS 450.00  (default 10%)
   calculateBonus(e, 15.0)  -> GHS 675.00

4) describe() for every employee
   Efua Addo is paid a fixed amount.
   Kojo Danso worked 170.0 hours.
   Abena Owusu sold GHS 50000.00 worth of goods.
   Yaw Mensah is paid a fixed amount.

5) Overtime edge cases (rate GHS 20/hour)
   100 hours -> GHS 2000.00
   160 hours -> GHS 3200.00
   161 hours -> GHS 3230.00
   200 hours -> GHS 4400.00

6) Bad input is rejected
   Negative hours : Rate and hours cannot be negative.
   Rate of 5 (500%): Commission rate must be between 0 and 1 (0.05 = 5%).
```

### In my README: compile-time and run-time polymorphism

**Compile-time polymorphism (method overloading).** The two `Payroll.calculateBonus` methods share a name but have different parameters: `calculateBonus(Employee e)` and `calculateBonus(Employee e, double percent)`. The **compiler** decides which one to call by looking at the arguments in the source code, before the program runs.

**Run-time polymorphism (method overriding).** `calculatePay()` and `getRole()` are written in `Employee` and **overridden** in `HourlyEmployee`, `CommissionEmployee` and `Intern`. Whenever the code calls `e.calculatePay()`, `e.getRole()` or `toString()` through an `Employee` variable (in `Payroll.totalPayroll()`, in `Employee.toString()` and in the loop in `PayrollTest`), the **JVM** decides *while the program runs* which version to use. This is called dynamic dispatch.

**Why each employee prints the correct role even though the array is `Employee[]`:** The array type only tells the compiler *which methods are allowed* to be called (those of `Employee`). It does not decide which version *runs*. That depends on the **real object** stored in the array slot. A slot holding a `HourlyEmployee` object runs `HourlyEmployee.getRole()` and prints "Hourly". Because `Employee.toString()` calls `getRole()` and `calculatePay()` instead of reading the fields, it also picks up each subclass's version, so I wrote `toString()` only once.

*(`describe()` uses `instanceof` pattern matching. That is a run-time type **check**, not polymorphism by itself, but it is useful when only one subclass has something extra, like hours worked.)*

---

## Question 4: Abstraction (Student Notification Service)

**Run:** `cd q4-abstraction && javac *.java && java NotificationTest`

**Output**

```text
=== Question 4: Abstraction (Student Notification Service) ===

1) sendAll()
   SENT    [SMS] to 0241234567 | "Your DCIT 201 lab is moved to ..." | Cost: GHS 0.05
   SENT    [SMS] to 0551234567 | "Dear student, registration clo..." | Cost: GHS 0.10
   FAILED  [SMS] Invalid recipient: 12345
   SENT    [EMAIL] to ama.mensah@st.ug.edu.gh | "Your results are ready." | Cost: GHS 0.00
   FAILED  [EMAIL] Invalid recipient: kofi.at.ug.edu.gh
   SENT    [PUSH] to tok_abc123def456 | "The library closes at 8pm toda..." | Cost: GHS 0.00
   FAILED  [PUSH] Invalid recipient: tok_123

2) Total cost of the valid notifications: GHS 0.15

3) scheduleAll("2026-12-20 09:00")  (push is not Schedulable)
   SMS to 0241234567 scheduled for 2026-12-20 09:00
   SMS to 0551234567 scheduled for 2026-12-20 09:00
   Email to ama.mensah@st.ug.edu.gh scheduled for 2026-12-20 09:00
   3 notifications scheduled

4) SMS cost at the 160-character boundaries
     1 chars -> GHS 0.05
   160 chars -> GHS 0.05
   161 chars -> GHS 0.10
   320 chars -> GHS 0.10
   321 chars -> GHS 0.15

5) Email address rules
   a@b.com    -> valid
   a@b        -> invalid
   @b.com     -> invalid
   a@.com     -> invalid
   a@b.       -> invalid
   a@@b.com   -> invalid

6) Things that must FAIL
   Empty message : Message cannot be empty.
   Null added    : Notification cannot be null.
```

### In my README: `new Notification(...)`

I tried this line in `main`:

```java
Notification n = new Notification("0241234567", "Hello");
```

The compiler said:

```text
NotificationTest.java:60: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hello");
                         ^
1 error
```

**Explanation:** `Notification` is declared `abstract` and has abstract methods (`getChannel()`, `isValidRecipient()`, `getCost()`) with no body. An object made from it would have no idea how to do those jobs, so Java does not allow it. You can only create objects of a **concrete** subclass (`SmsNotification`, `EmailNotification` or `PushNotification`) that fills in every abstract method. The line is left in the file as a comment so the code compiles.

### In your README: why `Notification` is an abstract class but `Schedulable` is an interface

- **`Notification` is an abstract class** because SMS, email and push messages **are kinds of** notification, and they share real **state and code**: the `recipient` and `message` fields, the getters, and the whole `send()` procedure. An abstract class can hold all of that, and still force each channel to supply its own `getChannel()`, `isValidRecipient()` and `getCost()`.
- **`Schedulable` is an interface** because scheduling is an **ability** that only *some* notifications have. SMS and email can be scheduled, but push cannot. An interface is a promise ("I can `schedule()`") with no stored data. A class can only extend **one** parent class but can implement **many** interfaces, so SMS and email can say "I am a Notification **and** I am Schedulable". This also means `scheduleAll()` can use `instanceof Schedulable` to pick out exactly the notifications that have this ability, without caring about their channel.

---

## Statement on the use of AI tools

I used various known to explain OOP concepts, plan designs, create test checklists, and explain errors. I wrote the code myself
