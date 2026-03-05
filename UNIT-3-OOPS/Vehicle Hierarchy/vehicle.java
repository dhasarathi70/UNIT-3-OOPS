import java.util.Scanner;

class Vehicle {
    String brand;

    Vehicle(String brand) {
        this.brand = brand;
    }

    void start() {
        System.out.println("Vehicle is starting...");
    }

    void display() {
        System.out.println("Brand: " + brand);
    }
}

class Car extends Vehicle {

    Car(String brand) {
        super(brand);
    }

    void start() {
        System.out.println("Car starts with a key ignition.");
    }
}

class Bike extends Vehicle {

    Bike(String brand) {
        super(brand);
    }

    void start() {
        System.out.println("Bike starts with a self or kick start.");
    }
}

