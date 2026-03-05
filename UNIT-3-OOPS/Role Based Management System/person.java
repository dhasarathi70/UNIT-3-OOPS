import java.util.Scanner;

class Person {
    protected String name;
    protected int id;

    Person(String name, int id) {
        this.name = name;
        this.id = id;
    }
}

interface Workable {
    void work();
}

interface Reportable {
    void generateReport();
}

interface Payable {
    void calculateSalary();
}

class Manager extends Person implements Workable, Reportable, Payable {

    private double salary;

    Manager(String name, int id, double salary) {
        super(name, id);
        this.salary = salary;
    }

    public void work() {
        System.out.println(name + " is managing the team.");
    }

    public void generateReport() {
        System.out.println(name + " is generating performance report.");
    }

    public void calculateSalary() {
        System.out.println("Monthly Salary: ₹" + salary);
    }
}
