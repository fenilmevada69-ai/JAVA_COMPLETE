//package Clases;
//public class A {
//    private int no = 1000;
//    //Member inner class
//    class B{
//        void show() {
//            System.out.println("No : " + no);
//        }
//    }
//    public static void main(String[] args) {
//        A objA = new A();
//        A.B objB = objA.new B();
//        objB.show();
//    }
//}





package Clases;
public class A {
    public static class Student {
        String name;
        Student(String name) {
            this.name = name;
        }

        @Override
        protected void finalize() throws Throwable {
            System.out.println("Object is Destroyed!");
        }
    }

    public static void main(String[] args) {

        Student obj;
        for(int i=0; i<=1000000; i++) {
            obj = new Student("Random name");
        }


//        final Student s1 = new Student("MY Name");
//        System.out.println(s1.name);
//        s1.name = "New Name";
//        System.out.println(s1.name);
//        s1 = new Student("Hellow");   //When a non primitive is final you cannot reasign it!
    }
}
