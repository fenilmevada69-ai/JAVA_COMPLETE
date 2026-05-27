package FileInputOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
public class TestApp4 {

    public static void main(String[] args) {

//        Student s = new Student("Rahul", 101, 12);
//        try {
//            FileOutputStream fout = new FileOutputStream("");
//            ObjectOutputStream out = new ObjectOutputStream(fout);
//            out.writeObject(s);
//            System.out.println("Scucces");
//        }catch (IOException e) {
//            e.printStackTrace();
//        }
        Student[] s = {
                new Student("Rahul",101, 12),
                new Student("Arjun", 102, 11),
                new Student("Ankur", 103, 13)
        };
        try {
            FileOutputStream fout = new FileOutputStream("");
            ObjectOutputStream out = new ObjectOutputStream(fout);
            out.writeObject(s);
            System.out.println("Scucces");
        }catch (IOException e) {
            e.printStackTrace();
        }

    }

}
