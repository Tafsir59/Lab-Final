abstract class Employee {
    protected String name;
    protected int id;

    public Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public abstract void calculateSalary();
}

class FullTimeEmployee extends Employee {
    private double monthlySalary;

    public FullTimeEmployee(String name, int id, double monthlySalary) {
        super(name, id);
        this.monthlySalary = monthlySalary;
    }

    @Override
    public void calculateSalary() {
        System.out.println("Full Time Employee");
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("Annual Salary: " + (monthlySalary * 12));
    }
}

class PartTimeEmployee extends Employee {
    private double hourlyRate;
    private int hoursWorked;

    public PartTimeEmployee(String name, int id, double hourlyRate, int hoursWorked) {
        super(name, id);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public void calculateSalary() {
        System.out.println("Part Time Employee");
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("Total Salary: " + (hourlyRate * hoursWorked));
    }
}

public class TestEmployee {
    public static void main(String[] args) {
        Employee e1 = new FullTimeEmployee("John", 101, 5000);
        Employee e2 = new PartTimeEmployee("Sarah", 102, 20, 120);

        e1.calculateSalary();
        System.out.println();
        e2.calculateSalary();
    }
}
