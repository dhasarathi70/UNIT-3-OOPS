import java.util.Scanner;

class Person {
    protected String name;
    protected int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void displayBasicInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Doctor extends Person {
    private String specialization;
    private double consultationFee;

    Doctor(String name, int age, String specialization, double consultationFee) {
        super(name, age);
        this.specialization = specialization;
        this.consultationFee = consultationFee;
    }

    void displayDoctorDetails() {
        displayBasicInfo();
        System.out.println("Specialization: " + specialization);
        System.out.println("Consultation Fee: ₹" + consultationFee);
    }
}

class Patient extends Person {
    private String disease;
    private String roomNumber;

    Patient(String name, int age, String disease, String roomNumber) {
        super(name, age);
        this.disease = disease;
        this.roomNumber = roomNumber;
    }

    void displayPatientDetails() {
        displayBasicInfo();
        System.out.println("Disease: " + disease);
        System.out.println("Room Number: " + roomNumber);
    }
}

