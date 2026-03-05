public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Name:");
        String name = sc.nextLine();

        System.out.println("Enter ID:");
        int id = sc.nextInt();

        System.out.println("Enter Salary:");
        double salary = sc.nextDouble();

        Manager m = new Manager(name, id, salary);

        System.out.println("\nRole-Based System Output:");
        m.work();
        m.generateReport();
        m.calculateSalary();

        sc.close();
    }
}