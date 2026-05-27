package FinalBlock;

import java.util.Scanner;

public class TestApp2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter no1: ");
        int no1 = sc.nextInt();
        System.out.print("Enter no2: ");
        int no2 = sc.nextInt();

        try{
            int ans = no1 / no2;
        }
        catch (NullPointerException e) {
//            e.printStackTrace();
            System.out.println("Exception!");
        }
        finally {
            System.out.println("I am catch block!");
        }
        sc.close();
    }
}
