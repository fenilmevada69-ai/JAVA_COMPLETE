package Oops;

public class Teacher {
    public String name;
    public String subject;
    public int age;
    private static int noOfTeacher = 0;

    public Teacher(String name, String subject, int age) {
        this.name = name;
        this.age = age;
        this.subject = subject;
        noOfTeacher++;
    }

    void printData() {
        System.out.println(this.name + " " + this.subject + " " +  this.age);
    }

    public int getNoOfTeacher() {
        return this.noOfTeacher;
    }
}