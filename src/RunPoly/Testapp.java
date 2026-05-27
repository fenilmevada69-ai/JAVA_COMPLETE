package RunPoly;

import java.util.Scanner;

public class Testapp {
    public static void main(String[] args) {
        System.out.println("1.Home");
        System.out.println("2.School");
        System.out.println("3.Org");
        System.out.println("4.Person");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();
        Person p = null;
        switch(choice) {
            case 1 : {
//                Home h1 = new Home();
//                h1.getBehave();
                p = new Home();
                p.getBehave();

                Home h1 =  (Home)p;
                h1.getBrunch();
                break;
            }
            case 2 : {
                School s1 = new School();
                s1.getBehave();
                break;
            }
            case 3 : {
                Org o1 = new Org();
                o1.getBehave();
                break;
            }
            case 4 : {
                Person p1 = new Person();
                p1.getBehave();
                break;
            }
        }

        sc.close();
    }
}
