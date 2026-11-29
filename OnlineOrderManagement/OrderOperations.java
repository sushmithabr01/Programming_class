public interface OrderOperations {
    void loadOrders();

    void displayOrders();

    void displayPendingOrders();

    void processFirstOrder();

    void addOrder(Order order);

    void deleteOrder(int id);
}