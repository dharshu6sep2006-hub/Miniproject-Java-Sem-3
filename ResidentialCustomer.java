public class ResidentialCustomer extends Customer {
    private static final long serialVersionUID = 1L;
    private double monthlyConsumption;

    public ResidentialCustomer(String customerID, String name, String address,
                               String meterNumber, double monthlyConsumption) {
        super(customerID, name, address, meterNumber);
        this.monthlyConsumption = monthlyConsumption;
        this.balance = calculateBill();
    }

    public double calculateBill() {
        if (monthlyConsumption <= 100) {
            return monthlyConsumption * 1.5;
        } else if (monthlyConsumption <= 300) {
            return 100 * 1.5 + (monthlyConsumption - 100) * 2.0;
        }
        return 100 * 1.5 + 200 * 2.0 + (monthlyConsumption - 300) * 3.0;
    }
}
