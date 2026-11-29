import java.util.TreeMap;

public class CustomerOperations {

    TreeMap<Integer, Customer> customers = new TreeMap<>();

    void addCustomer(Customer c) {
        customers.put(c.customerId, c);
    }

    void displayCustomers() {
        for (var entry : customers.entrySet()) {
            entry.getValue().display();
        }
    }

    void searchCustomer(int id) {
        Customer c = customers.get(id);

        if (c != null) {
            c.display();
        } else {
            System.out.println("Customer not found");
        }
    }

    void displayFirstLast() {
        if (customers.isEmpty()) {
            System.out.println("No customers available");
            return;
        }

        System.out.println("First Customer:");
        customers.get(customers.firstKey()).display();

        System.out.println("Last Customer:");
        customers.get(customers.lastKey()).display();
    }

    void updatePhone(int id, String phone) {
        Customer c = customers.get(id);

        if (c != null) {
            c.phoneNumber = phone;
            System.out.println("TreeMap phone number updated");
        } else {
            System.out.println("Customer not found");
        }
    }

    void displaySize() {
        System.out.println("Total Customers: " + customers.size());
    }
}