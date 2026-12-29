
Java Console Banking System

A lightweight, object-oriented command-line banking application written in Java. Built to practice state encapsulation, dynamic collections (ArrayList), and defensive input validation without external libraries.

Features

• Multi-Customer Account Management: Dynamically creates accounts with auto-incremented customer IDs and isolated session states.
• Core Banking Operations: Supports balance inquiries, deposits, and withdrawals with built-in overdraft protection.
• Defensive Input Sanitization: Handles non-numeric entries (InputMismatchException), out-of-range menu selections, empty names, and Scanner buffer clearing using bounded retry loops.
