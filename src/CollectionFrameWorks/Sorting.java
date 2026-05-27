package CollectionFrameWorks;

import java.util.ArrayList;
import java.util.Collections;

public class Sorting {

    public static class Student implements Comparable<Student>{
        private int rno;
        private String name;
        private int std;
        private int marks;

        public Student(String name, int rno, int std, int marks) {
            this.name = name;
            this.rno = rno;
            this.std = std;
            this.marks = marks;
        }

        public int getRno() {
            return rno;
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

        public int compareTo(Student s2) {
            if(getMarks() > s2.getMarks()) {
                return 1;
            }
            else if(getMarks() < s2.getMarks()) {
                return -1;
            }
            else {
                return 0;
            }
        }
    }
    public static void main(String[] args) {
        ArrayList<Student> arr = new ArrayList<Student>();
        arr.add(new Student("Rahul", 1, 10, 90));
        arr.add(new Student("Karan", 2, 10, 85));
        arr.add(new Student("Arjun", 4, 10, 75));
        arr.add(new Student("Shyam", 3, 10, 89));
        arr.add(new Student("Kiran", 50, 10, 96));
        arr.add(new Student("Tarun", 101, 10, 60));
        arr.add(new Student("Aman", 98, 10, 35));

        for(int i=0; i<arr.size(); i++) {
            Student s = arr.get(i);
            System.out.println(s.getRno() + "\t" + s.getName() + "\t" + s.getMarks() + "\t" + s.getStd());
        }
        Collections.sort(arr);
        System.out.println("-------");
        for(int i=0; i<arr.size(); i++) {
            Student s = arr.get(i);
            System.out.println(s.getRno() + "\t" + s.getName() + "\t" + s.getMarks() + "\t" + s.getStd());
        }
    }
}
