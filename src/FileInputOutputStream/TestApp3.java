package FileInputOutputStream;

import java.io.*;

public class TestApp3 {
    public static void main(String[] args) {



        //Read
        try(
            FileInputStream fin = new FileInputStream("C:\\Users\\Fenil Mevada\\IdeaProjects\\YAC\\studentrecord.txt");
            ObjectInputStream oin = new ObjectInputStream(fin);
        ){
            Student[] s = (Student[])oin.readObject();
            for(int i=0; i<s.length; i++) {
                System.out.println(s[i].getName() + " " + s[i].getRno() + " "  + s[i].getStd());
            }

        }catch (IOException | ClassNotFoundException e){
            e.printStackTrace();
        }

    }
}
