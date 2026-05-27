package Threading;

public class CWHThreadConstructor {

    static class MyThread extends Thread {
        MyThread(String name) {
            super(name);
        }

        @Override
        public void run() {
            System.out.println("Thank you!");
        }
    }

    public static void main(String[] args) {
        MyThread t1 = new MyThread("HARRy");
        MyThread t2 = new MyThread("RAjata");
        t1.start();
        t2.start();
        System.out.println("t1 id: " + t1.getId());
        System.out.println("t2 id: " + t2.getId());
        System.out.println("t1 name: " + t1.getName());
        System.out.println("t2 name: " + t2.getName());
    }
}
