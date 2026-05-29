                            //Polymorphism
                            
//Compile time polymorphism                 //Run time polymorphism
//static binding                            //dynamic binding
//early binding                             //late binding      
//method overloading                        //method overriding

import java.util.Scanner;

public class royal22 {
    // public static void addFun(int a, int b) {
        // System.out.println("(Int)Sum of " + a + " and " + b + " is " + (a+b));
    // }
    // public static void addFun(float a, float b) {
    //     System.out.println("(float)Sum of " + a + " and " + b + " is " + (a+b));
    // }
    public static void addFun(double a, double b) {
        System.out.println("(double)Sum of " + a + " and " + b + " is " + (a+b));
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a: ");
        int a = sc.nextInt();
        System.out.print("Enter b: ");
        int b = sc.nextInt();
        addFun(a, b);
        sc.close();
    }
}

//type promotion rule(Method Overloading)
//boolean ---- X
            //byte
            //short
    //char------//int
            //long
            //float
            //double

//Real life application....
//Process payment
//1.upi
//2.credit card
//3.debit card
//4.wallet app