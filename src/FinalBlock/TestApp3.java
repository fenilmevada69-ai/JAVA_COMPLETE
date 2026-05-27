package FinalBlock;

import java.util.Scanner;

public class TestApp3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter no1: ");
        int no1 = sc.nextInt();
        System.out.print("Enter no2: ");
        int no2 = sc.nextInt();

        try{
            int ans = no1 / no2;
        }
        finally {
            System.out.println("I am catch block!");
        }
        sc.close();
    }
}
