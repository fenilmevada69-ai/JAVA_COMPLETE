//package Clases;
//
//public class StaticThings {
//
//
//    public static void main(String[] args) {
//
//    }
//
//    //this is not dependent on object
//    static void fun() {
////        greeting(); //you cant use this because this requires an instance
////        greeting(); //but the function you are using it in does  not depend on instance
//
//        StaticThings obj = new StaticThings();
//        obj.greeting();
//    }
//
//    //We know that something that is not static, belongs to an object
//    // this does belong to an instance (object)
//    void greeting() {
//        System.out.println("Hellow World!");
//    }
//}




package Clases;
//What if you want initialise static variables --> use static block
public class StaticThings {
    static int a = 4;
    static int b;

    //will only run ones, when the first object is created i.e -> class is loaded for first time!
    static{
        System.out.println("I am static block!");
        b = a * 3;
    }

    public static void main(String[] args) {
        StaticThings obj1 = new StaticThings();
        System.out.println(StaticThings.a + " " + StaticThings.b);
        StaticThings.b += 3;
        System.out.println(StaticThings.a + " " + StaticThings.b);

        StaticThings obj2 = new StaticThings();
        System.out.println(StaticThings.a + " " + StaticThings.b);
    }
}
