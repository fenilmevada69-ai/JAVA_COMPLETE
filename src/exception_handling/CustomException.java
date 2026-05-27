package exception_handling;

import java.util.Scanner;

class WrongAge extends RuntimeException {
    public WrongAge(String msg) {
        super(msg);
    }
}

public class CustomException {

    public static void isVlaidAge(int age) {
        if(age < 18) {
            throw new WrongAge("Some Exception");
        }
        else  {
            System.out.println("welcome to Vote");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();
        try {
            isVlaidAge(age);
        } catch (WrongAge e) {
            String s = e.getMessage();
            System.out.println(s);
        }
    }
}