package Sorting.Comparable;

class Student implements Comparable<Student>{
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
//    @Override   //Marks Wise
//    public int compareTo(Student s2) {
//        if(getMarks() > s2.getMarks()) {
//            return 1;
//        }else if(getMarks() < s2.getMarks()) {
//            return -1;
//        }else {
//            return 0;
//        }
//    }
    @Override //Name Wise
    public int compareTo(Student s2) {
        return getName().compareTo(s2.getName());
    }
}
