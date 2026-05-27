package Clases.SingletonClass;

public class Singleton {
    private Singleton() {

    }
    private static Singleton obj = null;

    public static Singleton getIntance() {
        if(obj == null) {
            System.out.println("Object Created!");
            obj = new Singleton();
            return obj;
        }
        System.out.println("Object Already There!");
        return obj;
    }
}