package DataBase.Bean;

public class StudentBean {
    private int roll;
    private String name;
    private int std;
    private int marks;

    public StudentBean() {}
    public StudentBean(String name, int std, int marks) {
        this.name = name;
        this.std = std;
        this.marks = marks;
    }

    public StudentBean(int roll, String name, int std, int marks) {
        this.roll = roll;
        this.name = name;
        this.std = std;
        this.marks = marks;
    }
    public int getRno() {
        return roll;
    }

    public void setRno(int rno) {
        this.roll = roll;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getStd() {
        return std;
    }

    public void setStd(int std) {
        this.std = std;
    }

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }
}
