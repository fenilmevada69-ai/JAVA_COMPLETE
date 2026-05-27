package Threading;

public class CWHThreadRunable {

    public static class Thread11 implements Runnable{
        @Override
        public void run() {
            System.out.println("Thread1 is Cooking!");
            System.out.println("Thread1 is Cooking!");
            System.out.println("Thread1 is Cooking!");
            System.out.println("Thread1 is Cooking!");
            System.out.println("Thread1 is Cooking!");
            System.out.println("Thread1 is Cooking!");
            System.out.println("Thread1 is Cooking!");
        }
    }

    public static class Thread22 implements Runnable{
        @Override
        public void run() {
            System.out.println("Thread2 is Chatting!");
            System.out.println("Thread2 is Chatting!");
            System.out.println("Thread2 is Chatting!");
            System.out.println("Thread2 is Chatting!");
            System.out.println("Thread2 is Chatting!");
            System.out.println("Thread2 is Chatting!");
            System.out.println("Thread2 is Chatting!");
        }
    }

    public static void main(String[] args) {
        Thread11 bullet1 = new Thread11();
        Thread22 bullet2 = new Thread22();
        Thread gun1 = new Thread(bullet1);
        Thread gun2 = new Thread(bullet2);
        gun1.start();
        gun2.start();
        System.out.println("AS");
    }

}
