//Abstractions
//1.  0 - 100% Abstraction      ----> using abstract class
//2.  100% Abstraction          ----> using interface(pure abstraction)


import javax.xml.validation.Validator;

abstract class Car {
    void features(){
        System.out.println("Car Features...");
    }

    abstract void color();
    abstract void model();
}

abstract class BMW extends Car {
    @Override
    void color() {
        System.out.println("BMW color --> red");
    }
}

class BMWm5 extends BMW {
    @Override
    void model() {
        System.out.println("BMWm5 --> Top Model");
    }
}

public class Royal {
    public static void main(String[] args) {
        Car car = null;
        car = new BMWm5();
        car.features();
        car.color();
        car.model();
    }
}