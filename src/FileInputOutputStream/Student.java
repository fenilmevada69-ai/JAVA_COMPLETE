package FileInputOutputStream;

import java.io.Serializable;

class Student implements Serializable {
    private int rno;
    private String name;
    private transient int std;

    Student(String name, int rno, int std) {
        this.name = name;
        this.rno = rno;
        this.std = std;
    }

    int getRno() {return this.rno;};
    int getStd() {return this.std;};
    String getName() {return  this.name;};
}
