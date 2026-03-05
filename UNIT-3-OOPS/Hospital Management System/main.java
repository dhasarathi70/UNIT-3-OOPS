public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Select Role:");
        System.out.println("1. Doctor");
        System.out.println("2. Patient");

        int choice = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Name:");
        String name = sc.nextLine();

        System.out.println("Enter Age:");
        int age = sc.nextInt();
        sc.nextLine();

        if (choice == 1) {

            System.out.println("Enter Specialization:");
            String specialization = sc.nextLine();

            System.out.println("Enter Consultation Fee:");
            double fee = sc.nextDouble();

            Doctor d = new Doctor(name, age, specialization, fee);

            System.out.println("\nDoctor Details:");
            d.displayDoctorDetails();

        } else if (choice == 2) {

            System.out.println("Enter Disease:");
            String disease = sc.nextLine();

            System.out.println("Enter Room Number:");
            String room = sc.nextLine();

            Patient p = new Patient(name, age, disease, room);

            System.out.println("\nPatient Details:");
            p.displayPatientDetails();
        }

        sc.close();
    }
}