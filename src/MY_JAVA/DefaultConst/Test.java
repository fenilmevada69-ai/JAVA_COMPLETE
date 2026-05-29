public class Test{
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student("Rahul Kumar", 100, 101, 102);
        Student s3 = new Student(s1);
        
        
        System.out.println(s1.getRollno() + " " + s1.getMarks() + " " + s1.getStd() + " " + s1.getName());
        System.out.println(s2.getRollno() + " " + s2.getMarks() + " " + s2.getStd() + " " + s2.getName());
        System.out.println(s3.getRollno() + " " + s3.getMarks() + " " + s3.getStd() + " " + s3.getName());
    }
}