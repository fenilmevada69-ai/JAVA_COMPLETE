package NewThread;

public class thread1 extends Thread {
    Table t;

    public thread1(Table t)
    {
        this.t = t;
    }

    @Override
    public void run()
    {
        t.printTable(5);
    }
}
