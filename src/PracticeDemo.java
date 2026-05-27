import org.w3c.dom.ls.LSOutput;

public class PracticeDemo {

    static class Thread1 implements Runnable {
        @Override
        public void run() {
            for (int i = 0; i < 50; i++) {
                System.out.println(i);
            }
        }
    }

    public static void main(String[] args) {
        Thread1 bullet = new Thread1();
        Thread gun = new Thread(bullet);
        gun.start();
        gun.run();
    }
}