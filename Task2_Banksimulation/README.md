Bank Account & ATM Simulation Engine

1. Project Overview

The Bank Account & ATM Simulation Engine is a Java-based application that simulates basic banking operations through a console-based ATM interface.

The project demonstrates Object-Oriented Programming concepts such as encapsulation, inheritance, abstraction, and polymorphism.

2. Objectives

- Create and manage savings and checking accounts.
- Perform deposits and withdrawals.
- Calculate interest for savings accounts.
- Verify customer PINs.
- Implement overdraft limits for checking accounts.
- Handle insufficient funds using custom exceptions.
- Maintain transaction history.

3. Technologies Used

- Programming Language: Java
- IDE: Visual Studio Code
- JDK: Java 25
- Concepts: Object-Oriented Programming

4. Project Structure

Task2_BankATMSimulation/
│
├── Account.java
├── SavingsAccount.java
├── CheckingAccount.java
├── Customer.java
└── ATM.java

5. Features

Savings Account

- Deposit money.
- Withdraw money.
- Calculate interest.
- Display account balance.

Checking Account

- Deposit money.
- Withdraw money.
- Overdraft facility.
- Enforce overdraft limits.

ATM Operations

- PIN verification.
- Balance enquiry.
- Deposit and withdrawal.
- Account details.
- Transaction history.

Exception Handling

- Custom InsufficientFundsException.
- Invalid amount validation.
- Invalid PIN handling.
- Input validation.

6. How to Run the Project

Step 1: Open the project folder in Visual Studio Code.

Step 2: Open the terminal.

Step 3: Compile the Java files:

javac *.java

Step 4: Run the application:

java ATM

7. Sample Login Credentials

Account Type| Account Number| PIN
Savings| SA1001| 1234
Checking| CA1001| 5678

These are dummy credentials used for educational testing only.

8. Testing Results

The following operations were tested:

- Savings account login.
- Checking account login.
- Deposit and withdrawal operations.
- Savings interest calculation.
- Transaction history display.
- Checking account overdraft facility.
- Account balance verification.

The application successfully performed the tested operations.

9. Learning Outcomes

- Understanding Java OOP principles.
- Implementing inheritance and abstraction.
- Using custom exception handling.
- Managing data using Java collections.
- Developing a menu-driven console application.
- Understanding basic banking transaction workflows.

10. Conclusion

The Bank Account & ATM Simulation Engine demonstrates the implementation of basic banking operations using Java and Object-Oriented Programming. It provides a simple console-based environment for managing savings and checking accounts while demonstrating transaction logging, PIN verification, interest calculation, overdraft handling, and exception handling.

Project developed as part of the Datheon Java Programming Internship.
