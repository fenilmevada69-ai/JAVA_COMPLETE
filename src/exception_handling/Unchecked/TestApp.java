package exception_handling.Unchecked;

import com.sun.security.jgss.GSSUtil;
import exception_handling.Checked.InvalidAgeException;

import java.util.Scanner;

public class TestApp {
    public static void isValidAge(int age) {
        if(age < 18) {
            throw new InvalidAgeException("Pls enter valid age!");
        }
        else  {
            System.out.println("Welcome to Vote!");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter age: ");
        int age = sc.nextInt();
        try{
            isValidAge(age);
        }catch (InvalidAgeException e) {
            System.out.println("Catch Block!");
        }

        sc.close();
    }
}
