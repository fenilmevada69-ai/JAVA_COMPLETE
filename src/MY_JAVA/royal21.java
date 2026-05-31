public class royal21 {
    public static class Student{ 
        String name;
        int age;
        int roll;
        int marks;

        Student() {
            System.out.println("Default constructor!");
        }
        Student(int age, String name, int marks, int roll){
            this();
            System.out.println("(age, name, marks, roll)Param constructor!");
            this.age = age;
            this.name = name;
            this.marks = marks;
            this.roll = roll;
        }
        Student(int age, String name) {
            this(name);
            System.out.println("(age, name)Param constructor!");
            this.age = age;
            this.name = name;
        } 
        Student(String name) {
            System.out.println("(name)Param constructor!");
            this.name = name;
        }
    }
    public static void main(String[] args) {
        Student s1 = new Student(10, "Rahul Kumar");
    }
}