package Oops;

//import OopsInJava.Student;

public class TeacherClass{
    public static void main(String[] args) {

        Teacher t1 = new Teacher("Aman", "CS", 31);
        System.out.println(t1.getNoOfTeacher());
        System.out.println();
        Teacher t2 = new Teacher("Raghav", "IT", 29);
        System.out.println(t2.getNoOfTeacher());
        Teacher t3 = new Teacher("Rohan", "EC", 25);
        System.out.println(t3.getNoOfTeacher());
    }
}