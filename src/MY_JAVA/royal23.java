//Dyanamic Dispatch
class A {

}

class B extends A{

}

public class Royal {
    public static void main(String[] args) {
        A a1 = new A();
        A a2 = new B();
    }
}