package Oops;

import java.util.Arrays;

public class ArrayList {
    public static class Arraylist{
        int[] arr = new int[5];
        int size = 0;
        int idx = 0;

        void add(int ele) {
            if (size == arr.length) {
                int[] brr = Arrays.copyOf(arr, arr.length * 2);
                arr = new int[brr.length];
                arr = Arrays.copyOf(brr,brr.length);
                //OR
//                arr = brr;
            }
            arr[idx] = ele;
            idx++;
            size++;
        }
        int size() {
            return this.size;
        }

        void set(int idx, int ele) {
            arr[idx] = ele;
        }
    }
    public static void main(String[] args) {
        Arraylist arr = new Arraylist();
        arr.add(10);
        System.out.println(arr.size);
        arr.add(20);
        arr.add(30);
        arr.add(40);
        arr.add(50);
        System.out.println(arr.size);
        arr.add(60);
        arr.add(70);
        arr.add(80);
    }
}











//1.
//package TestApp;
//import java.sql.Array;
//import java.util.ArrayList;
//import java.util.Arrays;
//class Student {
//    private ArrayList<Integer> arr = new ArrayList<Integer>();
//    public void addGrades(int ele) {
//        if(ele>=0 && ele<=100) arr.add(ele);
//        else System.out.println("Envalid grade");
//    }
//    public ArrayList<Integer> getGrades() {
//        return arr;
//        Or return new ArrayList<>(arr);
//    }
//}
//
//public class TestFile {
//    public static void main(String[] args) {
//        Student s1 = new Student();
//        s1.addGrades(10);
//        s1.addGrades(20);
//        s1.addGrades(40);
//        System.out.println(s1.getGrades());
//    }
//}
//