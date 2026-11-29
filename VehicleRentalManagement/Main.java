import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        VehicleDAO dao = new VehicleDAO();

        while (true) {
            System.out.println("\n===== VEHICLE RENTAL MANAGEMENT =====");
            System.out.println("1. Add Vehicle");
            System.out.println("2. View Vehicles");
            System.out.println("3. Search Vehicle");
            System.out.println("4. Calculate Rental");
            System.out.println("5. Update Availability");
            System.out.println("6. Delete Vehicle");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Vehicle ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter Vehicle Name: ");
                    String name = sc.next();

                    System.out.print("Enter Type (Car/Bike/Truck): ");
                    String type = sc.next();

                    System.out.print("Enter Rent Per Day: ");
                    double rent = sc.nextDouble();

                    Vehicle v = null;

                    switch (type.toLowerCase()) {
                        case "car":
                            v = new Car(id, name, rent, "Available");
                            break;
                        case "bike":
                            v = new Bike(id, name, rent, "Available");
                            break;
                        case "truck":
                            v = new Truck(id, name, rent, "Available");
                            break;
                        default:
                            System.out.println("Invalid vehicle type");
                    }

                    if (v != null)
                        dao.addVehicle(v, type);

                    break;

                case 2:
                    dao.viewVehicles();
                    break;

                case 3:
                    System.out.print("Enter Vehicle ID: ");
                    dao.searchVehicle(sc.nextInt());
                    break;

                case 4:
                    System.out.print("Enter Vehicle ID: ");
                    int vehicleId = sc.nextInt();

                    Vehicle vehicle = dao.getVehicle(vehicleId);

                    if (vehicle != null) {
                        if (vehicle.availability.equalsIgnoreCase("Available")) {
                            System.out.print("Enter Rental Days: ");
                            int days = sc.nextInt();

                            System.out.println("Total Rent: ₹" +
                                    vehicle.calculateRent(days));
                        } else {
                            System.out.println("Vehicle is not available");
                        }
                    } else {
                        System.out.println("Vehicle not found");
                    }
                    break;

                case 5:
                    System.out.print("Enter Vehicle ID: ");
                    int updateId = sc.nextInt();

                    System.out.print("Enter Status (Available/Booked): ");
                    String status = sc.next();

                    dao.updateAvailability(updateId, status);
                    break;

                case 6:
                    System.out.print("Enter Vehicle ID: ");
                    dao.deleteVehicle(sc.nextInt());
                    break;

                case 7:
                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}