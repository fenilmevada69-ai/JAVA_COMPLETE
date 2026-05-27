package DataBasePrac.bean;

public class StudentBean {
    private int roll;
    private String name;
    private int std;
    private int marks;

    public StudentBean(int roll, String name, int std, int marks) {
        this.roll = roll;
        this.name = name;
        this.std = std;
        this.marks = marks;
    }

    public int getRoll() {
        return roll;
    }

    public String getName() {
        return name;
    }

    public int getStd() {
        return std;
    }

    public int getMarks() {
        return marks;
    }
}
