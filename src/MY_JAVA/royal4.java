import java.util.Scanner;

public class royal4 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int math, sci, ss, total;
        double avg;

        System.out.print("Enter marks of Maths: ");
        math = sc.nextInt();

        System.out.print("Enter marks of Science: ");
        sci = sc.nextInt();

        System.out.print("Enter marks of SS: ");
        ss = sc.nextInt();

        total = math + sci + ss;
        avg = total / 3.0;

        System.out.println("Avg Marks is " + avg);

        if (avg > 90) {
            System.out.println("A+ Grade");
        } else if (avg > 80) {
            System.out.println("A Grade");
        } else if (avg > 70) {
            System.out.println("B+ Grade");
        } else {
            System.out.println("Better luck next time");
        }
        sc.close();
    }
}