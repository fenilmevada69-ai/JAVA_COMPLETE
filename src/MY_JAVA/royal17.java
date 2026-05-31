class Person{
    public String name;
    Person(String name) {
        this.name = name;
    }
};

class Students extends Person {
    public int roll, std;

    Students(String name, int roll, int std) {
        super(name);
        this.roll = roll;
        this.std = std;
    }
};

public class royal17{
    public static void main(String[] args) {
        Students s = new Students("Aman", 101, 12);
        System.out.println(s.name);
        System.out.println(s.roll);
        System.out.println(s.std);
    }
}