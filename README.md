# DCIT 201 Assignment 1 - OOP Principles in Java

- **Name:** LOUIS KWAKYE
- **Student ID:** 22462622
- **Repository:** https://github.com/kwa-louis/dcit201-assignment1-java-22462622

## How to run

You need Java 16 or newer. Each question is in its own folder. Start from the top folder of the repository each time.

| Question | Commands |
|---|---|
| Q1 | `cd q1-encapsulation` then `javac *.java` then `java WalletTest` |
| Q2 | `cd q2-inheritance` then `javac *.java` then `java VehicleTest` |
| Q3 | `cd q3-polymorphism` then `javac *.java` then `java PayrollTest` |
| Q4 | `cd q4-abstraction` then `javac *.java` then `java NotificationTest` |

## Question 1: Encapsulation

### Output

```
--- Deposits ---
Deposit 8000 (valid): true
Deposit -50 (invalid): false
Deposit 0 (invalid): false
--- Withdrawals ---
Withdraw 500 with wrong PIN: false
Withdraw 0 (invalid): false
Withdraw 1000 with correct PIN: true
Balance now: 7000.0
--- Transfers ---
Transfer 1500 to Kofi: true
Transfer to same wallet: false
Transfer to null: false
Ama balance: 5500.0
Kofi balance: 1500.0
--- Limits ---
Kofi withdraws 9000 (more than balance): false
Ama withdraws 3000 (breaks daily limit): false
Ama withdraws 2500 (exactly at the limit): true
--- PIN change ---
Change PIN with wrong old PIN: false
Change PIN to 12 (not 4 digits): false
Change PIN to 5678: true
Withdraw 200 with old PIN: false
Withdraw 200 with new PIN: true
--- Invalid wallets ---
Error caught: Phone number must be 10 digits starting with 0
Error caught: PIN must be exactly 4 digits
--- Final wallets ---
Ama Mensah (024****567): GHS 3000.00
Transactions: 4
Kofi Boateng (020****543): GHS 1300.00
Transactions: 2
```

### Why there is no setBalance() and no getPin()

There is no `setBalance()` because the balance should only change through `deposit()`, `withdraw()` and `transfer()`. Those methods check the rules first. With a `setBalance()`, anyone could change the money without a PIN.

There is no `getPin()` because the PIN is secret. Other classes do not need to see it. The wallet only needs to compare the PIN it is given with the one it stores.

If `balance` were public, any class could write `wallet.balance = 1000000;` or make it negative. The PIN and the daily limit would be skipped, and the transaction count would be wrong because it would not go up.

## Question 2: Inheritance

### Output

```
Reg: GR-1234-24 | Capacity: 15
Fare for 20.0 km: GHS 35.00

Reg: GT-2020-23 | Capacity: 15 | Route: Madina - Circle
Fare for 20.0 km: GHS 19.00

Reg: GW-4545-22 | Capacity: 4 | A/C: Yes
Fare for 20.0 km: GHS 48.00

Reg: GE-7878-21 | Capacity: 4 | A/C: No
Fare for 20.0 km: GHS 40.00

Reg: AS-9090-24 | Capacity: 50 | Company: STC
Fare for 20.0 km: GHS 70.00

Reg: GN-1111-25 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20.0 km: GHS 105.00
```

### Class hierarchy

```
Vehicle
 |-- Trotro
 |-- Taxi
 |-- IntercityBus
      |-- VipBus
```

### Overriding getRegistrationNumber() in Taxi

I added this to `Taxi` to test it, then removed it:

```java
@Override
public String getRegistrationNumber() {
    return "TAXI";
}
```

Compiler error:

```
Taxi.java:34: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

`getRegistrationNumber()` is marked `final` in `Vehicle`. A final method can be inherited and called, but a subclass is not allowed to change it. This means no vehicle type can return a fake registration number.

## Question 3: Polymorphism

### Output

```
--- All staff ---
S001 | Akosua Owusu | Salaried | GHS 4500.00
S002 | Kwame Asante | Hourly | GHS 3500.00
S003 | Efua Addo | Commission | GHS 2750.00
S004 | Yaw Darko | Intern | GHS 1200.00
--- Total payroll ---
GHS 11950.00
--- Bonus for Akosua Owusu ---
Default 10%: GHS 450.00
With 15%: GHS 675.00
--- Descriptions ---
Akosua Owusu is on a fixed amount
Kwame Asante worked 170.0 hours
Efua Addo sold goods worth GHS 15000.00
Yaw Darko is on a fixed amount
```

### Compile-time and run-time polymorphism

**Compile-time:** the two `calculateBonus` methods in `Payroll`. They have the same name but different parameters (overloading). The compiler picks which one to call by looking at the arguments.

**Run-time:** `calculatePay()` and `getRole()`, which are overridden in the subclasses. Java picks which version to run while the program is running. This happens in `totalPayroll()` and in `toString()`.

### Why each employee prints the correct role

The array type is `Employee[]`, but the objects inside are still `HourlyEmployee`, `CommissionEmployee` and `Intern` objects. When `toString()` calls `getRole()`, Java looks at the real type of the object, not the type of the array. So an intern runs the `getRole()` in `Intern` and prints "Intern".

## Question 4: Abstraction

### Output

```
Long SMS has 204 characters
--- Send all ---
SMS to 0241234567: Lecture moved to 2pm (Cost: GHS 0.05)
SMS to 0209876543: Dear student, the end of semes... (Cost: GHS 0.10)
Email to ama@st.ug.edu.gh: Your assignment has been marke... (Cost: GHS 0.00)
Push to tok_abc12345: Library closes at 10pm (Cost: GHS 0.00)
FAILED: invalid SMS recipient 12345
FAILED: invalid Email recipient ama.gmail
FAILED: invalid Push recipient tok_1
Total cost: GHS 0.15
--- Schedule all ---
SMS to 0241234567 scheduled for 2027-01-15 08:00
SMS to 0209876543 scheduled for 2027-01-15 08:00
Email to ama@st.ug.edu.gh scheduled for 2027-01-15 08:00
```

### Trying new Notification(...)

I added this line to `main` to test it, then removed it:

```java
Notification n = new Notification("0241234567", "Hello");
```

Compiler error:

```
NotificationTest.java:14: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hello");
                         ^
1 error
```

`Notification` is abstract, so it is not complete. It has methods like `getCost()` with no body, and Java would not know what to run if we called them. We have to create a subclass such as `SmsNotification`, which has written all the methods.

### Why Notification is an abstract class and Schedulable is an interface

`Notification` is an abstract class because all notifications share real code and data: the `recipient` and `message` fields, the constructor and the `send()` method. It says what the object **is**.

`Schedulable` is an interface because it only says what an object **can do**. It has no fields and no shared code. Only SMS and email can be scheduled, so only those two implement it. A class can extend only one class, but it can also implement interfaces.

## AI use statement

I used Claude (an AI tool). It help me remove some mistakes

I ran all four programs on my own computer. I also did the Taxi and Notification compiler error tests myself. Claude guided me through the Git and GitHub steps.