package Threading;

public class Thread1 extends Thread {
    @Override
    public void run() {
        System.out.println("Hi i am Thread: " + Thread.currentThread().getId() + "---" + Thread.currentThread().getName());
    }

    public static void main(String[] args) {
        Thread1 t1 = new Thread1();
        Thread1 t2 = new Thread1();
        Thread1 t3 = new Thread1();
        Thread1 t4 = new Thread1();
        Thread1 t5 = new Thread1();
        Thread1 t6 = new Thread1();


        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();
        t6.start();
    }
}
