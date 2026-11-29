public class Customer {
    int customerId;
    String customerName;
    String phoneNumber;
    String city;

    Customer(int id, String name, String phone, String city) {
        this.customerId = id;
        this.customerName = name;
        this.phoneNumber = phone;
        this.city = city;
    }

    void display() {
        System.out.println(customerId + " " + customerName + " "
                + phoneNumber + " " + city);
    }
}