package NewThread;

public class Runablethrad {
    public static void main(String[] args)
    {
        Table resource = new Table();

        thread1 t1 = new thread1(resource);
        thread2 t2 = new thread2(resource);
        thread3 t3 = new thread3(resource);

        t1.start();
        t2.start();
        t3.start();
    }
}