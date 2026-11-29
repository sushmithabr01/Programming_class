import java.util.ArrayList;
import java.util.HashMap;

public class ProductOperations {

    ArrayList<Product> products = new ArrayList<>();
    HashMap<Integer, Double> prices = new HashMap<>();

    void addProduct(Product p) {
        products.add(p);
        prices.put(p.productId, p.price);
    }

    void displayProducts() {
        for (Product p : products) {
            p.display();
        }
    }

    void searchPrice(int id) {
        if (prices.containsKey(id)) {
            System.out.println("Product Price: ₹" + prices.get(id));
        } else {
            System.out.println("Product not found");
        }
    }

    void displayAbove5000() {
        boolean found = false;

        for (Product p : products) {
            if (p.price > 5000) {
                p.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No products above 5000");
        }
    }

    void updatePrice(int id, double price) {
        for (Product p : products) {
            if (p.productId == id) {
                p.price = price;
                prices.put(id, price);
                System.out.println("Collections updated successfully");
                return;
            }
        }

        System.out.println("Product not found");
    }
}