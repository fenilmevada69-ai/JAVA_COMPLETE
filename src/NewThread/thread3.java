package NewThread;

public class thread3 extends Thread {
    Table t = null;
    public thread3(Table t) {
        this.t = t;
    }
    @Override
    public void run() {
        t.printTable(15);
    }
}
