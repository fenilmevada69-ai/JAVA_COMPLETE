package exception_handling.Checked;

import java.util.Scanner;

public class TestApp {
    public static void isValidAge(int age) throws InvalidAgeException {
        if(age < 18) {
            throw new InvalidAgeException("Your age is invalid pls enter valid age!");
        }
        else {
            System.out.println("Welcome to vote!");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter age: ");
        int age = sc.nextInt();

        try {
            isValidAge(age);
        } catch (InvalidAgeException e) {
            System.out.println("Catch Block!");
            e.printStackTrace();
        }
        sc.close();
    }
}
