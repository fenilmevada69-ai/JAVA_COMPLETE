package YTeluskoChan;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
//public class Stream {
//    public static void main(String[] args) {
//        List<Integer> arr = Arrays.asList(4,5,7,3,2,6);
//        arr.forEach((n) -> System.out.println(n));
//        //Consumer is an interface infact its functionalInterface so u can use lambda expressions
//        Consumer<Integer> con = new Consumer<Integer>() {
//            @Override
//            public void accept(Integer n)
//            {
//                System.out.print(n + " ");
//            }
//        };
//        arr.forEach(con);
//    }
//}


import java.util.Arrays;
import java.util.List;
public class Stream {
    public static void main(String[] args) {
        List<Integer> arr = Arrays.asList(2, 4, 5, 7, 8, 9, 1, 3, 6);
//        Stream<Integer> s1 = arr.stream();
//        Stream<Integer> s2 = s1.filter(n -> n%2==0);
//        Stream<Integer> s3 = s2.map(n -> n * 2);
//        int sum = s3.reduce(0, (c, e) -> c + e);

        //use mapToInt rather than map for optimisation
        int sum = arr.stream().filter(n -> n%2==0).mapToInt(n -> n*2).reduce(0, (c,e) -> c+e);
        int s = arr.stream().filter(n -> n%2==0).mapToInt(n -> n*2).sum();  //even simpler
        System.out.println(s);
        System.out.println(sum);//it returns Integer

        java.util.stream.Stream<Integer> sortedValues = arr.stream().filter(n -> n%2==0).sorted();
        sortedValues.forEach(n -> System.out.print(n + " "));
     }
}