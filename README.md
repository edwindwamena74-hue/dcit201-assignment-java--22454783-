# DCIT 201 – Programming I
## Assignment 1: Object-Oriented Programming Principles in Java

### Student Information

- **Full Name:** [Edwin Kwabena Dwamena Nyako]
- **Student ID:** [22454783]
- **Course:** DCIT 201 – Programming I
- **Academic Year:** 2026/2027
- **Semester:** First Semester
- **GitHub Repository:** [ https://github.com/edwindwamena74-hue/dcit201-assignment-java--22454783-.git]


## Project Overview



The four principles covered are:

1. **Encapsulation:** Protecting data by restricting direct access to class fields and controlling access through methods.
2. **Inheritance:** Allowing one class to acquire the properties and methods of another class, promoting code reuse.
3. **Polymorphism:** Allowing objects of different classes to respond differently to the same method call.
4. **Abstraction:** Hiding implementation details and exposing only the essential features of a system.


## Project Structure

The project is organized into four folders, with each folder representing one of the four OOP principles.

```text
dcit201-assignment1-java/
│
├── Encapsulation
│   ├── MoMoWallet.java
│   └── WalletTest.java
│
├── Inheritance
│   ├── Vehicle.java
│   ├── Trotro.java
│   ├── Taxi.java
│   ├── IntercityBus.java
│   ├── VipBus.java
│   └── VehicleTest.java
│
├── polymorphism
│   ├── Employee.java
│   ├── HourlyEmployee.java
│   ├── CommissionEmployee.java
│   ├── Intern.java
│   ├── Payroll.java
│   └── PayrollTest.java
│
├── Abstraction
│   ├── Notification.java
│   ├── Schedulable.java
│   ├── SmsNotification.java
│   ├── EmailNotification.java
│   ├── PushNotification.java
│   ├── NotificationService.java
│   └── NotificationTest.java
│
├── .gitignore
└── README.md

## How to Compile and Run

Each question is stored in a separate folder. To run a question, open the terminal in the project root directory and navigate to the relevant folder.

### Question 1: Encapsulation

```bash
cd q1-encapsulation
javac *.java
java WalletTest


cd ../q2-inheritance
javac *.java
java VehicleTest

cd ../q3-polymorphism
javac *.java
java PayrollTest

cd ../q4-abstraction
javac *.java
java NotificationTest
## Program Outputs

### Question 1: Encapsulation

The following is the output produced by running `WalletTest.java`:

```text
[Insufficient balance: false
Daily limit test: false
Transfer: true
Change PIN: true
Invalid phone test: Invalid  phone number

Final wallet details:
Ama Mensah (024****567): GHS 4800.00
Kojo Mensah (055****567): GHS 200.00
Ama's transactions: 3
Kojo's transactions: 1
PS C:\Users\edwin\OneDrive\Desktop\DCIT ASSIGNMENT> ]

### Question 2: Inheritance
[Reg: GR-1234-24|Capacity: 15
Fare for 20km: GHS  40.0
Reg: GR-5678-24|Capacity: 18|  RouteMadina-Circle
Fare for 20km: GHS  21.0
Reg: GR-9012-24|Capacity: 4|  Air conditionedYes
Fare for 20km: GHS  48.0
Reg: GR-3456-24|Capacity: 50|  Company: VIP Jeoun
Fare for 20km: GHS  50.0
Reg: GR-7890-24|Capacity: 45|  Wifi Availability No
Fare for 20km: GHS  90.0]


### Question 3 : Polymorphism
[Ama's Bonus: GHS 200.0
Ama's 15% Bonus: GHS 300.0
Emplyee ID: E004| Name: Abena| Role: Intern| Pay: GHS 1200.0
Total Payroll: GHS 8700.0
Ama's Bonus: GHS 200.0
Ama's 15% Bonus: GHS 300.0
Employee role: Salaried
Hours worked: 170.0
Total sales: GHS 10000.0
Employee role: Intern]

###Question 4 ;Abstraction
[hannel: SMS | Recipient: 0241234567 | Message: Your registration was successf.... | Cost: GHS 0.0103125
Channel: SMS | Recipient: 0551234567 | Message: I was walking down the road an.... | Cost: GHS 0.037187500000000005
Total notification cost: GHS 0.04750000000000001
Sms scheduled for Monday 10:00 AM to 0241234567
Sms scheduled for Monday 10:00 AM to 0551234567]

### Question 1: Encapsulation

**1. Why should balance not have a public setter?**

The balance should not have a public setter because it would allow any part of the program to change the wallet balance directly. This could bypass important validation checks and make the wallet insecure. Deposits and withdrawals should be handled through controlled methods.

**2. What could go wrong if balance were public?**

If balance were public, other classes could change it without following the wallet's rules. For example, someone could increase the balance without making a deposit or set it to a negative value. This would affect the accuracy and security of the wallet.



### Question 2: Inheritance

**1. Inheritance Hierarchy**

```text
             Vehicle
            /   |    \
        Trotro Taxi IntercityBus
                         |
                       VipBus



***2. getRegistrationNumber() in Taxi cannot override
getRegistrationNumber() in Vehicle
overridden method is final



### Question 3: Polymorphism

**1. Difference Between Compile-Time and Runtime Polymorphism**

Compile-time polymorphism occurs when a method is selected by the compiler before the program runs. Method overloading is an example because methods have the same name but different parameters.

Runtime polymorphism occurs when Java determines which overridden method to execute while the program is running. This happens when a superclass reference refers to an object of a subclass.

**2. Why Does Each Employee Display the Correct Role in an Employee Array?**

Although the array has the type `Employee[]`, it can store objects of subclasses such as `HourlyEmployee`, `CommissionEmployee`, and `Intern`.

When an overridden method such as `getRole()` is called, Java executes the version belonging to the actual object. This is known as runtime polymorphism.


### Question 4: Abstraction

**1. Attempting to Instantiate the Abstract Notification Class**

When an attempt is made to create an object directly from the abstract `Notification` class, Java produces a compilation error similar to:

```text
Notification is abstract; cannot be instantiated


***AI Declaration***
I used AI in some aspect i didnt quite grasp the concept of.An example like the transaction file and the payroll file.AI help me and gave me a clear understanding. i also used Ai to help me complie my work.