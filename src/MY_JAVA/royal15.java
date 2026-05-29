import java.util.Scanner;
import java.util.Arrays;

public class royal15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Primitive type
        // byte age = 30;              //(-128 to 127)
        // int phone = 123456789;      //(-2147483648 to 2147483647)
        // long phone2 = 1234567890L;  //(-9223372036854775808 to 9223372036854775807)
        // float pi = 3.14F;           //(-3.4028235E38 to 3.4028235E38)
        // char letter = '@';          //('\u0000' to '\uFFFF')
        // boolean isAdult = true;     //true or false


        //Non-primitive type / reference data types 
        //1. have some methods
        //2. declared using new keyword
        //but in String it is not compulsory to use new keyword
        //Strings are immutable in JAVA
        String name = "Aman";
        System.out.println(name.length());
        String fname = new String("AMAN"); 
        System.out.println(fname);
        String friend = new String("Appu");
        System.out.println(friend);
        String lname = "Dhatarwal";
        String fullname = fname + " and " + lname;
        System.out.println(fullname);
        System.out.println(fname.charAt(0));
        String newString = fname.replace('A', 'B');
        System.out.println(newString);
        System.out.println(fname);
        System.out.println(fullname.substring(0, 3));


        //Arrays - non-primitive type
        //Note : In java if variables are not initialized then by default it is initialized with 0, false, null....
        int a[] = new int[3];
        a[0] = 4;
        a[1] = 3;
        a[2] = 2;
        //length
        System.out.println(a.length);
        Arrays.sort(a);
        for(int i=0; i<a.length; i++) {
            System.out.println(a[i]);
        }
        int[] marks = {1,2,3,4,5,6,7};
        System.out.println(marks[0]);
        int[][] finalMarks = {{1,2,3},{4,5,6}};
        System.out.println(finalMarks[0][1]);
        sc.close();
    }
}