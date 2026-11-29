import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        CustomerOperations op = new CustomerOperations();
        CustomerDAO dao = new CustomerDAO();

        dao.retrieveCustomers(op);

        while (true) {

            System.out.println("\n===== CUSTOMER CONTACT DIRECTORY =====");
            System.out.println("1. Display All Customers");
            System.out.println("2. Search Customer");
            System.out.println("3. Display First and Last Customer");
            System.out.println("4. Update Phone Number");
            System.out.println("5. Add Customer");
            System.out.println("6. Display Total Customers");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    op.displayCustomers();
                    break;

                case 2:
                    System.out.print("Enter Customer ID: ");
                    op.searchCustomer(sc.nextInt());
                    break;

                case 3:
                    op.displayFirstLast();
                    break;

                case 4:
                    System.out.print("Enter Customer ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter New Phone Number: ");
                    String phone = sc.next();

                    if (op.customers.containsKey(id)) {
                        if (dao.updatePhone(id, phone)) {
                            op.updatePhone(id, phone);
                            System.out.println("Phone number updated successfully");
                        } else {
                            System.out.println("Database update failed");
                        }
                    } else {
                        System.out.println("Customer not found");
                    }
                    break;

                case 5:
                    System.out.print("Enter Customer ID: ");
                    int customerId = sc.nextInt();

                    System.out.print("Enter Customer Name: ");
                    String name = sc.next();

                    System.out.print("Enter Phone Number: ");
                    String number = sc.next();

                    System.out.print("Enter City: ");
                    String city = sc.next();

                    Customer c = new Customer(customerId, name, number, city);

                    dao.insertCustomer(c);

                    if (!op.customers.containsKey(customerId)) {
                        op.addCustomer(c);
                    }
                    break;

                case 6:
                    op.displaySize();
                    break;

                case 7:
                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}