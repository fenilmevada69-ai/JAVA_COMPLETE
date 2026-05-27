package NewThread;

public class thread2 extends Thread {
    Table t = null;
    public thread2(Table resource){
        this.t = t;
    }
    @Override
    public void run() {
        t.printTable(10);
    }
}
