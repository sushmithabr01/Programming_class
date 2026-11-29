public abstract class Vehicle {
    int vehicleId;
    String vehicleName;
    double rentPerDay;
    String availability;

    Vehicle(int id, String name, double rent, String availability) {
        this.vehicleId = id;
        this.vehicleName = name;
        this.rentPerDay = rent;
        this.availability = availability;
    }

    abstract double calculateRent(int days);

    void display() {
        System.out.println(vehicleId + " " + vehicleName + " "
                + rentPerDay + " " + availability);
    }
}