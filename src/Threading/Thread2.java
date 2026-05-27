package Threading;

public class Thread2 extends Thread {
    @Override
    public void run() {
        for(int i=1; i<=3; i++) {
            try
            {
                Thread.sleep(500);
            }catch (InterruptedException e)
            {
                e.printStackTrace();
            }
            System.out.println("I : " + i + "-----" + Thread.currentThread().getName());
        }
    }

    public static void main() throws InterruptedException {
        System.out.println("Thread.currentThread().getName(): " + Thread.currentThread().getName());

        Thread2 t1 = new Thread2();
        Thread2 t2 = new Thread2();
        Thread2 t3 = new Thread2();
        t1.setPriority(Thread.MAX_PRIORITY);
        t1.run();
        t1.join();
        t2.run();
        t3.run();

//        t1.start();
//        t2.start();
//        t3.start();
    }
}
