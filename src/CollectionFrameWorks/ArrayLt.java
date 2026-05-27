package CollectionFrameWorks;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class ArrayLt {
    public static class Student {
        private int rno;
        private String name;
        private transient int std;

        Student(String name, int rno, int std) {
            this.name = name;
            this.rno = rno;
            this.std = std;
        }

        int getRno() {return this.rno;};
        int getStd() {return this.std;};
        String getName() {return  this.name;};
        public String toString() {
            return "==>" + this.getRno() + " " + this.getName() + " " + this.getStd();
        }
    }
    public static void main(String[] args) {
        ArrayList arr = new ArrayList();
        arr.add(true);
        arr.add('Z');
        arr.add(1);
        arr.add(1010);
        arr.add("String");
        arr.add(101022L);
        arr.add(32.3f);
        arr.add(90.99);
        Student s = new Student("Kunal", 101, 12);
        arr.add(s);

//        for(int i=0; i<arr.size(); i++) {
//            Object s1 = arr.get(i);
//            System.out.println(s1);
//        }


        //Standard For Loop
//        for(int i=0; i<arr.size(); i++) {
//            Object obj = arr.get(i);
//            if(obj instanceof Student) {
//                Student s1 = (Student)obj;
//                System.out.println(s1.getRno() + " " + s1.getName() + " " + s1.getStd());
//            }
//            else  {
//                System.out.println(obj);
//            }
//        }

        //Advance For Loop
//        for(Object obj : arr) {
//            if(obj instanceof Student) {
//                Student s1 = (Student)obj;
//                System.out.println(s1.getRno() + " " + s1.getName() + " " + s1.getStd());
//            }
//            else  {
//                System.out.println(obj);
//            }
//        }


        Iterator itr = arr.iterator();
        while (itr.hasNext()) {
            Object obj = itr.next();
            if (obj instanceof Student) {
                Student s1 = (Student) obj;
                System.out.println(s1.getRno() + " " + s1.getName() + " " + s1.getStd());
            } else {
                System.out.println(obj);
            }
        }
    }
}

























//package Prac;
//
//import java.util.ArrayList;
//import java.util.Scanner;
//
//public class Prac {
//
//    public static class Student {
//        private int rno;
//        private String name;
//        private int std;
//
//        Student(String name, int rno, int std) {
//            this.name = name;
//            this.rno = rno;
//            this.std = std;
//        }
//
//        int getRno() {return this.rno;};
//        int getStd() {return this.std;};
//        String getName() {return  this.name;};
//        public String toString() {
//            return "==>" + this.getRno() + " " + this.getName() + " " + this.getStd();
//        }
//        void update(Scanner sc) {
//            System.out.print("Enter name: ");
//            this.name = sc.nextLine();
//            System.out.print("Enter rno: ");
//            this.rno = sc.nextInt();
//            System.out.print("Enter std: ");
//            this.std = sc.nextInt();
//            sc.nextLine();
//        }
//    }
//
//    public static void main(String[] args) {
//        ArrayList<Student> arr = new ArrayList<Student>();
//        Scanner sc = new Scanner(System.in);
//        Student s = null;
//
//        while (true){
//            System.out.println("1.Insert");
//            System.out.println("2.Update");
//            System.out.println("3.Delete");
//            System.out.println("4.Search");
//            System.out.println("5.Display");
//            System.out.println("6.Exit");
//            System.out.print("Enter your choice: ");
//            int ch = sc.nextInt();
//            sc.nextLine();
//
//            switch (ch) {
//                case 1: {
//                    System.out.print("Enter name: ");
//                    String name = sc.nextLine();
//                    System.out.print("Enter Rno: ");
//                    int rno = sc.nextInt();
//                    System.out.print("Enter Std: ");
//                    int std = sc.nextInt();
//                    arr.add(new Student(name, rno, std));
//                    System.out.println("Record Successfully inserted!");
//                    break;
//                }
//                case 2: {
//                    System.out.print("Enter rno which you want to update");
//                    int rno = sc.nextInt();
//                    sc.nextLine();
//                    boolean flag = false;
//                    for(int i=0; i<arr.size(); i++) {
//                        if (rno == arr.get(i).getRno()) {
//                            s = arr.get(i);
//                            flag = true;
//                            s.update(sc);
//                            break;
//                        }
//                    }
//                    if(!flag) System.out.println("Rno not Found!");
//                    break;
//                }
//                case 3 : {
//                    System.out.print("Enter rno which u want to delete: ");
//                    boolean flag = false;
//                    int rno = sc.nextInt();
//                    for(int i=0; i<arr.size(); i++){
//                        if(rno == arr.get(i).getRno()) {
//                            flag = true;
//                            arr.remove(i);
//                            break;
//                        }
//                    }
//                    if(flag) {
//                        System.out.println("Successfully removed!");
//                    }else  {
//                        System.out.println("Record Not Found!");
//                    }
//                    break;
//                }
//                case 4:  {
//                    System.out.print("Enter rno to search: ");
//                    int r = sc.nextInt();
//                    boolean flag = false;
//                    for(int i=0; i<arr.size(); i++) {
//                        if(r == arr.get(i).getRno()) {
//                            s = arr.get(i);
//                            flag = true;
//                            System.out.println(s.getName() + " " + s.getStd() + " " + s.getRno());
//                            break;
//                        }
//                    }
//                    if(!flag) System.out.println("Rno not found!");
//                    break;
//                }
//                case 5: {
//                    System.out.println("---Display---");
//                    for (int i = 0; i < arr.size(); i++) {
//                        s = arr.get(i);
//                        System.out.println(s.getName() + " " + s.getRno() + " " + s.getStd());
//                    }
//                    break;
//                }
//                case 6: {
//                    System.out.println("Exiting...");
//                    sc.close();
//                    System.exit(0);
//                }
//            }
//        }
//    }
//}
