// import java.util.Scanner;
// public class royal6 {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter day(1-7): ");
//         int day = sc.nextInt();
//         String result = switch(day) {
//             case 1 -> "Monday";
//             case 2 -> "Tuesday";
//             case 3 -> "Wednesday";
//             case 4 -> "Thursday";
//             case 5 -> "Friday";
//             case 6 -> "Saturday";
//             case 7 -> "Sunday";
//             default -> "Invalid";
//         };
//         System.out.println("Day... " + result);
//     }
// }






// import java.util.Scanner;
// public class royal6 {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int num = 3;
//         String result = switch(num) {
//             case 1,3,5,7,9 -> "Odd";
//             case 2,4,6,8 -> "Even";
//             default -> "Invlaid";
//         };
//         System.out.println(result);
//     }
// }






import java.util.Scanner;
public class royal6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int marks = 85;
        String grade = switch(marks / 10) {
            case 10,9 -> {
                System.out.println("Excelent");
                yield "A";
            }
            case 8 -> {
                System.out.println("Very Good");
                yield "B";
            }
            default -> "C";
        };
        System.out.println("Marks--->" + grade);
    }
}