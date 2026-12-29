# Java Console Banking System

A lightweight, object-oriented command-line banking application written in Java. Built to practice state encapsulation, dynamic collections (`ArrayList`), and defensive input validation without external libraries.

## Features
- **Multi-Customer Account Management:** Dynamically creates accounts with auto-incremented customer IDs and isolated session states.
- **Core Banking Operations:** Supports balance inquiries, deposits, and withdrawals with built-in overdraft protection.
- **Defensive Input Sanitization:** Handles non-numeric entries (`InputMismatchException`), out-of-range menu selections, empty names, and `Scanner` buffer clearing using bounded retry loops.

## How to Run
```bash
javac Main.java
java Main
```

## Sample Output
```text
=== Bank Menu ===
0. Exit
1. Create account
2. Login
Enter your choice: 1
Enter customer name: Ishan
Account created successfully.
Your customer ID is: 1

=== Bank Menu ===
0. Exit
1. Create account
2. Login
Enter your choice: 2
Enter customer ID: 1
Login successful. Welcome, Ishan!

=== Account Menu ===
0. Logout
1. Check balance
2. Withdraw
3. Deposit
Enter your choice: 3
Enter deposit amount: 500
Deposit successful. New balance: 500.00

=== Account Menu ===
0. Logout
1. Check balance
2. Withdraw
3. Deposit
Enter your choice: 2
Enter withdrawal amount: 750
Insufficient balance.
```
