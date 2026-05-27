package Threading;

public class CWHThreadPriority {

    static class MyThread extends Thread{
        public MyThread(String name) {
            super(name);
        }

        @Override
        public void run() {
//            System.out.println("Thank you: " + this.getName());

            while(true) {
                System.out.println("Thank you : " + this.getName());
            }
        }
    }

    public static void main(String[] args) {
        MyThread t1 = new MyThread("Haryy");
        MyThread t2 = new MyThread("Shubham");
        MyThread t3 = new MyThread("Manav");
        MyThread t4 = new MyThread("Karana");
        MyThread t5 = new MyThread("Arjun");

        //by default --> NORM_PRIORITY
        t1.setPriority(Thread.MAX_PRIORITY);
        t2.setPriority(Thread.MIN_PRIORITY);
        t3.setPriority(Thread.MIN_PRIORITY);
        t4.setPriority(Thread.MIN_PRIORITY);
        t5.setPriority(Thread.NORM_PRIORITY);

        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();
    }

}
