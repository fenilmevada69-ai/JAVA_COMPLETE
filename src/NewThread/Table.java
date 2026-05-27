//package NewThread;
//
//public class Table {
//    public void printTable(int no) {
//        for (int i=1; i<=10; i++) {
//            try{
//                Thread.sleep(500);
//            }catch (InterruptedException e) {
//                e.printStackTrace();
//            }
//            System.out.println(no + " * " + i + " = " + (no*i) + "----" + Thread.currentThread().getName());
//        }
//    }
//}




package NewThread;

public class Table {
    //synchronised ---> at time single thread execute!


    public void printTable(int no) // without synchronized
    {
        for (int i = 0; i < 10; i++)
        {
            try
            {
                Thread.sleep(500);
            } catch (InterruptedException e)
            {
                e.printStackTrace();
            }
            System.out.println(no+ " * " +i+" = "+ (no*i) + "----" + Thread.currentThread().getName());
        }
    }


//    public synchronized void printTable(int no) {
//        for (int i = 1; i <= 10; i++) {
//            try {
//                Thread.sleep(500);
//            } catch (InterruptedException e) {
//                e.printStackTrace();
//            }
//            System.out.println(no + " * " + i + " = " + (no * i) + "----" + Thread.currentThread().getName());
//        }
//    }
}