package Sorting.Comparator;

import java.util.Comparator;

public class Student{
    private String name;
    private int rno;
    private int marks;
    private int std;

    public Student(String name, int rno, int std, int marks) {
        this.name = name;
        this.rno = rno;
        this.marks = marks;
        this.std = std;
    }

    public String getName() {
        return name;
    }

    public int getRno() {
        return rno;
    }

    public int getMarks() {
        return marks;
    }

    public int getStd() {
        return std;
    }
}
