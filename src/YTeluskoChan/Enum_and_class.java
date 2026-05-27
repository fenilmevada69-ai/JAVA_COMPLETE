package YTeluskoChan;
//abstract class Telusko.A{
//    abstract void show();
//    abstract void config();
//}
//
//public class Demo {
//
//    public static void main(String[] args) {
//        Telusko.A obj = new Telusko.A()
//        {   ///known as anonymous inner class
//            public void show() {
//                System.out.println("in new Telusko.A");
//            }
//            public void config() {
//                System.out.println("Configing");
//            }
//        };
//        obj.show();
//    }
//}


//import java.util.Arrays;
//enum Status {
//    //In java it starts from 0 in others langauge starts from 1
//    Running,
//    Failed,
//    Pending,
//    Success,
//}
//public class Demo {
//    public static void main(String[] args) {
//        int i = 5;
//        Status s = Status.Success;
//        System.out.println(s);
//        System.out.println(s.ordinal());
//
//        Status[] sall = Status.values();
//        System.out.println(Arrays.toString(sall));
//        for(Status val : sall) {
//            System.out.println(val + "-->" + val.ordinal());
//        }
//    }
//}





enum Laptop{
    MacBook(20000),
    Surface,
    ThinkPad(30000),
    XPS(40000);

    private int price;
    Laptop() {
        this.price = 500;
    }
    Laptop(int price) {
        this.price = price;
    }
    int getPrice() {
        return this.price;
    }
}
public class Enum_and_class{
    void main(String[] args) {
        Laptop l = Laptop.MacBook;
        System.out.println(l +  "-->" + l.getPrice());

        System.out.println("--------All-------");
        Laptop[] lall = Laptop.values();
        for(Laptop vall : lall) {
            System.out.println(vall + "-->" + vall.getPrice());
        }
    }
}