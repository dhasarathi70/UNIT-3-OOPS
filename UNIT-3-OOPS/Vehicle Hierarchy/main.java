public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Select Vehicle Type:");
        System.out.println("1. Car");
        System.out.println("2. Bike");

        int choice = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Brand:");
        String brand = sc.nextLine();

        Vehicle v = null;  // Parent reference

        if (choice == 1) {
            v = new Car(brand);
        } else if (choice == 2) {
            v = new Bike(brand);
        }

        if (v != null) {
            v.display();
            v.start();   // Runtime Polymorphism
        }

        sc.close();
    }
}