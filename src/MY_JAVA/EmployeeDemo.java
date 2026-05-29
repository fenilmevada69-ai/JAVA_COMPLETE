// Abstract Class
abstract class Employee {
    private int empId;
    private String name;

    // Constructor
    public Employee(int empId, String name) {
        this.empId = empId;
        this.name = name;
    }

    // Encapsulation
    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Abstract Method
    public abstract double calculateSalary();

    public void display() {
        System.out.println("Employee ID: " + empId);
        System.out.println("Employee Name: " + name);
    }
}

// Inheritance
class FullTimeEmployee extends Employee {
    private double monthlySalary;

    public FullTimeEmployee(int empId, String name, double monthlySalary) {
        super(empId, name);
        this.monthlySalary = monthlySalary;
    }

    public double getMonthlySalary() {
        return monthlySalary;
    }

    public void setMonthlySalary(double monthlySalary) {
        this.monthlySalary = monthlySalary;
    }

    // Polymorphism (Method Overriding)
    @Override
    public double calculateSalary() {
        return monthlySalary;
    }
}

class PartTimeEmployee extends Employee {
    private int hoursWorked;
    private double hourlyRate;

    public PartTimeEmployee(int empId, String name, int hoursWorked, double hourlyRate) {
        super(empId, name);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateSalary() {
        return hoursWorked * hourlyRate;
    }
}

// Main Class
public class EmployeeDemo {
    public static void main(String[] args) {

        Employee e1 = new FullTimeEmployee(101, "Fenil", 50000);
        Employee e2 = new PartTimeEmployee(102, "Rahul", 80, 300);

        System.out.println("===== Full Time Employee =====");
        e1.display();
        System.out.println("Salary: ₹" + e1.calculateSalary());

        System.out.println("\n===== Part Time Employee =====");
        e2.display();
        System.out.println("Salary: ₹" + e2.calculateSalary());
    }
}