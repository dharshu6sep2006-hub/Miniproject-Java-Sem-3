import java.io.*;
import java.util.ArrayList;

public class FileHandler {
    private static final String FILE_PATH = "customers.dat";

    public static void saveCustomers(ArrayList<Customer> customers) {
        try (ObjectOutputStream out =
                     new ObjectOutputStream(new FileOutputStream(FILE_PATH))) {
            out.writeObject(customers);
            System.out.println("Customer data saved successfully.");
        } catch (IOException e) {
            System.out.println("Error saving customer data: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public static ArrayList<Customer> loadCustomers() {
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (ObjectInputStream in =
                     new ObjectInputStream(new FileInputStream(FILE_PATH))) {
            return (ArrayList<Customer>) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading customer data: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}
