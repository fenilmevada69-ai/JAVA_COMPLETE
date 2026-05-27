package Clases.SingletonClass;

public class TestApp {
    public static void main(String[] args) {
        Singleton obj1 = Singleton.getIntance();
        Singleton obj2 = Singleton.getIntance();
        Singleton obj3 = Singleton.getIntance();
    }
}
