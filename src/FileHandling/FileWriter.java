package FileHandling;

import java.io.IOException;
import java.util.Scanner;

class FileWriter {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter name: ");
        String name = sc.nextLine();
        try {
            java.io.FileWriter fw = new java.io.FileWriter("");
            fw.write(name);
            fw.close();
            System.out.println("Successfully Done!");
        }catch (IOException e) {
            e.printStackTrace();
        }
    }
}
