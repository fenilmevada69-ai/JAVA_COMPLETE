package FileHandling;

import java.io.*;

public class FileInput {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder();
        try(     //Auto Closable resource
                FileOutputStream fout = new FileOutputStream("main.txt")
        ){

            String s = "Fenil Mevada";
            byte[] by = s.getBytes();
            fout.write(by);

        }catch (FileNotFoundException e) {
            e.printStackTrace();
        }catch(IOException e) {
            e.printStackTrace();
        }
        System.out.println();
        System.out.println(sb.toString());
    }
}
