import java.util.Scanner;
public class Emp
{
    int empId;
    String name;
    String dept;
    double salary;

    void scanData(Scanner sc) {
        System.out.print("Enter id: ");
        empId = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name: ");
        name = sc.nextLine();
        System.out.print("Enter Department: ");
        dept = sc.nextLine();
        System.out.print("Enter Salary: ");
        salary = sc.nextDouble();
        sc.nextLine();
    }

    void printData(){
        System.out.println("Id: " + empId);
        System.out.println("Name: " + name);
        System.out.println("Department: " + dept);
        System.out.println("Salary: " + salary);
    }

}