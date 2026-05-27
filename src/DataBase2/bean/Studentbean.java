package DataBase2.bean;

public class Studentbean {
    private int roll;
    private String name;
    private int std;
    private int marks;


    public Studentbean() {}
    public Studentbean(String name, int std, int marks) {
        this.name = name;
        this.std = std;
        this.marks = marks;
    }
    public Studentbean(int roll, String name, int std, int marks) {
        this.roll = roll;
        this.name = name;
        this.std = std;
        this.marks = marks;
    }

    public Studentbean(Studentbean byName) {
        this.name = byName.name;
        this.roll = byName.roll;
        this.std = byName.std;
        this.marks = byName.marks;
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
