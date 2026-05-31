//Dyanamic Dispatch
class A {
    void show() {
        System.out.println("A's show()");
    }
}

class B extends A {
    @Override
    void show() {
        System.out.println("B's show()");
    }
}

public class royal23 {
    public static void main(String[] args) {

        A a1 = new A();
        A a2 = new B();

        a1.show();
        a2.show();
    }
}