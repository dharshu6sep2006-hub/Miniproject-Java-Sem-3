public class CommercialCustomer extends Customer {
    private static final long serialVersionUID = 1L;
    private String businessType;
    private double monthlyConsumption;

    public CommercialCustomer(String customerID, String name, String address,
                              String meterNumber, String businessType,
                              double monthlyConsumption) {
        super(customerID, name, address, meterNumber);
        this.businessType = businessType;
        this.monthlyConsumption = monthlyConsumption;
        this.balance = calculateBill();
    }

    public double calculateBill() {
        return monthlyConsumption * 5.0;
    }
}
