package YTeluskoChan;
//@FunctionalInterface    //interface which only use single function
//interface Telusko.A
//{
//    void show();
//}
//public class Demo {
//    public static void main(String[] args) {

/// /        Telusko.A obj = new Telusko.A()
/// /        {
/// /            public void show() {
/// /                System.out.println("in Telusko.A");
/// /            }
/// /        };
//        //Lambda expression only used with Functional interface(which only have single method)
//        Telusko.A obj =  () -> System.out.println("in Telusko.A");
//        obj.show();
//    }
//}


//@FunctionalInterface
//interface Telusko.A {
//    void show(int i);
//}
//public class Demo {
//    public static void main(String[] args) {
//        Telusko.A obj = i -> System.out.println("in Telusko.A " + i);
//        obj.show(5);
//    }
//}


@FunctionalInterface
interface A {
    int show(int i, int j);
}
public class FunInterAndLambda {
    public static void main(String[] args) {
//        Telusko.A obj = (i,j) -> {return i+j;};
        A obj = (i,j) -> i+j;
        int result = obj.show(5, 2);
        System.out.println(result);
    }
}