import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        CategoryOperations op = new CategoryOperations();
        ProductDAO dao = new ProductDAO();

        dao.retrieveProducts(op);

        while (true) {

            System.out.println("\n===== PRODUCT CATEGORY MANAGEMENT =====");
            System.out.println("1. Display Unique Categories");
            System.out.println("2. Search Category");
            System.out.println("3. Add New Category");
            System.out.println("4. Remove Category");
            System.out.println("5. Display Total Categories");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    op.displayCategories();
                    break;

                case 2:
                    System.out.print("Enter Category: ");
                    op.searchCategory(sc.next());
                    break;

                case 3:
                    System.out.print("Enter Product ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter Product Name: ");
                    String name = sc.next();

                    System.out.print("Enter Category: ");
                    String category = sc.next();

                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();

                    Product p = new Product(id, name, category, price);

                    dao.insertProduct(p);
                    op.addCategory(category);
                    break;

                case 4:
                    System.out.print("Enter Category: ");
                    op.removeCategory(sc.next());
                    break;

                case 5:
                    op.displaySize();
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