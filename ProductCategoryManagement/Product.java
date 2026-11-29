public class Product {
    int productId;
    String productName;
    String category;
    double price;

    Product(int id, String name, String category, double price) {
        this.productId = id;
        this.productName = name;
        this.category = category;
        this.price = price;
    }
}