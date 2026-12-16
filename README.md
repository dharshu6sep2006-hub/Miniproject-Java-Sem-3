# Electricity Bill Management System

A Java console-based application for managing electricity customer records, calculating bills, and processing payments.

> **Report clarification:** The uploaded report's cover page says "Tournament Bracket Manager", but Chapter 4 (pages 21–23) shows Electricity Bill Management System outputs, and the Appendix (pages 27–33) contains electricity billing Java code. This repository follows the Results screenshots and Appendix code.

## Features
- Role selection: Company Staff and Customer
- Add customer records
- Update customer name, address, and meter number
- Remove customer records
- Display customer details
- Calculate residential electricity bills using slab rates
- Calculate commercial bills using a per-unit rate
- View outstanding bill and make partial/full payments
- Save and load customer records using Java serialization

## Technologies
- Java
- Object-Oriented Programming
- Inheritance and encapsulation
- `ArrayList`
- File handling and object serialization
- `Scanner` for console input

## Project files
- `Customer.java` – Base customer class
- `ResidentialCustomer.java` – Residential bill calculation
- `CommercialCustomer.java` – Commercial bill calculation
- `FileHandler.java` – Save/load customer records
- `ElectricityBillManagement.java` – Main program and menus
- `SAMPLE_OUTPUTS.md` – Example console runs corresponding to report screenshots

## How to compile and run
Install the Java Development Kit (JDK), open a terminal in this folder, and execute:

```bash
javac *.java
java ElectricityBillManagement
```

The program creates `customers.dat` to store customer records in the working directory.

## Sample output
See [SAMPLE_OUTPUTS.md](SAMPLE_OUTPUTS.md) for representative runs of the role menu, staff operations, and customer bill payment.

## Academic details
- Institution: Ramco Institute of Technology, Rajapalayam
- Department: Computer Science and Engineering
- Course: CS3381 – Object Oriented Programming Laboratory
- Project type: Mini Project
- Report date: December 2025

## Contributors
- T. Dharshini
- Sri Raja Subhadharshini R

## Note
The sample output is illustrative and follows the report's screenshots. Exact values depend on the customer records entered when running the program.
