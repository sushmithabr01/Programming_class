public class Order {
    int orderId;
    String customerName;
    String productName;
    double totalAmount;
    String orderStatus;

    public Order(int orderId, String customerName,
                 String productName, double totalAmount,
                 String orderStatus) {

        this.orderId = orderId;
        this.customerName = customerName;
        this.productName = productName;
        this.totalAmount = totalAmount;
        this.orderStatus = orderStatus;
    }

    public String toString() {
        return orderId + " | " + customerName + " | "
                + productName + " | " + totalAmount
                + " | " + orderStatus;
    }
}