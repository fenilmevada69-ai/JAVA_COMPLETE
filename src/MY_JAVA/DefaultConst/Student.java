public class Student{

    private int rno, std, marks;
    private String name;

    public Student() {
        System.out.println("START::I am default constructor");
        System.out.println(rno + " " + name + " " + std + " " + marks);

        rno = 1;
        name = "Rahul";
        std = 12;
        marks = 12;

        System.out.println(rno + " " + name + " " + std + " " + marks);
        System.out.println("END::I am default constructor");
        
    }

    public Student(int rno, String name, int std, int marks) {
        
        System.out.println("START::I am Param constructor");
        this.rno = rno;
        this.name = name;
        this.std = std;
        this.marks = marks;
        System.out.println("END::I am Param constructor");
    }
    
    public Student(Student s) {
        
        System.out.println("START::I am Copy constructor");
        this.name = s.name;
        this.std = s.std;
        this.marks = s.marks;
        this.rno = s.rno;
        System.out.println("END::I am Copy constructor");
    }

    public int getRoll() {
        return this.rno;
    }
    public String getName() {
        return this.name;
    }
    public int getStd() {
        return this.std;
    }
    public int getMarks() {
        return this.marks;
    }
}