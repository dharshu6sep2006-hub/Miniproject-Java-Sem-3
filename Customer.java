import java.io.Serializable;

public class Customer implements Serializable {
    private static final long serialVersionUID = 1L;

    private String customerID;
    private String name;
    private String address;
    private String meterNumber;
    protected double balance;

    public Customer(String customerID, String name, String address, String meterNumber) {
        this.customerID = customerID;
        this.name = name;
        this.address = address;
        this.meterNumber = meterNumber;
        this.balance = 0.0;
    }

    public String getCustomerID() { return customerID; }
    public String getName() { return name; }
    public String getAddress() { return address; }
    public String getMeterNumber() { return meterNumber; }
    public double getBalance() { return balance; }

    public void setName(String name) { this.name = name; }
    public void setAddress(String address) { this.address = address; }
    public void setMeterNumber(String meterNumber) { this.meterNumber = meterNumber; }
    public void setBalance(double balance) { this.balance = balance; }

    public void displayCustomerInfo() {
        System.out.println("Customer ID: " + customerID);
        System.out.println("Name: " + name);
        System.out.println("Address: " + address);
        System.out.println("Meter Number: " + meterNumber);
        System.out.printf("Current Balance: $%.1f%n", balance);
    }
}
