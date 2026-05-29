class Person{
    public String name;
    Person(String name) {
        this.name = name;
    }
};

class Student extends Person {
    public int roll, std;

    Student(String name, int roll, int std) {
        super(name);
        this.roll = roll;
        this.std = std;
    }
};

public class Main{
    public static void main(String[] args) {
        Student s = new Student("Aman", 101, 12);
        System.out.println(s.name);
        System.out.println(s.roll);
        System.out.println(s.std);
    }
}