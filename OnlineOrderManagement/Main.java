import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        OrderDAO dao = new OrderDAO();

        dao.loadOrders();

        int choice;

        do {
            System.out.println("\n===== ONLINE ORDER MANAGEMENT =====");
            System.out.println("1. Display All Orders");
            System.out.println("2. Display Pending Orders");
            System.out.println("3. Process First Pending Order");
            System.out.println("4. Add New Order");
            System.out.println("5. Delete Order");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    dao.displayOrders();
                    break;

                case 2:
                    dao.displayPendingOrders();
                    break;

                case 3:
                    dao.processFirstOrder();
                    dao.displayPendingOrders();
                    break;

                case 4:
                    sc.nextLine();

                    System.out.print("Enter customer name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter product name: ");
                    String product = sc.nextLine();

                    System.out.print("Enter total amount: ");
                    double amount = sc.nextDouble();

                    Order o = new Order(
                            0, name, product, amount, "Pending");

                    dao.addOrder(o);
                    break;

                case 5:
                    System.out.print("Enter order ID: ");
                    int id = sc.nextInt();

                    dao.deleteOrder(id);
                    break;

                case 6:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 6);

        sc.close();
    }
}