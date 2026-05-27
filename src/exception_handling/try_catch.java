package exception_handling;
import java.util.Scanner;
public class try_catch{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a: ");
        int a = sc.nextInt();
        System.out.print("Enter b: ");
        int b  = sc.nextInt();

        try {
            try {
                int div = a / b;
                System.out.println("Div is " + div);
            } catch (Exception e) {
                e.printStackTrace();
            }
            try {
                String s = null;
                System.out.println(s.length());
            } catch (Exception e) {
                e.printStackTrace();
            }
            try {
                int[] arr = new int[5];
                arr[5] = 10;
            } catch (Exception e) {
                e.printStackTrace();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println("End");
        sc.close();
    }
}







//Scanner sc = new Scanner(System.in);
//String s = "12345aa";
//        try {
//String s1 = "d";
//            System.out.println(s1.charAt(10));
//
//int x = Integer.parseInt(s);
//            System.out.println(x);
//
//String str = null;
//            System.out.println(str.length());
//
//int[] arr = new int[5];
//arr[5] = 100;
//        } catch (ArrayIndexOutOfBoundsException  | NumberFormatException  | ArithmeticException e2) {
//        System.out.println("Some String Exception!");
//        } catch (Exception e) {
//        System.out.println("Main Exception!");
//        }
//                sc.close();





//        Scanner sc = new Scanner(System.in);
//        String s = "12345aa";
//        try {
//
//            int x = Integer.parseInt(s);
//            System.out.println(x);
//
//            String str = null;
//            System.out.println(str.length());
//
//            int[] arr = new int[5];
//            arr[5] = 100;
//            } catch (ArrayIndexOutOfBoundsException  | NumberFormatException  | ArithmeticException e2) {
//            System.out.println("Some String Exception!");
//            } catch (Exception e) {
//            System.out.println("Main Exception!");
//            }
//        sc.close();