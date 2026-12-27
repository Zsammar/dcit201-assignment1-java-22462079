Full Name: Sama Ahmed 
Student ID: 22462079
https://github.com/Zsammar/dcit201-assignment1-java-22462079.git

## HOW TO RUN QUESTION 1 ##
```
cd q1-encapsulation
javac *.java
java WalletTest
```
## QUESTION 1 OUTPUTS ##

====== DEPOSITS ======
Deposit 8000: true
Deposit 0: false
Deposit -50: false

====== WITHDRAWALS ======
Wrong PIN: false
Withdraw 0: false
Withdraw 1000: true

====== TRANSFERS ======
Transfer 2000 to Kofi: true
Transfer with wrong PIN: false
Transfer to null: false
Transfer to same wallet: false

====== LIMITS ======
Kofi withdraws 3000 (balance 2000): false
Ama withdraws 2500 (over daily limit): false
Ama transfers 2500 (over daily limit): false
Ama withdraws 2000 (within daily limit): true

====== CHANGE PIN ======
Wrong old PIN: false
New PIN too short: false
Correct change: true
Old PIN after change: false
New PIN accepted: true

====== INVALID DETAILS ======
Caught: Phone number must be 10 digits starting with 0

====== FINAL WALLETS ======
Ama Mensah (024****567): GHS 3000.00
Kofi Yiadom (055****321): GHS 2000.00
Ama Mensah transactions: 4
Kofi Yiadom transactions: 1
getPhoneNumber(): 0241234567
getBalance(): 3000.0

## In your README Answers For QUESTION 1 ##

**why is there no `setBalance()`?** A setter is only used to input a value, but for the balance, we need to use `deposit()`, `withdraw()` and `transfer()`, which needs the amount, PIN, available money and daily limit.

**why is there no `getPin()`?** The PIN is confidential and should only be known by a particular user. Other codes never need to read it; it only passes a PIN in and the wallet check whether it matches. A getter would let any code read the PIN and then use it withdraw money.

**What could go wrong if `balance` were public?** Any class could write `wallet.balance = 10000000;` to create money, set to a negative number or even reduce it without the PIN. This will make the records incorrect and daily limits will be exceeded.

A successful transfer counts as one transaction for the sender (through `withdraw()`) and one for the receiver (through `deposit()`).


## HOW TO RUN QUESTION 2 ##
```
cd q2-inheritance
javac *.java
java VehicleTest
```
## QUESTION 2 OUTPUTS ##

Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20km: GHS 19.00
Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20km: GHS 48.00
Reg: AS-2468-22 | Capacity: 45 | Company: STC
Fare for 20km: GHS 80.00
Reg: GW-1357-25 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20km: GHS 120.00

====== OTHER CHECKS ======
Reg: GE-1111-21 | Capacity: 4 | A/C: No
Fare for 20 km without A/C: GHS 40.00
getRegistrationNumber(): GE-1111-21
getCapacity(): 4
getCompany(): VIP Jeoun

## In your README Answers For Question 2 ##

## SIMPLE TEXT CLASS HEIRARCHY ##
Vehicle
| - - Trotro
| - - Taxi
| - - IntercityBus
      | - - VipBus

## COMPILER ERROR IN `Taxi`
```java
  @Override
  public String getRegistrationNumber() {
    return "X";
  }
  ```
  ```
Exception in thread "main" java.lang.IncompatibleClassChangeError: class Taxi overrides final method Vehicle.getRegistrationNumber()Ljava/lang/String;
        at java.base/java.lang.ClassLoader.defineClass1(Native Method)
        at java.base/java.lang.ClassLoader.defineClass(Unknown Source)
        at java.base/java.security.SecureClassLoader.defineClass(Unknown Source)
        at java.base/jdk.internal.loader.BuiltinClassLoader.defineClass(Unknown Source)
        at java.base/jdk.internal.loader.BuiltinClassLoader.findClassOnClassPathOrNull(Unknown Source)
        at java.base/jdk.internal.loader.BuiltinClassLoader.loadClassOrNull(Unknown Source)
        at java.base/jdk.internal.loader.BuiltinClassLoader.loadClass(Unknown Source)
        at java.base/java.lang.ClassLoader.loadClass(Unknown Source)
        at VehicleTest.main(VehicleTest.java:8)
```
## EXPLANATION
`getRegistrationNumber()` is declared as `final` in `Vehicle`, so no subclass can override it. This will guarantee that every vehicle returns a unique and real registration number.


## HOW TO RUN QUESTION 3 ##
```
cd q3-polymorphism
javac *.java
java PayrollTest
```
## QUESTION 3 OUTPUTS ##

E001 | Akua Mensah | Salaried | GHS 4000.00

E002 | Yaw Asante | Hourly | GHS 3500.00

E003 | Efua Darko | Commission | GHS 2500.00

E004 | Yaa Adom | Intern | GHS 1200.00

Total payroll: GHS 11200.00
Default bonus for Akua Mensah: GHS 400.00
15% bonus Akua Mensah: GHS 600.00
Akua Mensah is on a fixed amount
Yaw Asante worked 170.0 hours
Efua Darko sold GHS 20000.00
Yaa Adom is on a fixed amount

====== OVERTIME CHECK ======

T001 | Test Worker | Hourly | GHS 3200.00
Staff ID of first employee: E001

## In your README Answers For Question 3 ##

**Compile-time polymorphism (overloading):** The two `calculateBonus` methods in `Payroll`, `calculateBonus(Employee e)` and `calculateBonus(Employee e, double percent)`. The compiler chooses one from the arguments in the call.

**Run-time polymorphism (overriding):** `calculatePay()` and `getRole()` are overridden in the subclasses. They are called in `Employee.toString()`, `Payroll.totalPayroll()` and `Payroll.calculateBonus()`, and the version that runs depends on the actual object.

**Why does each employee print the correct role?** The type `Employee[]` only describes the references. Each element still refers to an `HourlyEmployee`, `CommissionEmployee`, `Intern` or `Employee` object. Java uses dynamic method to dispatch; when `getRole()` is called, it looks at the object's real class while the program runs and calls that class's version.


## HOW TO RUN QUESTION 4 ##
```
cd q4-abstraction
javac *.java
java NotificationTest
```
## QUESTION 4 OUTPUTS ##

===== SENDING =====
SMS to 0241234567: Lectures start on Monday (Cost: GHS 0.05)
SMS to 0551234567: AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA... (Cost: GHS 0.10)
Email to student@st.ug.edu.gh: Your registration for teh seme... (Cost: GHS 0.00)
Push to tok_abc12345: New grades available. (Cost: GHS 0.00)
FAILED: invalid SMS recipient: 12345
FAILED: invalid Email recipient: student.ug@edu
FAILED: invalid Push recipient: tok_1
Total cost: GHS 0.15

===== SCHEDULING =====
SMS to 0241234567 scheduled for 2027-03-15 08:00
SMS to 0551234567 scheduled for 2027-03-15 08:00
Email to student@st.ug.edu.gh scheduled for 2027-03-15 08:00

## In your README Answers For Question 4 ##

**Try `new Notification(...)`**
I added this line in `main`
```java
Notification n = new Notification("0241234567", "Hi");
```
**Compile Error**
```
Notification.java:36: error: Notification is abstract; cannot be instantiated
    Notification n = new Notification("0241234567", "Hi");
                     ^
1 error
```
**EXPLANATION**
Since the abstract class is incomplete, `getChannel()`, `isValidRecipient()` and `getCost()` have no bodies, so Java does not allow an object of `Notification` itself. Only concrete subclasses can be created.

**Why is `Notification` an abstract class and `Schedulable` an interface?**
`Notification` is an abstract class because all channels are notifications and share state (`recipient` and `message`) and code (the constructor, getters and `send()`). An interface cannot hold instance fields or constructors, or have a `final` method. However, `Schedulable` is an interface because it describes an ability that only some notifications have. SMS and email can be scheduled but push cannot. A class can extend only one class but can implement interfaces in addition to that.

## USE OF AI TOOLS ##

I used ChatGpt to explain some of the assignment requirements and explain some of Java concepts(polymorphism) needed in the assignment.
