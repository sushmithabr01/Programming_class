class Car extends Vehicle {

    Car(int id, String name, double rent, String availability) {
        super(id, name, rent, availability);
    }

    @Override
    double calculateRent(int days) {
        return rentPerDay * days;
    }
}

class Bike extends Vehicle {

    Bike(int id, String name, double rent, String availability) {
        super(id, name, rent, availability);
    }

    @Override
    double calculateRent(int days) {
        return rentPerDay * days;
    }
}

class Truck extends Vehicle {

    Truck(int id, String name, double rent, String availability) {
        super(id, name, rent, availability);
    }

    @Override
    double calculateRent(int days) {
        return (rentPerDay * days) + 500;
    }
}