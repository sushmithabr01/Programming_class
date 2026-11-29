import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ProductOperations op = new ProductOperations();
        ProductDAO dao = new ProductDAO();

        dao.retrieveProducts(op);

        while (true) {

            System.out.println("\n===== PRODUCT PRICE MANAGEMENT =====");
            System.out.println("1. Display All Products");
            System.out.println("2. Search Product Price");
            System.out.println("3. Display Products Above 5000");
            System.out.println("4. Update Product Price");
            System.out.println("5. Display Final Product List");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    op.displayProducts();
                    break;

                case 2:
                    System.out.print("Enter Product ID: ");
                    op.searchPrice(sc.nextInt());
                    break;

                case 3:
                    op.displayAbove5000();
                    break;

                case 4:
                    System.out.print("Enter Product ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter New Price: ");
                    double price = sc.nextDouble();

                    if (op.prices.containsKey(id)) {
                        if (dao.updatePrice(id, price)) {
                            op.updatePrice(id, price);
                            System.out.println("Price updated in database");
                        } else {
                            System.out.println("Database update failed");
                        }
                    } else {
                        System.out.println("Product not found");
                    }
                    break;

                case 5:
                    System.out.println("Final Product List:");
                    op.displayProducts();
                    break;

                case 6:
                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}