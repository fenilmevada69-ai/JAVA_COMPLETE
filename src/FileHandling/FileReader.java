package FileHandling;

import java.io.FileNotFoundException;
import java.io.IOException;

class FileReader {
    public static void main(String[] args) {
        StringBuilder s = new StringBuilder();
        try {
            java.io.FileReader fw = new java.io.FileReader("C:\\Users\\Fenil Mevada\\IdeaProjects\\YAC\\morning.txt");
            int temp;
            while((temp=fw.read()) != -1) {
                s.append((char)temp);
            }
            System.out.println(s);
            fw.close();
            System.out.println("Successfully Done!");
        }catch (FileNotFoundException e) {
            e.printStackTrace();
        }catch (IOException e) {
            e.printStackTrace();
        }
    }
}
