public class TestApp{
    public static void main(String[] args) {

        System.out.println("START::Main Method");

        Student s1 = new Student(1,"Ankur",12,100);
        Student s2 = new Student();
        Student s3 = new Student(s1);
        
        System.out.println(s1.getRoll() + " " + s1.getName() + " " + s1.getMarks() + " " + s1.getStd());
        System.out.println(s2.getRoll() + " " + s2.getName() + " " + s2.getMarks() + " " + s2.getStd());
        System.out.println(s3.getRoll() + " " + s3.getName() + " " + s3.getMarks() + " " + s3.getStd());

        System.out.println("END::Main Method");

    }
}