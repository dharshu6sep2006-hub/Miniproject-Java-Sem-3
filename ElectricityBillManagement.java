import java.util.ArrayList;
import java.util.Scanner;

public class ElectricityBillManagement {
    private static final ArrayList<Customer> customers = FileHandler.loadCustomers();

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Welcome to the Electricity Bill Management System!");

            while (true) {
                System.out.println("\\nPlease select your role:");
                System.out.println("1. Company Staff");
                System.out.println("2. Customer");
                System.out.println("3. Exit");
                System.out.print("Enter your choice: ");

                int role = readInt(scanner);
                switch (role) {
                    case 1:
                        handleStaffMenu(scanner);
                        break;
                    case 2:
                        handleCustomerMenu(scanner);
                        break;
                    case 3:
                        FileHandler.saveCustomers(customers);
                        System.out.println("Thankyou.");
                        return;
                    default:
                        System.out.println("Invalid choice!");
                }
            }
        }
    }

    private static void handleStaffMenu(Scanner scanner) {
        int choice;
        do {
            System.out.println("\\nCompany Staff Menu:");
            System.out.println("1. Add Customer");
            System.out.println("2. Update Customer");
            System.out.println("3. Remove Customer");
            System.out.println("4. Display Customer Details");
            System.out.println("5. Save & Exit");
            System.out.print("Enter your choice: ");
            choice = readInt(scanner);

            switch (choice) {
                case 1: addCustomer(scanner); break;
                case 2: updateCustomer(scanner); break;
                case 3: removeCustomer(scanner); break;
                case 4: displayCustomerDetails(scanner); break;
                case 5: FileHandler.saveCustomers(customers); break;
                default: System.out.println("Invalid choice!"); break;
            }
        } while (choice != 5);
    }

    private static void handleCustomerMenu(Scanner scanner) {
        System.out.print("\\nEnter customer ID to view bill: ");
        String id = scanner.nextLine().trim();
        Customer customer = findCustomerByID(id);

        if (customer == null) {
            System.out.println("Customer not found.");
            return;
        }

        System.out.printf("Your current balance is: $%.1f%n", customer.getBalance());
        System.out.print("Would you like to make a payment? (yes/no): ");
        String response = scanner.nextLine().trim();

        if (response.equalsIgnoreCase("yes")) {
            System.out.print("Enter payment amount: ");
            double amount = readDouble(scanner);
            makePayment(customer, amount);
            FileHandler.saveCustomers(customers);
        }
    }

    private static Customer findCustomerByID(String customerID) {
        for (Customer customer : customers) {
            if (customer.getCustomerID().equalsIgnoreCase(customerID)) {
                return customer;
            }
        }
        return null;
    }

    private static void makePayment(Customer customer, double amount) {
        if (amount <= 0) {
            System.out.println("Please enter a valid payment amount.");
        } else if (amount > customer.getBalance()) {
            System.out.println("Payment amount exceeds current balance. Please enter a valid amount.");
        } else {
            customer.setBalance(customer.getBalance() - amount);
            System.out.printf("Payment of $%.1f has been processed successfully.%n", amount);
            System.out.printf("Updated balance: $%.1f%n", customer.getBalance());
        }
    }

    private static void addCustomer(Scanner scanner) {
        System.out.print("Enter customer ID: ");
        String id = scanner.nextLine().trim();

        if (findCustomerByID(id) != null) {
            System.out.println("Customer ID already exists.");
            return;
        }

        System.out.print("Enter name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter address: ");
        String address = scanner.nextLine().trim();
        System.out.print("Enter meter number: ");
        String meter = scanner.nextLine().trim();
        System.out.print("Enter 1 for Residential or 2 for Commercial: ");
        int type = readInt(scanner);

        Customer customer;
        if (type == 1) {
            System.out.print("Enter monthly consumption: ");
            customer = new ResidentialCustomer(id, name, address, meter, readDouble(scanner));
        } else if (type == 2) {
            System.out.print("Enter business type: ");
            String businessType = scanner.nextLine().trim();
            System.out.print("Enter monthly consumption: ");
            customer = new CommercialCustomer(id, name, address, meter,
                                               businessType, readDouble(scanner));
        } else {
            System.out.println("Invalid customer type.");
            return;
        }

        customers.add(customer);
        System.out.println("Customer added successfully.");
    }

    private static void updateCustomer(Scanner scanner) {
        System.out.print("Enter customer ID to update: ");
        Customer customer = findCustomerByID(scanner.nextLine().trim());

        if (customer == null) {
            System.out.println("Customer not found.");
            return;
        }

        System.out.println("Current customer details:");
        customer.displayCustomerInfo();
        System.out.println("\\nSelect the field to update:");
        System.out.println("1. Name");
        System.out.println("2. Address");
        System.out.println("3. Meter Number");
        System.out.print("Enter your choice: ");

        switch (readInt(scanner)) {
            case 1:
                System.out.print("Enter new name: ");
                customer.setName(scanner.nextLine().trim());
                break;
            case 2:
                System.out.print("Enter new address: ");
                customer.setAddress(scanner.nextLine().trim());
                break;
            case 3:
                System.out.print("Enter new meter number: ");
                customer.setMeterNumber(scanner.nextLine().trim());
                break;
            default:
                System.out.println("Invalid choice!");
                return;
        }
        System.out.println("Customer information updated.");
    }

    private static void removeCustomer(Scanner scanner) {
        System.out.print("Enter customer ID to remove: ");
        Customer customer = findCustomerByID(scanner.nextLine().trim());

        if (customer != null) {
            customers.remove(customer);
            System.out.println("Customer removed successfully.");
        } else {
            System.out.println("Customer not found.");
        }
    }

    private static void displayCustomerDetails(Scanner scanner) {
        System.out.print("Enter customer ID to view details: ");
        Customer customer = findCustomerByID(scanner.nextLine().trim());

        if (customer != null) {
            System.out.println("\\nCustomer Details:");
            customer.displayCustomerInfo();
        } else {
            System.out.println("Customer not found.");
        }
    }

    private static int readInt(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.print("Enter a valid number: ");
            scanner.nextLine();
        }
        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }

    private static double readDouble(Scanner scanner) {
        while (!scanner.hasNextDouble()) {
            System.out.print("Enter a valid number: ");
            scanner.nextLine();
        }
        double value = scanner.nextDouble();
        scanner.nextLine();
        return value;
    }
}
