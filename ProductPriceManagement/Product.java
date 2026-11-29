public class Product {
    int productId;
    String productName;
    double price;
    int stockQuantity;

    Product(int id, String name, double price, int stock) {
        this.productId = id;
        this.productName = name;
        this.price = price;
        this.stockQuantity = stock;
    }

    void display() {
        System.out.println(productId + " " + productName + " "
                + price + " " + stockQuantity);
    }
}