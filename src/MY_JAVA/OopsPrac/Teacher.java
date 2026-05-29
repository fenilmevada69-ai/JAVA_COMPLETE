package OopsPrac;

public class Teacher{ 
    String name;
    double salary;
    int age;
    
    static int noOfTeacher = 0;

    Teacher(String name, double salary, int age) {
        this.name = name;
        this.salary = salary;
        this.age = age;
        this.noOfTeacher++;
    }

    void getInfo() {
        System.out.println("Name: " + this.name);
        System.out.println("Age: " + this.age);
        System.out.println("Salary: " + this.salary);
    }

    void getTeachers() {
        System.out.println(this.noOfTeacher);
    }
}






