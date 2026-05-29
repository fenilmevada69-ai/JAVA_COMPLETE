class Student{
    private int rollno, std, marks;
    private String name;

    Student() {
        System.out.println("START::I am default constructor");
        this.rollno = 1;
        this.std = 12;
        this.marks = 12;
        name = "Rahul";
        System.out.println("END::I am default constructor");
    }

    Student(String name, int rollno, int std, int marks) {
        this.name = name;
        this.rollno = rollno;
        this.marks = marks;
        this.std = std;
    }
    
    Student(Student s) {
        this.name = s.name;
        this.rollno = s.rollno;
        this.marks = s.marks;
        this.std = s.std;
    }

    public int getRollno() {
        return rollno;
    }

    public int getMarks() {
        return this.marks;
    }

    public int getStd() {
        return this.std;
    }

    public String getName() {
        return this.name;
    }
}