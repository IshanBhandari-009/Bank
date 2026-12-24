import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

class Customer {
    private int id;
    private String name;
    private double balance;

    public Customer(int id, String name, double balance) {
        this.id = id;
        this.name = name;
        this.balance = balance;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public boolean withdraw(double amount) {
        if (amount > balance) {
            return false;
        }

        balance -= amount;
        return true;
    }
}

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        ArrayList<Customer> customers = new ArrayList<>();
        boolean running = true;

        while (running) {
            System.out.println("\n=== Bank Menu ===");
            System.out.println("0. Exit");
            System.out.println("1. Create account");
            System.out.println("2. Login");

            int choice = readInt("Enter your choice: ", 0, 2);
            if (choice == -1) {
                continue;
            }

            switch (choice) {
                case 0:
                    running = false;
                    break;
                case 1:
                    createAccount(customers);
                    break;
                case 2:
                    login(customers);
                    break;
            }
        }

        System.out.println("Thank you for using the bank.");
        scanner.close();
    }

    private static void createAccount(ArrayList<Customer> customers) {
        System.out.print("Enter customer name: ");
        String name = scanner.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name cannot be empty.");
            return;
        }

        int id = customers.isEmpty() ? 1 : customers.get(customers.size() - 1).getId() + 1;
        customers.add(new Customer(id, name, 0.0));
        System.out.println("Account created successfully.");
        System.out.println("Your customer ID is: " + id);
    }

    private static void login(ArrayList<Customer> customers) {
        if (customers.isEmpty()) {
            System.out.println("No customer accounts exist.");
            return;
        }

        int id = readInt("Enter customer ID: ", 1, Integer.MAX_VALUE);
        if (id == -1) {
            return;
        }

        Customer customer = null;
        for (Customer current : customers) {
            if (current.getId() == id) {
                customer = current;
                break;
            }
        }

        if (customer == null) {
            System.out.println("Invalid customer ID.");
            return;
        }

        System.out.println("Login successful. Welcome, " + customer.getName() + "!");
        loggedInMenu(customer);
    }

    private static void loggedInMenu(Customer customer) {
        boolean loggedIn = true;

        while (loggedIn) {
            System.out.println("\n=== Account Menu ===");
            System.out.println("0. Logout");
            System.out.println("1. Check balance");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");

            int choice = readInt("Enter your choice: ", 0, 3);
            if (choice == -1) {
                continue;
            }

            switch (choice) {
                case 0:
                    loggedIn = false;
                    break;
                case 1:
                    System.out.printf("Current balance: %.2f%n", customer.getBalance());
                    break;
                case 2:
                    double withdrawAmount = readDouble("Enter withdrawal amount: ");
                    if (withdrawAmount == -1.0) {
                        break;
                    }

                    if (customer.withdraw(withdrawAmount)) {
                        System.out.printf("Withdrawal successful. New balance: %.2f%n", customer.getBalance());
                    } else {
                        System.out.println("Insufficient balance.");
                    }
                    break;
                case 3:
                    double depositAmount = readDouble("Enter deposit amount: ");
                    if (depositAmount == -1.0) {
                        break;
                    }

                    customer.deposit(depositAmount);
                    System.out.printf("Deposit successful. New balance: %.2f%n", customer.getBalance());
                    break;
            }
        }
    }

    private static int readInt(String prompt, int minimum, int maximum) {
        boolean valid = false;
        int value = -1;

        for (int attempts = 3; attempts > 0 && !valid; attempts--) {
            System.out.print(prompt);

            try {
                value = scanner.nextInt();
                scanner.nextLine();

                if (value >= minimum && value <= maximum) {
                    valid = true;
                } else {
                    System.out.println("Invalid choice.");
                }
            } catch (InputMismatchException exception) {
                System.out.println("Invalid input. Enter a number.");
                scanner.nextLine();
            }
        }

        return valid ? value : -1;
    }

    private static double readDouble(String prompt) {
        boolean valid = false;
        double value = -1.0;

        for (int attempts = 3; attempts > 0 && !valid; attempts--) {
            System.out.print(prompt);

            try {
                value = scanner.nextDouble();
                scanner.nextLine();

                if (value > 0) {
                    valid = true;
                } else {
                    System.out.println("Amount must be greater than zero.");
                }
            } catch (InputMismatchException exception) {
                System.out.println("Invalid input. Enter a valid amount.");
                scanner.nextLine();
            }
        }

        return valid ? value : -1.0;
    }
}