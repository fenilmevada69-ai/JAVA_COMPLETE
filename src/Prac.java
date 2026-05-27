//public ---> all package
//private ---> same class
//protected ---> private but public in derived
//default ---> same package




//public class Prac {
//    public static void main(String[] args)
//      {
//        int arr[] = new int[5]{1,2,3,4,5};
//        int arr[] = {1,2,3,4,55};
//        String a = new String("First String");
//        String b = "Second string";
//        System.out.println(b.contains("stri"));
//        System.out.println(b.toLowerCase());
//        System.out.println(b.toUpperCase());
//        System.out.println(b.startsWith("Second"));
//        System.out.println(b.endsWith(" string"));
//        System.out.println(b.indexOf("string"));
//        //byte > short > int > long > float > double
//        System.out.println(Math.max(10, 2));
//        System.out.println(Math.round(24.85F));
//        System.out.println(Math.floor(4.5));
//        System.out.println(Math.ceil(4.5));
//        System.out.println(Math.sqrt(36));
//        System.out.println(Math.pow(2, 3));
//        System.out.println(Math.abs(Math.floor(Math.random() * 100)));
//        int $trr = 3;
//        int x = 10;
//        int y = (x == 5) ? 1 : 0;
//        int f = 10;
//        f = 7;
//    }
//}




//print if num is odd or even using bitwise operator....
//public class Prac{
//    /**
//     * This is my main method(its java docs comment)
//     * @param args
//     */
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int arr[] = new int[10];
//        int[] brr = new int[10];
//        int num;
//        System.out.print("Enter num: ");
//        num = sc.nextInt();
//        if ((num & 1) == 1) System.out.println(num + " is odd num!");
//        else System.out.println(num + " is even num!");
//        sc.close();
//    }
//}


//public class Prac {
//    public static int lcm(int a, int b) {
//        for(int i=1; i<=a*b; i++) {
//            if(i%a==0 && i%b==0) {
//                return i;
//            }
//        }
//        return 0;
//    }
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.print("Enter a: ");
//        int a = sc.nextInt();
//        System.out.print("Enter b: ");
//        int b = sc.nextInt();
//        System.out.println("LCM of " + a + " and " + b + " is " + lcm(a,b));
//        sc.close();
//    }
//}



//void main() {
//    // for value comparision use .equals()
//    // == compares addresses of two strings(it is used for only primitive data types
//    String str1 = "abc";
//    String str2 = "abc";
//    System.out.println(str1==str2);
//}



//void main() {
//    int marks = 45;
//    String name = "Tarun";
//    System.out.println("Hello " + name + " your marks are: " + marks);
//    //To save memory from to many strings
//    System.out.printf("Hello %s your marks are: %d",name,marks);
//}






//public class practice {
//    public static void main(String[] args) {
//        int[] arr = {1,2,34,5,6,88,1};
//        Arrays.sort(arr);
//        for(int val : arr) {
//            System.out.printf("%d ",val);
//        }
//        System.out.println();
//        String s = "Hellow World!";
//        System.out.println(s.contains("World"));
//        System.out.println(s.toLowerCase());
//        System.out.println(s.toUpperCase());
//        System.out.println(s.indexOf("Wor"));
//        System.out.println(s.startsWith("Hel"));
//        System.out.println(s.endsWith("!"));
//        System.out.println(s.charAt(0));
//        System.out.println(s.substring(1, 4));
//        System.out.println(s.replace('l', 'p'));
//        System.out.println(s.length());
//        System.out.println(Math.max(5, 6));
//        System.out.println(Math.ceil(3.2));
//        System.out.println(Math.floor(3.2));
//        System.out.println(Math.min(3, 2));
//        System.out.println(Math.random());
//        System.out.println(Math.abs(-9));
//        System.out.println(Math.sqrt(36));
//        System.out.println((int)Math.cbrt(27));
//        System.out.println(Math.pow(2, 3));
//        String s1 = new String("Hellow");
//        String s2 = new String("Hellow");
//        System.out.println(s1.equals(s2));
//        System.out.println(s1.equalsIgnoreCases(s2));
//        System.out.printf("Hello  guys how are you %d %.2f", 2, 3.3);
//    }
//}













//import java.util.Arrays;
//
//public class TestFile {
//    static void main() {
//
//        String s1 = "Rahul Sir";
//        System.out.println(s1.toUpperCase());
//        System.out.println(s1.toLowerCase());
//
//        String s2 = " ";
//        System.out.println(s2.isEmpty());
//        System.out.println(s2.isBlank());
//        char[] val = s1.toCharArray();
//        for (int i = 0; i < val.length; i++) {
//            System.out.print(val[i] + " ");
//        }System.out.println();
//
//        String s3 = "repeat";
//        System.out.println(s3.repeat(3));
//        byte[] b = s3.getBytes();
//        for (int i = 0; i < b.length; i++) {
//            System.out.print(b[i] + " ");
//        }System.out.println();
//
//        String s4 = "This will split the String";
//        //These methods returns String arrays
//        //so there 2 methods
//        String arr[] = s4.split("split");
//        System.out.println(s4.split("split"));
//        System.out.println(Arrays.toString(s4.split("split")));
//        for(int i=0; i<arr.length; i++) {
//            System.out.print(arr[i]);
//        }System.out.println();
//
//        String s5 = "  roya  l   ";
//        System.out.println(s5.trim());
//
//        String s6 = "string1";
//        System.out.println(s6.concat("string2"));
//
//        String s7 = "Substring";
//        System.out.println(s7.substring(6));
//        System.out.println(s7.substring(6, 8));
//
//        String s8 = "Index Finding";
//        System.out.println(s8.lastIndexOf("in"));
//        System.out.println(s8.indexOf("in"));
//
//        String s9 = "Starts With";
//        System.out.println(s9.startsWith("S"));
//        System.out.println(s9.endsWith("S"));
//
//        String s10 = "Contains";
//        System.out.println(s10.contains("tain"));
//
//        String s11 = "Compares";
//        String s12 = "compares";
//        System.out.println(s11.compareTo(s12));
//        System.out.println(s11.compareToIgnoreCase(s12));
//
//        String s13 = "Hellolololo";
//        System.out.println(s13.replace('l', 'p'));
//        System.out.println(s13.replaceFirst("lo", "p"));
//        System.out.println(s13.replaceAll("lo", "p"));
//    }
//}