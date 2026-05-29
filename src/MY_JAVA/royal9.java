import java.util.Scanner;
public class royal9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a[] = new int[5];
        int val,found=0;
        for(int i=0; i<a.length; i++) {
            System.out.print("Enter a["+i+"]: ");
            a[i] = sc.nextInt();
        }
        for(int i=0; i<a.length; i++) {
            System.out.println("a["+i+"]: " + a[i]);
        }
        System.out.print("Enter the value to be searched: ");
        val = sc.nextInt();
        for(int i=0; i<a.length; i++) {
            if(a[i]==val) {
                found = 1;
                System.out.println("Val " + val + " is found at index " + i);
                break;
            }
        }
        if(found==0) {
            System.out.println("Val " + val + " is not found in the array");
        }
        sc.close();
    }   
}