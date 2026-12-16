# Sample Console Outputs

The following examples are based on the result screenshots in the uploaded project report (Chapter 4, pages 21–23). They illustrate the expected interaction; values depend on the records entered.

## 1. Main role menu

```text
Welcome to the Electricity Bill Management System!
Please select your role:
1. Company Staff
2. Customer
3. Exit
Enter your choice:
```

## 2. Company Staff menu

```text
Company Staff Menu:
1. Add Customer
2. Update Customer
3. Remove Customer
4. Display Customer Details
5. Save & Exit
Enter your choice:
```

## 3. Add a residential customer

```text
Company Staff Menu:
1. Add Customer
2. Update Customer
3. Remove Customer
4. Display Customer Details
5. Save & Exit
Enter your choice: 1
Enter customer ID: 1
Enter name: Arunadevi
Enter address: Rajapalayam
Enter meter number: 12
Enter 1 for Residential or 2 for Commercial: 1
Enter monthly consumption: 500
Customer added successfully.
```

## 4. Update a customer

```text
Enter customer ID to update: muthu2006
Current customer details:
Customer ID: muthu2006
Name: Muthumari
Address: srivilliputtur
Meter Number: 43
Current Balance: $500.0

Select the field to update:
1. Name
2. Address
3. Meter Number
Enter your choice: 1
Enter new name: Muthu
Customer information updated.
```

## 5. Remove a customer

```text
Enter customer ID to remove: aruna2004
Customer removed successfully.
```

## 6. Display customer details

```text
Enter customer ID to view details: 1

Customer Details:
Customer ID: 1
Name: Arunadevi
Address: Rajapalayam
Meter Number: 12
Current Balance: $1150.0
```

## 7. Save customer data

```text
Company Staff Menu:
1. Add Customer
2. Update Customer
3. Remove Customer
4. Display Customer Details
5. Save & Exit
Enter your choice: 5
Customer data saved successfully.
```

## 8. Customer bill and payment

```text
Please select your role:
1. Company Staff
2. Customer
3. Exit
Enter your choice: 2

Enter customer ID to view bill: 1
Your current balance is: $1150.0
Would you like to make a payment? (yes/no): yes
Enter payment amount: 1000
Payment of $1000.0 has been processed successfully.
Updated balance: $150.0
```

## Important implementation note

The report's screenshot shows a residential customer with monthly consumption `500` and a bill of `$1150.0`. The slab calculation in the appendix produces `$1150.0` for that usage. The code uses the same slab rates shown in the appendix: 1.5 per unit for the first 100 units, 2.0 for the next 200 units, and 3.0 for units above 300.
