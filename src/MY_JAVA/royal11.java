// import java.util.Scanner;
// public class royal11
// {
//     public static void main(String[] args)
//     {
//         Scanner sc = new Scanner(System.in);
//         int a[][] = new int[2][3];
//         for(int i=0; i<a.length; i++) {
//             for(int j=0; j<a[i].length; j++) {
//                 System.out.print("Enter a["+i+"]["+j+"]");
//                 a[i][j] = sc.nextInt();
//             }
//         }
//         System.out.println("Elements: ");
//         for(int i=0; i<a.length; i++) {
//             for(int j=0; j<a[i].length; j++) {
//                 System.out.println("a["+i+"]["+j+"] : " + a[i][j]);
//             }
//         }
//         sc.close();
//     }
// }



//2d array


// import java.util.Scanner;
// public class royal11
// {
//     public static void main(String[] args)
//     {
//         Scanner sc = new Scanner(System.in);
//         int a[][] = new int[3][3];
//         for(int i=0; i<a.length; i++) {
//             for(int j=0; j<a[i].length; j++) {
//                 System.out.print("Enter a["+i+"]["+j+"]: ");
//                 a[i][j] = sc.nextInt();
//             }
//         }
//         System.out.println("Elements: ");
//         for(int i=0; i<a.length; i++) {
//             for(int j=0; j<a[i].length; j++) {
//                 System.out.println("a["+i+"]["+j+"]: " + a[i][j]);
//             }
//         }
//         sc.close();
//     }
// }




//3d array


import java.util.Scanner;
public class royal11
{
    public static void main(String[] args)
    {
        //3 - student
        //2 - sem
        //4 - subject
        Scanner sc = new Scanner(System.in);
        int a[][][] = new int[3][2][4];
        for(int i=0; i<a.length; i++) {
            for(int j=0; j<a[i].length; j++) {
                for(int k=0; k<a[i][j].length; k++) {
                    System.out.print("Enter a["+i+"]["+j+"]["+k+"]: ");
                    a[i][j][k] = sc.nextInt();
                }
            }
        }
        System.out.println("Elements: ");
        for(int i=0; i<a.length; i++) {
            for(int j=0; j<a[i].length; j++) {
                for(int k=0; k<a[i][j].length; k++) {
                    System.out.println("a["+i+"]["+j+"]["+k+"]: " + a[i][j][k]);
                }
            }
        }
        sc.close();
    }
}