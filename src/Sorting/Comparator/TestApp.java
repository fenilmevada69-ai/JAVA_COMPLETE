package Sorting.Comparator;

import Sorting.Comparator.Student;

import java.util.ArrayList;
import java.util.Collections;

public class TestApp {
    public static void print(ArrayList<Student> arr) {
        for (int i = 0; i < arr.size(); i++) {
            Student s = arr.get(i);
            System.out.println(s.getMarks() + " " + s.getName() + " " + s.getRno() + " " + s.getStd());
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
        print(arr);
        System.out.println("============Marks Wise Sort=========");
//        Collections.sort(arr, new MarksWiseComparator());
//        Collections.sort(arr, new NameWiseComparator());
        Collections.sort(arr, new RollWiseComparator());
        print(arr);
    }
}
