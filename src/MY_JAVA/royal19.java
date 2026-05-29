//Abstraction

public class royal19{

    abstract class Animal{
        public abstract void walks();
    }

    public static class Horse extends Animal {
        public void walks() {
            System.out.println("Horse Walks");
        }
    } 

    public static class Dog extends Animal {
        public void walks() {
            System.out.println("Dog Walks");
        }
    }

    public static void main(String[] args) {
        Animal a1 = new Animal();
        Animal a2 = new Horse();
        Animal a3 = new Dog();
        a1.walks();
        a2.walks();
        a3.walks();
    }
}