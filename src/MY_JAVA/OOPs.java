// class Pen{
//     String color;
//     String type;

//     public void write() {
//         System.out.println("Writing something!");
//     }
//     public void printColor() {
//         System.out.println(this.color);
//     }
//     public void printType() {
//         System.out.println(this.type);
//     }
// }
// class Student{
//     String name;
//     int age;
//     int roll;
//     public void printInfo() {
//         System.out.println("Name: " + this.name);
//         System.out.println("Age: " + this.age);
//         System.out.println("Roll no: " + this.roll);
//     }
//     Student() {
//         System.out.println("I am a constructor!");
//     }
// }
// public class OOPs{
//     public static void main(String[] args) {
//         Pen p1 = new Pen();
//         p1.color = "Blue";
//         p1.type = "Fountain";
//         p1.write();
//         p1.printColor();
//         p1.printType();
//         Pen p2 = new Pen();
//         p2.color = "Red";
//         p2.type = "Gell";
//         p2.printColor();
//         Student s1 = new Student();
//         s1.name = "Anuj";
//         s1.age = 20;
//         s1.roll = 101;
//         s1.printInfo();
//     }
// }
class Student {

    String name;
    int age;
    int roll;

    Student(String name, int age, int roll) {
        this.name = name;
        this.age = age;
        this.roll = roll;
    }

    Student(Student s) {
        this.name = s.name;
        this.age = s.age;
        this.roll = s.roll;
    }

    public void printInfo() {
        System.out.println("Name: " + this.name);
        System.out.println("Age: " + this.age);
        System.out.println("Roll: " + this.roll);
    }
};

public class OOPs {

    public static void main(String[] args) {
        Student s1 = new Student("Aman", 19, 101);
        s1.printInfo();
        Student s2 = new Student(s1);
        s2.printInfo();
    }
}

//Java doesn't have destructor it has garbage collector
