package FileHandling;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class FileOutput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter string: ");
        String str = sc.nextLine();
        try{
            FileOutputStream fout = new FileOutputStream("");
            byte[] by = str.getBytes();
            fout.write(by);
            fout.close();
        }catch (IOException e) {
            e.printStackTrace();
        }
        sc.close();
    }
}
