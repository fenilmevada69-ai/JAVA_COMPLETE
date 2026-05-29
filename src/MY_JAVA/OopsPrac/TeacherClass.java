package OopsPrac;

public class TeacherClass {
    public static void main(String[] args) {
        Teacher t1 = new Teacher("Aman", 10000, 20);
        t1.getInfo();    
        Teacher t2 = new Teacher("Aman", 10000, 20);
        t2.getInfo();    
        t1.getTeachers();
        t2.getTeachers();
    }   
}